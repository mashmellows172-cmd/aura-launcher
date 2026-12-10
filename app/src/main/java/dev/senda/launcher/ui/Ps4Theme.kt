package dev.senda.launcher.ui

import android.graphics.drawable.Drawable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.lazy.LazyListState
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.senda.launcher.data.LaunchableApp
import dev.senda.launcher.data.LauncherTheme
import dev.senda.launcher.data.LocalAppearance
import dev.senda.launcher.ui.theme.rememberHistoricalPhase
import dev.senda.launcher.ui.theme.ps4PaletteColors
import kotlin.math.PI
import kotlin.math.sin

internal val LocalPs4FocusedKey = staticCompositionLocalOf<State<Any?>> { mutableStateOf(null) }
internal val LocalPs4InputFocus = staticCompositionLocalOf<MutableState<String?>?> { null }

@Composable
internal fun rememberPs4FocusedKey(list: LazyListState, enabled: Boolean, input: State<String?>): State<Any?> =
    remember(list, enabled, input) {
        derivedStateOf {
            if (!enabled) null else {
                val layout = list.layoutInfo
                val preferred = input.value
                val center = layout.viewportStartOffset + (layout.viewportEndOffset - layout.viewportStartOffset) * .42f
                var nearest: Any? = null
                var distance = Float.MAX_VALUE
                for (item in layout.visibleItemsInfo) {
                    if (item.contentType != "app") continue
                    if (item.key == preferred) { nearest = item.key; break }
                    val candidate = kotlin.math.abs(item.offset + item.size * .5f - center)
                    if (candidate < distance) { distance = candidate; nearest = item.key }
                }
                nearest
            }
        }
    }

/** The outline tracks the selected row's bounds directly, including during a fling. */
@Composable
internal fun Modifier.ps4TravelFrame(
    list: LazyListState, enabled: Boolean, reduced: Boolean, tint: State<Color>? = null,
    landing: Boolean = false, intensity: Int = 100,
): Modifier {
    if (!enabled || LocalAppearance.current.highContrast || (LocalThemePreview.current && tint == null)) return this
    val focus = LocalPs4FocusedKey.current
    val quiet = reduced || LocalSystemPowerSaving.current
    val arrival = if (quiet) null else remember(list) { Animatable(0f) }
    val emphasis = intensity.coerceIn(10, 100) / 100f
    val colors = MaterialTheme.colorScheme
    val focusTokens = ps4PaletteColors(dev.senda.launcher.ui.theme.LocalPs4Palette.current)
    val frameRadius = dev.senda.launcher.ui.theme.ps4Design(dev.senda.launcher.ui.theme.LocalPs4Palette.current).panelRadius
    if (arrival != null) LaunchedEffect(list, focus) {
        snapshotFlow { if (list.isScrollInProgress) null else focus.value }.collectLatest { settledKey ->
            arrival.snapTo(0f)
            if (settledKey != null) {
                arrival.snapTo(1f)
                arrival.animateTo(0f, tween(240, easing = Ps4Motion.easing))
            }
        }
    }
    return clipToBounds().drawWithCache {
        val outer = Stroke(1.dp.toPx())
        val halo = Stroke(3.dp.toPx())
        val corner = CornerRadius(frameRadius.dp.toPx())
        val pillWidth = 2.5.dp.toPx()
        val pillRadius = CornerRadius(pillWidth)
        onDrawWithContent {
            drawContent()
            val key = focus.value ?: return@onDrawWithContent
            val layout = list.layoutInfo
            val item = layout.visibleItemsInfo.firstOrNull { it.key == key } ?: return@onDrawWithContent
            val inset = 2.dp.toPx()
            val y = item.offset - layout.viewportStartOffset + inset
            if (size.width > inset * 4 && item.size > inset * 4) {
                val topLeft = Offset(inset, y)
                val frameSize = Size(size.width - 2 * inset, item.size - 2 * inset)
                val moving = list.isScrollInProgress
                val flash = if (moving) 0f else arrival?.value ?: 0f
                val accent = tint?.value ?: focusTokens.focusRim
                val barHeight = (frameSize.height * .46f).coerceAtLeast(12.dp.toPx())
                val barTop = Offset(inset + 1.dp.toPx(), y + (frameSize.height - barHeight) * .5f)
                if (landing && !quiet) {
                    if (moving) {
                        drawRoundRect(accent.copy(alpha = .18f), barTop, Size(pillWidth, barHeight), pillRadius)
                    } else {
                        drawRoundRect(accent.copy(alpha = (.045f + .08f * flash) * emphasis), topLeft, frameSize, corner)
                        drawRoundRect(accent.copy(alpha = (focusTokens.focusHaloAlpha * .35f + .18f * flash) * emphasis),
                            topLeft, frameSize, corner, style = halo)
                        drawRoundRect(accent.copy(alpha = .48f + .32f * flash), topLeft, frameSize, corner, style = outer)
                        drawRoundRect(accent.copy(alpha = (.82f + .18f * flash).coerceAtMost(1f)), barTop, Size(pillWidth, barHeight), pillRadius)
                    }
                } else {
                    drawRoundRect(accent.copy(alpha = .04f + .06f * flash), topLeft, frameSize, corner)
                    drawRoundRect(accent.copy(alpha = focusTokens.focusHaloAlpha * .35f + .12f * flash), topLeft, frameSize, corner, style = halo)
                    drawRoundRect(accent.copy(alpha = .42f + .30f * flash), topLeft, frameSize, corner, style = outer)
                    drawRoundRect(accent.copy(alpha = .85f), barTop, Size(pillWidth, barHeight), pillRadius)
                }
            }
        }
    }
}

