package dev.senda.launcher.ui

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.PowerManager
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import dev.senda.launcher.data.LocalAppearance
import kotlin.math.*

/** Console identity scenes; finite reactive transforms read only in the retained graphics layer. */
@Composable
internal fun Ps4Wallpaper(reduced: Boolean, modifier: Modifier = Modifier, listState: LazyListState? = null, strength: Float = 1f) {
    val constrained = LocalDecorationConstrained.current
    val highContrast = LocalAppearance.current.highContrast
    val decorationStrength = if (highContrast) 0f else strength.coerceIn(0f, 1f)
    val context = LocalContext.current.applicationContext
    val power = remember(context) { context.getSystemService(PowerManager::class.java) }
    var saver by remember(power) { mutableStateOf(power?.isPowerSaveMode == true) }
    DisposableEffect(context, power) {
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) { saver = power?.isPowerSaveMode == true }
        }
        ContextCompat.registerReceiver(context, receiver, IntentFilter(PowerManager.ACTION_POWER_SAVE_MODE_CHANGED), ContextCompat.RECEIVER_NOT_EXPORTED)
        saver = power?.isPowerSaveMode == true
        onDispose { context.unregisterReceiver(receiver) }
    }
    val targetPalette = dev.senda.launcher.ui.theme.ps4PaletteColors(
        dev.senda.launcher.ui.theme.LocalPs4Palette.current, dev.senda.launcher.ui.theme.LocalPs4Ambient.current)
    val middle = androidx.compose.animation.animateColorAsState(targetPalette.middle,
        androidx.compose.animation.core.tween(if (reduced || saver || highContrast) 0 else 700), label = "ps4-ambient-middle")
    val skin = dev.senda.launcher.ui.theme.LocalSkinStyle.current
    val identity = dev.senda.launcher.ui.theme.LocalPs4Palette.current
    val palette = targetPalette.copy(top = skin.backgroundTop, bottom = skin.backgroundBottom)
    val identityReveal = remember { Animatable(1f) }
    var previousIdentity by remember { mutableStateOf(identity) }
    val entry = LocalPs4EntryProgress.current
    val entryIntensity = LocalPs4EntryIntensity.current
    val motionAllowed = !reduced && !saver && !highContrast && !LocalLightMode.current &&
        android.animation.ValueAnimator.areAnimatorsEnabled()
    LaunchedEffect(identity, motionAllowed) {
        if (identity != previousIdentity && motionAllowed) {
            previousIdentity = identity
            identityReveal.snapTo(0f)
            identityReveal.animateTo(1f, tween(240, easing = Ps4Motion.easing))
        } else {
            previousIdentity = identity
            identityReveal.snapTo(1f)
        }
    }
    val scene = if (motionAllowed) LocalPs4WallpaperMotion.current else null
    val media = LocalMediaAtmosphere.current
    val focusedKey = LocalPs4FocusedKey.current
    val feedback = dev.senda.launcher.audio.LocalSoundFeedback.current
    val disabled = reduced || saver || LocalAppearance.current.highContrast || LocalThemePreview.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val adaptive = LocalAdaptiveMotion.current
    // Focus feedback follows navigation, independently of the decorative frame clock.
    LaunchedEffect(lifecycle, listState, disabled, feedback, focusedKey, adaptive) {
        if (disabled) return@LaunchedEffect
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            var previousFocus: Any? = null
            snapshotFlow { focusedKey.value }.collect { focus ->
                if (focus != null && previousFocus != null && focus != previousFocus) {
                    if (listState?.isScrollInProgress == true) feedback.play(dev.senda.launcher.data.SoundEvent.INDEX)
                }
                previousFocus = focus
            }
        }
    }
    Box(modifier.drawWithCache {
        val base=Brush.linearGradient(listOf(palette.top,middle.value,palette.bottom),end=Offset(size.width*.8f,size.height))
        val depth = Brush.radialGradient(listOf(targetPalette.accent.copy(alpha = (if (identity == dev.senda.launcher.data.Ps4Palette.MIDNIGHT) .08f else .16f) * decorationStrength), Color.Transparent),
            center = Offset(size.width * .78f, size.height * .16f), radius = size.height.coerceAtLeast(1f) * .86f)
        onDrawBehind { drawRect(base); drawRect(depth) }
    }) {
    val backdropModifier = Modifier.matchParentSize().graphicsLayer {
        // Animate a retained display list rather than rebuilding ribbon geometry per frame.
        val amount = if (!constrained.value) scene?.amount ?: 0f else 0f
        val panel = if (scene?.enabled == true) scene.panel?.value ?: 0f else 0f
        val search = scene?.search ?: 0f
        val depth = maxOf(search * .45f, panel)
        val musicPulse = scene?.musicPulse ?: 0f
        val wave = if (scene?.enabled == true && !constrained.value) {
            if (panel > 0f) sin(PI.toFloat() * panel) * .42f
            else maxOf(scene.light, sin(PI.toFloat() * search) * .24f)
        } else 0f
        val displacement = wave * amount * decorationStrength
        translationX = sin(.7f + musicPulse * .22f) * size.width * .014f + displacement * 32.dp.toPx()
        translationY = cos(.7f * .8f) * size.height * .009f +
            ((scene?.drift ?: 0f) * 9.dp.toPx() * amount - displacement * 16.dp.toPx())
        val ribbonPhase = ((if (motionAllowed && !constrained.value) entry?.value ?: 1f else 1f) / .78f).coerceIn(0f, 1f)
        val opening = (1f - androidx.compose.animation.core.FastOutSlowInEasing.transform(ribbonPhase)) * entryIntensity
        scaleX = 1.04f - opening * .29f - depth * .012f * amount + displacement * .018f + musicPulse * .016f * amount
        scaleY = 1.04f - depth * .012f * amount + musicPulse * .016f * amount
        translationX += opening * size.width * .065f
        translationY += opening * size.height * .045f
        // Only the retained decoration fades on identity changes; controls keep a stable ink polarity.
        compositingStrategy = CompositingStrategy.ModulateAlpha
        alpha = if (motionAllowed && !constrained.value) identityReveal.value else 1f
    }
    if (identity != dev.senda.launcher.data.Ps4Palette.CLASSIC) {
        Ps4IdentityBackdrop(identity, palette, backdropModifier, decorationStrength)
    } else Box(backdropModifier.drawWithCache {
        val atmosphere=Brush.radialGradient(listOf(Color(0xFF0070D1).copy(alpha=.34f*decorationStrength),Color.Transparent),center=Offset(size.width,size.height*.18f),radius=size.height*.7f)
        // Three retained paths establish foreground, midground and distant-wave depth.
        // They rebuild only when the canvas changes, never from an idle animation clock.
        val ribbons=List(3) { ConsoleRibbon(it).apply { update(size.width,size.height,.7f,0f) } }
        val glass=Brush.linearGradient(listOf(Color(0xFF0055D9).copy(alpha=.04f),Color(0xFF137EFF).copy(alpha=.12f),Color(0xFF2FCBFF).copy(alpha=.23f),Color(0xFF0070D1).copy(alpha=.04f)),start=Offset(0f,size.height*.9f),end=Offset(size.width,size.height*.1f))
        val edge=Brush.horizontalGradient(listOf(Color.Transparent,Color(0xFF008CFF),Color(0xFF9DEEFF),Color(0xFF0070D1).copy(alpha=.1f)))
        val glowStrokes=listOf(Stroke(9.dp.toPx()),Stroke(3.dp.toPx()))
        val hairline=Stroke(.65.dp.toPx())
        val foregroundShade=Brush.horizontalGradient(
            0f to palette.bottom.copy(alpha=.60f),
            .46f to palette.bottom.copy(alpha=.42f),
            1f to Color.Transparent,
        )
        ribbons.forEach { it.surface(1f) }
        onDrawBehind {
            drawRect(atmosphere)
            val time=.7f
            val drift=0f
            // Read changing music state during drawing so drawWithCache can retain paths and brushes.
            val musicPulse = scene?.musicPulse ?: 0f
            val musicColor = scene?.musicColor ?: Color.Unspecified
            val musicAccent = if (musicColor != Color.Unspecified) musicColor else media.color.value
            val musicBoost = maxOf(media.presence.value, musicPulse).coerceIn(0f, 1f)
            val musicTint = androidx.compose.ui.graphics.lerp(Color(0xFF9DEEFF), musicAccent, musicBoost * .70f)
            ribbons.forEachIndexed { band, ribbon ->
                val layerAlpha = when (band) { 0 -> .52f; 1 -> .78f; else -> .98f }
                drawPath(ribbon.fill,glass,alpha=layerAlpha*decorationStrength)
                if (!constrained.value) glowStrokes.forEachIndexed { index, stroke ->
                    drawPath(ribbon.crest,edge,alpha=(.05f + band * .018f + index*.03f)*decorationStrength,style=stroke)
                }
                drawPath(ribbon.crest,edge,alpha=(.26f + band * .12f)*decorationStrength,style=hairline)
                if (musicBoost > .001f) {
                    drawPath(ribbon.crest,musicTint,alpha=musicBoost*.32f*decorationStrength,style=hairline)
                }
            }
            // Motes are drawn only as a response to focus/touch; no idle particle loop.
            repeat(if (constrained.value) 0 else 14) { index ->
                val x=size.width*(.05f+index*.069f+sin(time+index)*.014f+drift*.008f)
                val y=size.height*(.08f+index*.064f)+sin(time+index*.7f)*size.height*.016f
                val response = (scene?.light ?: 0f).coerceIn(0f, 1f)
                val musicMote = musicPulse * .08f * sin(time * 2f + index).coerceAtLeast(0f)
                val moteAlpha = (.025f + response * .085f + musicMote) * decorationStrength
                drawCircle(Color(0xFFC2EDFF),radius=(.6f+index%3*.22f).dp.toPx(),center=Offset(x,y),alpha=moteAlpha)
            }
            drawRect(foregroundShade)
        }
    })
    if (scene != null) Ps4WallpaperFeedback(scene, Modifier.matchParentSize(), decorationStrength)
    }
}

