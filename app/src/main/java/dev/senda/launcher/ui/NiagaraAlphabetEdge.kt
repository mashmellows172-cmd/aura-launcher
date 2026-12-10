package dev.senda.launcher.ui

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt
import androidx.compose.ui.unit.dp
import kotlin.math.abs

/** Narrow opposite-edge scrub surface. Touches above/below the list remain unclaimed. */
@Composable
internal fun BoxScope.NiagaraAlphabetEdge(
    letters: List<String>,
    viewport: State<Rect?>,
    onScrub: (String) -> Unit,
    onRelease: (String) -> Unit,
) {
    if (letters.isEmpty()) return
    val latestViewport = viewport
    val latestScrub = rememberUpdatedState(onScrub)
    val latestRelease = rememberUpdatedState(onRelease)
    val slop = LocalViewConfiguration.current.touchSlop
    val currentLetter = remember { mutableStateOf<String?>(null) }
    val pointerY = remember { mutableFloatStateOf(0f) }
    Box(Modifier.align(Alignment.CenterStart).width(18.dp).fillMaxHeight()
        .pointerInput(letters, slop) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                val area = latestViewport.value ?: return@awaitEachGesture
                if (area.height <= 0f || down.position.y !in area.top..area.bottom) return@awaitEachGesture
                var dragging = false
                var selected: String? = null
                try { while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Main)
                    val pointer = event.changes.firstOrNull { it.id == down.id } ?: break
                    if (pointer.changedToUpIgnoreConsumed()) {
                        if (dragging) selected?.let { latestRelease.value(it) }
                        break
                    }
                    if (!pointer.pressed || pointer.isConsumed) break
                    val travel = pointer.position - down.position
                    if (!dragging) {
                        if (abs(travel.x) > slop && abs(travel.x) > abs(travel.y)) break
                        dragging = abs(travel.y) > slop
                    }
                    if (dragging) {
                        pointer.consume()
                        val bounds = latestViewport.value ?: break
                        val fraction = ((pointer.position.y - bounds.top) / bounds.height).coerceIn(0f, .9999f)
                        val letter = letters[(fraction * letters.size).toInt().coerceIn(letters.indices)]
                        pointerY.floatValue = pointer.position.y
                        currentLetter.value = letter
                        if (letter != selected) {
                            selected = letter
                            latestScrub.value(letter)
                        }
                    }
                } } finally { currentLetter.value = null }
            }
        })
    currentLetter.value?.let { letter ->
        val popScale = remember { androidx.compose.animation.core.Animatable(.78f) }
        androidx.compose.runtime.LaunchedEffect(Unit) {
            popScale.animateTo(1f, androidx.compose.animation.core.spring(dampingRatio = .68f, stiffness = 700f))
        }
        Surface(Modifier.align(Alignment.TopStart).size(52.dp).offset {
            val area = latestViewport.value
            val lower = area?.top ?: 0f
            val upper = ((area?.bottom ?: lower + 52.dp.toPx()) - 52.dp.toPx()).coerceAtLeast(lower)
            IntOffset(22.dp.roundToPx(), (pointerY.floatValue - 26.dp.toPx()).coerceIn(lower, upper).roundToInt())
        }.graphicsLayer { scaleX = popScale.value; scaleY = popScale.value }.clearAndSetSemantics {},
            shape = androidx.compose.foundation.shape.CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = .94f),
            contentColor = MaterialTheme.colorScheme.primary,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = .58f))) {
            Box(contentAlignment = Alignment.Center) { Text(letter, style = MaterialTheme.typography.headlineSmall) }
        }
    }
}