/** Controller-button motif, decorative; the surrounding avatar retains its actual actions. */
@Composable
internal fun Ps4Mark() {
    val ink = MaterialTheme.colorScheme.onSurface
    Canvas(Modifier.size(42.dp)) {
        val w=size.width; val stroke=Stroke(1.5.dp.toPx())
        drawCircle(ink,w*.12f,Offset(w*.72f,w*.48f),style=stroke)
        drawRect(ink,Offset(w*.13f,w*.36f),Size(w*.23f,w*.23f),style=stroke)
        val triangle=Path().apply { moveTo(w*.5f,w*.10f);lineTo(w*.62f,w*.30f);lineTo(w*.38f,w*.30f);close() }
        drawPath(triangle,ink,style=stroke)
        drawLine(ink,Offset(w*.40f,w*.69f),Offset(w*.60f,w*.89f),stroke.width)
        drawLine(ink,Offset(w*.60f,w*.69f),Offset(w*.40f,w*.89f),stroke.width)
    }
}

/** Procedural PS4 blue beveled tile for newly installed or unmapped applications. */
@Composable
internal fun Ps4FallbackArtwork(label: String, modifier: Modifier = Modifier) {
    val initial = label.firstOrNull()?.uppercaseChar()?.toString() ?: "•"
    Box(
        modifier = modifier.drawWithCache {
            val plateBrush = Brush.verticalGradient(listOf(Color(0xFF003CA8), Color(0xFF002060), Color(0xFF060F26)))
            val topGloss = Brush.verticalGradient(listOf(Color.White.copy(alpha = .18f), Color.Transparent), endY = size.height * .45f)
            val rimBrush = Brush.verticalGradient(listOf(Color(0xFFA9EAFF).copy(alpha = .65f), Color(0xFF0070D1).copy(alpha = .25f)))
            val stroke = Stroke(1.dp.toPx())
            val corner = CornerRadius(4.dp.toPx())
            onDrawBehind {
                drawRoundRect(plateBrush, cornerRadius = corner)
                drawRoundRect(topGloss, cornerRadius = corner)
                drawRoundRect(rimBrush, cornerRadius = corner, style = stroke)
            }
        },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = initial,
            color = Color(0xFFF3FAFF),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            maxLines = 1
        )
    }
}

/** Shared finite timing for PS4 focus, overlays and media. */
internal object Ps4Motion {
    const val focusMs = 160
    const val enterMs = 220
    const val exitMs = 160
    val easing = androidx.compose.animation.core.CubicBezierEasing(.23f, 1f, .32f, 1f)
}


/** Local press feedback. Focus outlines remain owned by the list. */
internal fun Modifier.ps4PressChrome(accent: Color, constrained: State<Boolean>): Modifier = drawWithCache {
    val glow = Brush.horizontalGradient(listOf(accent.copy(alpha = .18f), Color.Transparent))
    val corner = CornerRadius(4.dp.toPx())
    onDrawBehind {
        if (!constrained.value) drawRoundRect(glow, cornerRadius = corner)
    }
}