@Composable
internal fun Ps4WallpaperFeedback(scene: Ps4WallpaperMotion, modifier: Modifier, strength: Float = 1f) {
    val constrained = LocalDecorationConstrained.current
    val media = LocalMediaAtmosphere.current
    val palette = dev.senda.launcher.ui.theme.ps4PaletteColors(
        dev.senda.launcher.ui.theme.LocalPs4Palette.current, dev.senda.launcher.ui.theme.LocalPs4Ambient.current)
    Box(modifier.drawWithCache {
        val light = Brush.radialGradient(listOf(palette.accent.copy(alpha=.12f * strength.coerceIn(0f, 1f)), Color.Transparent),
            center = Offset(size.width * .65f, size.height * .5f), radius = size.height * .48f)
        onDrawBehind {
            if (constrained.value) return@onDrawBehind
            // Separate overlay: changing light never rebuilds ribbon paths or gradients.
            val amount = scene.amount
            val musicTint = if (scene.musicColor != Color.Unspecified) scene.musicColor else media.color.value
            val musicEffect = maxOf(media.presence.value * .10f, scene.musicPulse * .12f)
            if (scene.enabled) drawRect(musicTint, alpha = musicEffect * amount)
            val panel = if (scene.enabled) scene.panel?.value ?: 0f else 0f
            drawRect(Color.Black, alpha = maxOf(scene.search * .045f, panel * .08f) * amount)
            if (scene.light > .001f) withTransform({
                translate(top = (scene.lightY - .5f) * size.height)
            }) { drawRect(light, alpha = scene.light * amount) }
        }
    })
}

