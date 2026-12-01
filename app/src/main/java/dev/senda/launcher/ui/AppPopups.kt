package dev.senda.launcher.ui

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProviderInfo
import android.content.pm.LauncherApps
import android.content.pm.ShortcutInfo
import android.graphics.drawable.Drawable
import android.os.Process
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import dev.senda.launcher.data.AppPopupStore
import dev.senda.launcher.data.LaunchableApp
import dev.senda.launcher.data.LauncherTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException
import kotlin.math.abs
import kotlin.math.max

/** Claim only a clear start-to-end swipe; taps, vertical scroll and long-press stay with the row. */
internal fun Modifier.appPopupGesture(enabled: Boolean = true, onOpen: () -> Unit): Modifier = composed {
    val open by rememberUpdatedState(onOpen)
    val direction = if (LocalLayoutDirection.current == LayoutDirection.Rtl) -1f else 1f
    if (!enabled) this else this.semantics {
        customActions = listOf(CustomAccessibilityAction("Abrir accesos de la aplicación") { open(); true })
    }.pointerInput(direction) {
        val threshold = 48.dp.toPx()
        awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false)
            var travel = Offset.Zero
            var locked = false
            while (true) {
                val event = awaitPointerEvent()
                val change = event.changes.firstOrNull { it.id == down.id } ?: break
                if (change.isConsumed || event.changes.any { it.id != down.id && it.pressed }) break
                travel += change.positionChange()
                if (!locked && max(abs(travel.x), abs(travel.y)) > viewConfiguration.touchSlop) {
                    if (change.uptimeMillis - down.uptimeMillis >= viewConfiguration.longPressTimeoutMillis ||
                        travel.x * direction <= viewConfiguration.touchSlop || abs(travel.x) <= abs(travel.y) * 1.2f) break
                    locked = true
                }
                if (locked) change.consume()
                if (!change.pressed) {
                    if (locked && travel.x * direction >= threshold) open()
                    break
                }
            }
        }
    }
}

private data class PopupContent(
    val shortcuts: List<ShortcutInfo> = emptyList(),
    val shortcutMessage: String = "Cargando accesos…",
    val widgets: List<Pair<AppWidgetProviderInfo, String>> = emptyList(),
)

private fun readablePopupLabel(value: CharSequence?, fallback: String): String = value?.toString()
    ?.filterNot(Char::isISOControl)?.trim()?.take(160)?.takeIf(String::isNotBlank) ?: fallback

/** One themed surface; choosing related apps replaces its content instead of stacking dialogs. */
@Composable
internal fun AppPopup(
    app: LaunchableApp,
    apps: List<LaunchableApp>,
    theme: LauncherTheme,
    onLaunch: (LaunchableApp) -> Unit,
    onDismiss: () -> Unit,
    onLoadIcon: (LaunchableApp) -> Drawable,
    customIcons: Map<String, String> = emptyMap(),
    onAddWidget: ((AppWidgetProviderInfo) -> Unit)? = null,
) {
    key(app.component, theme) {
        AppPopupContent(app, apps, onLaunch, onDismiss, onAddWidget) { target ->
            AppIcon(target, customIcons["${theme.name}_${target.packageName}"], onLoadIcon)
        }
    }
}

