package dev.senda.launcher.ui

import android.content.SharedPreferences
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.senda.launcher.data.BackupExtras
import dev.senda.launcher.data.LaunchableApp
import dev.senda.launcher.data.normalizeSearchText
import dev.senda.launcher.data.normalizedAppLabels
import androidx.compose.ui.platform.LocalConfiguration

internal data class LauncherButtonConfig(
    val tapAction: String = "QUICK_CENTER",
    val swipeUpAction: String = "SEARCH",
)

internal fun loadLauncherButtonConfig(preferences: SharedPreferences): LauncherButtonConfig {
    fun action(key: String, fallback: String) = preferences.getString(key, null)
        ?.takeIf(BackupExtras::isLauncherButtonAction) ?: fallback
    return LauncherButtonConfig(action("launcher_button_tap", "QUICK_CENTER"), action("launcher_button_swipe_up", "SEARCH"))
}

internal fun saveLauncherButtonConfig(preferences: SharedPreferences, config: LauncherButtonConfig) {
    require(BackupExtras.isLauncherButtonAction(config.tapAction) && BackupExtras.isLauncherButtonAction(config.swipeUpAction))
    preferences.edit().putString("launcher_button_tap", config.tapAction)
        .putString("launcher_button_swipe_up", config.swipeUpAction).apply()
}

internal fun launcherButtonApp(action: String, apps: List<LaunchableApp>): LaunchableApp? =
    action.takeIf { it.startsWith("APP:") }?.removePrefix("APP:")?.let { target ->
        apps.firstOrNull { it.component.flattenToString() == target || it.component.flattenToShortString() == target || it.packageName == target }
    }

internal fun launcherButtonActionLabel(action: String, apps: List<LaunchableApp>): String = when (action) {
    "SEARCH" -> "Buscar apps"
    "QUICK_CENTER" -> "Centro rápido"
    else -> launcherButtonApp(action, apps)?.label ?: "App no disponible"
}

@Composable
internal fun LauncherButtonSettings(
    config: LauncherButtonConfig,
    apps: List<LaunchableApp>,
    onChange: (LauncherButtonConfig) -> Unit,
    onDismiss: () -> Unit,
) {
    var editingSwipe by rememberSaveable { mutableStateOf<Boolean?>(null) }
    var query by rememberSaveable { mutableStateOf("") }
    val swipe = editingSwipe
    if (swipe == null) {
        AuraAlertDialog(onDismissRequest = onDismiss, title = { Text("Botón de Inicio") }, text = {
            Column {
                Text("Elige una acción al tocar y otra al deslizar hacia arriba. Mantén pulsado el botón para volver aquí.")
                TextButton(onClick = { editingSwipe = false }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                    Text("Al tocar: ${launcherButtonActionLabel(config.tapAction, apps)}")
                }
                TextButton(onClick = { editingSwipe = true }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                    Text("Deslizar arriba: ${launcherButtonActionLabel(config.swipeUpAction, apps)}")
                }
            }
        }, confirmButton = { TextButton(onClick = onDismiss) { Text("Listo") } })
    } else {
        fun select(action: String) {
            onChange(if (swipe) config.copy(swipeUpAction = action) else config.copy(tapAction = action))
            editingSwipe = null
            query = ""
        }
        val locale = LocalConfiguration.current.locales[0]
        val searchLabels = remember(apps, locale) { normalizedAppLabels(apps, locale) }
        val normalizedQuery = remember(query, locale) { normalizeSearchText(query, locale) }
        val filtered = remember(apps, searchLabels, normalizedQuery) {
            apps.filter { searchLabels[it.packageName].orEmpty().contains(normalizedQuery) }
        }
        AuraAlertDialog(onDismissRequest = { editingSwipe = null; query = "" },
            title = { Text(if (swipe) "Deslizar arriba" else "Al tocar") }, text = {
                Column {
                    OutlinedTextField(query, { query = it }, label = { Text("Buscar aplicación") }, singleLine = true)
                    LazyColumn(Modifier.heightIn(max = 360.dp)) {
                        item { TextButton(onClick = { select("QUICK_CENTER") }, modifier = Modifier.fillMaxWidth()) { Text("Centro rápido") } }
                        item { TextButton(onClick = { select("SEARCH") }, modifier = Modifier.fillMaxWidth()) { Text("Buscar apps") } }
                        items(filtered, key = { it.component.flattenToString() }) { app ->
                            TextButton(onClick = { select("APP:${app.component.flattenToString()}") }, modifier = Modifier.fillMaxWidth()) {
                                Text(app.label, Modifier.fillMaxWidth(), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                        if (filtered.isEmpty()) item { Text("No hay aplicaciones coincidentes", Modifier.padding(12.dp)) }
                    }
                }
            }, confirmButton = { TextButton(onClick = { editingSwipe = null; query = "" }) { Text("Volver") } })
    }
}