/** Fixed buffers and paths: no per-frame geometry collections or bitmap allocations. */
private class ConsoleRibbon(private val band: Int) {
    companion object { const val STEPS=32 }
    val fill=Path()
    val crest=Path()
    private val x=FloatArray(STEPS+1)
    private val y=FloatArray(STEPS+1)
    private val nx=FloatArray(STEPS+1)
    private val ny=FloatArray(STEPS+1)
    private val breadth=FloatArray(STEPS+1)
    private val t=FloatArray(STEPS+1) { it.toFloat()/STEPS }
    private val envelope=FloatArray(STEPS+1) { (.08f+sin(PI*t[it]).toFloat().coerceAtLeast(0f).pow(1.4f)) }

    fun update(w: Float,h: Float,time: Float,drift: Float) {
        val p=time+band*1.9f
        val sway=sin(p)*.065f
        val ripple=cos(time*2f+band)*.028f
        val startY=when(band) { 0->.48f; 1->.89f; else->1.06f }
        val endY=when(band) { 0->.16f; 1->.63f; else->.42f }
        val x0=-.18f*w; val x3=1.2f*w
        val x1=w*(.28f+cos(p)*.14f+drift*.035f)
        val x2=w*(.79f+sin(p)*.11f-drift*.025f)
        val y0=h*(startY+sway*.4f+drift*.022f)
        val y3=h*(endY-ripple+drift*.035f)
        val y1=h*(startY+.16f+sway)
        val y2=h*(endY-.09f-sway+ripple)
        val width=w*(.045f+band*.012f)*(1f+sin(p)*.22f)
        crest.reset()
        for(i in 0..STEPS) {
            val a=t[i]; val b=1f-a
            x[i]=b*b*b*x0+3f*b*b*a*x1+3f*b*a*a*x2+a*a*a*x3
            y[i]=b*b*b*y0+3f*b*b*a*y1+3f*b*a*a*y2+a*a*a*y3
            val dx=3f*b*b*(x1-x0)+6f*b*a*(x2-x1)+3f*a*a*(x3-x2)
            val dy=3f*b*b*(y1-y0)+6f*b*a*(y2-y1)+3f*a*a*(y3-y2)
            val length=sqrt(dx*dx+dy*dy).coerceAtLeast(1f)
            nx[i]=-dy/length; ny[i]=dx/length
            breadth[i]=width*envelope[i]
            if(i==0) crest.moveTo(x[i],y[i]) else crest.lineTo(x[i],y[i])
        }
    }
    fun surface(fraction: Float) {
        fill.reset()
        for(i in 0..STEPS) {
            val width=breadth[i]*fraction
            val px=x[i]+nx[i]*width; val py=y[i]+ny[i]*width
            if(i==0) fill.moveTo(px,py) else fill.lineTo(px,py)
        }
        for(i in STEPS downTo 0) {
            val width=breadth[i]*fraction
            fill.lineTo(x[i]-nx[i]*width,y[i]-ny[i]*width)
        }
        fill.close()
    }
}