@Composable
private fun AppPopupContent(
    app: LaunchableApp,
    apps: List<LaunchableApp>,
    onLaunch: (LaunchableApp) -> Unit,
    onDismiss: () -> Unit,
    onAddWidget: ((AppWidgetProviderInfo) -> Unit)?,
    appIcon: @Composable (LaunchableApp) -> Unit,
) {
    val context = LocalContext.current
    val store = remember(context) { AppPopupStore(context) }
    val scope = rememberCoroutineScope()
    val launcher = remember(context) { context.getSystemService(LauncherApps::class.java) }
    val storedRelated by produceState<Set<String>?>(null, store, app.component) {
        store.relatedComponents(app.component).collect { value = it }
    }
    val related = storedRelated.orEmpty()
    var content by remember { mutableStateOf(PopupContent()) }
    var editing by remember { mutableStateOf(false) }
    var draft by remember { mutableStateOf(emptySet<String>()) }
    var query by remember { mutableStateOf("") }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val candidates = remember(app.component, apps) { apps.filter { it.component != app.component }.distinctBy { it.component } }
    val associated = remember(candidates, related) { candidates.filter { it.component.flattenToString() in related } }
    val filtered = remember(candidates, query) { candidates.filter { it.label.contains(query, ignoreCase = true) } }
    LaunchedEffect(app.component, app.revision, launcher) {
        content = withContext(Dispatchers.IO) {
            var message = "Esta aplicación no ofrece accesos directos disponibles."
            val shortcuts = try {
                if (launcher?.hasShortcutHostPermission() == true) {
                    launcher.getShortcuts(LauncherApps.ShortcutQuery().setPackage(app.packageName)
                        .setQueryFlags(LauncherApps.ShortcutQuery.FLAG_MATCH_MANIFEST or
                            LauncherApps.ShortcutQuery.FLAG_MATCH_DYNAMIC or LauncherApps.ShortcutQuery.FLAG_MATCH_PINNED),
                        Process.myUserHandle()).orEmpty()
                        .filter { it.isEnabled && it.`package` == app.packageName && it.userHandle == Process.myUserHandle() &&
                            it.id.isNotBlank() && (it.activity == null || it.activity == app.component) }
                        .distinctBy { it.id }.sortedBy { it.rank }.take(5)
                } else {
                    message = "Android no permite consultar los accesos directos en este momento."
                    emptyList()
                }
            } catch (_: RuntimeException) {
                message = "Los accesos directos no están disponibles en este momento."
                emptyList()
            }
            val widgets = if (onAddWidget == null) emptyList() else try {
                AppWidgetManager.getInstance(context).installedProviders
                    .filter { it.provider.packageName == app.packageName && it.profile == Process.myUserHandle() }
                    .map { it to readablePopupLabel(it.loadLabel(context.packageManager), app.label) }
            } catch (_: RuntimeException) { emptyList() }
            PopupContent(shortcuts, if (shortcuts.isEmpty()) message else "", widgets)
        }
    }
    fun launch(target: LaunchableApp) {
        try { onLaunch(target); onDismiss() }
        catch (_: RuntimeException) { error = "No se pudo abrir ${target.label}. Puede que ya no esté disponible." }
    }
    AuraAlertDialog(
        onDismissRequest = { if (!saving) onDismiss() },
        title = { Text(if (editing) "Apps relacionadas con ${app.label}" else app.label, maxLines = 2, overflow = TextOverflow.Ellipsis) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                error?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium) }
                if (editing) {
                    Text("Elige hasta seis aplicaciones. Se guardan solo para esta app.", style = MaterialTheme.typography.bodyMedium)
                    OutlinedTextField(query, { query = it }, label = { Text("Buscar aplicación") },
                        singleLine = true, modifier = Modifier.fillMaxWidth(), enabled = !saving)
                    LazyColumn(Modifier.heightIn(max = 360.dp)) {
                        if (filtered.isEmpty()) item { Text("No hay aplicaciones para esta búsqueda.", Modifier.padding(vertical = 12.dp)) }
                        items(filtered, key = { it.component.flattenToString() }) { candidate ->
                            val id = candidate.component.flattenToString()
                            val selected = id in draft
                            val enabled = !saving && (selected || draft.size < 6)
                            Row(Modifier.fillMaxWidth().heightIn(min = 48.dp).toggleable(selected, enabled = enabled, role = Role.Checkbox) {
                                draft = if (selected) draft - id else draft + id
                            }, verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(selected, onCheckedChange = null, enabled = enabled)
                                appIcon(candidate)
                                Text(candidate.label, Modifier.weight(1f).padding(start = 8.dp), maxLines = 2, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                } else {
                    LazyColumn(Modifier.heightIn(max = 420.dp)) {
                        item { PopupAction("Abrir ${app.label}", icon = { appIcon(app) }) { launch(app) } }
                        item { Text("Accesos directos", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)) }
                        if (content.shortcutMessage.isNotEmpty()) item { Text(content.shortcutMessage, style = MaterialTheme.typography.bodyMedium) }
                        items(content.shortcuts, key = { "shortcut_${it.id}" }) { shortcut ->
                            PopupAction(readablePopupLabel(shortcut.shortLabel, "Acceso directo")) {
                                try {
                                    checkNotNull(launcher).startShortcut(shortcut.`package`, shortcut.id, null, null, shortcut.userHandle)
                                    onDismiss()
                                } catch (_: RuntimeException) { error = "No se pudo abrir este acceso. La aplicación puede haberlo retirado." }
                            }
                        }
                        item { Text("Apps relacionadas", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)) }
                        if (associated.isEmpty()) item { Text("Agrupa aquí las apps que usas con ${app.label}.", style = MaterialTheme.typography.bodyMedium) }
                        items(associated, key = { "related_${it.component.flattenToString()}" }) { candidate -> PopupAction(candidate.label, icon = { appIcon(candidate) }) { launch(candidate) } }
                        item { PopupAction(if (storedRelated == null) "Cargando apps relacionadas…" else "Elegir apps relacionadas", enabled = storedRelated != null) {
                            draft = related.intersect(candidates.map { it.component.flattenToString() }.toSet())
                            query = ""; error = null; editing = true
                        } }
                        if (content.widgets.isNotEmpty()) {
                            item { Text("Widgets para Inicio", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)) }
                            items(content.widgets, key = { "widget_${it.first.provider.flattenToString()}" }) { (provider, label) ->
                                PopupAction("Añadir $label") { onDismiss(); onAddWidget?.invoke(provider) }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(enabled = !saving, onClick = {
                if (!editing) onDismiss() else {
                    saving = true
                    scope.launch {
                        try { store.setRelatedComponents(app.component, draft); editing = false; error = null }
                        catch (_: IOException) { error = "No se pudieron guardar las apps. Vuelve a intentarlo." }
                        finally { saving = false }
                    }
                }
            }) { Text(if (saving) "Guardando…" else if (editing) "Guardar" else "Cerrar") }
        },
        dismissButton = if (editing) ({ TextButton(enabled = !saving, onClick = { editing = false; error = null }) { Text("Cancelar") } }) else null,
    )
}

@Composable
private fun PopupAction(label: String, enabled: Boolean = true, icon: (@Composable () -> Unit)? = null, onClick: () -> Unit) {
    TextButton(onClick = onClick, enabled = enabled, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
        if (icon != null) { icon(); Spacer(Modifier.width(8.dp)) }
        Text(label, Modifier.weight(1f), maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}
