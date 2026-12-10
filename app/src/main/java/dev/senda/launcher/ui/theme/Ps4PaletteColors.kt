package dev.senda.launcher.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import dev.senda.launcher.data.Ps4Palette

val LocalPs4Palette = staticCompositionLocalOf { Ps4Palette.MIDNIGHT }
internal data class Ps4PaletteColors(
    val top: Color, val middle: Color, val bottom: Color, val ink: Color, val muted: Color,
    val surface: Color, val raised: Color, val accent: Color,
    val focusRim: Color = accent,
    val focusHaloAlpha: Float = .22f,
    val panelAlpha: Float = .84f,
    val glassReflectionAlpha: Float = .12f,
    val hudGlowAlpha: Float = .14f,
    val focusSweepAlpha: Float = .38f,
)
internal fun ps4PaletteColors(palette: Ps4Palette, ambient: Ps4AmbientPeriod? = null): Ps4PaletteColors {
    val base = when (palette) {
    Ps4Palette.CLASSIC -> Ps4PaletteColors(Color(0xFF002B7A),Color(0xFF00123D),Color(0xFF000717),Color(0xFFF6FAFF),Color(0xFFC8E0FF),Color(0xFF0C3475),Color(0xFF144594),Color(0xFFB5E5FF), Color(0xFF8AD4FF), .18f, .76f, .11f, .14f, .38f)
    Ps4Palette.MIDNIGHT -> Ps4PaletteColors(Color(0xFF0E131F),Color(0xFF090D16),Color(0xFF05070C),Color(0xFFF7F9FC),Color(0xFFB4BED2),Color(0xFF121722),Color(0xFF1C2332),Color(0xFFEAF0FF), Color(0xFFDCE8FF), .13f, .88f, .06f, .08f, .24f)
    Ps4Palette.WHITE -> Ps4PaletteColors(Color(0xFF005DA8),Color(0xFF003674),Color(0xFF001842),Color(0xFFF4FDFF),Color(0xFFBDE4EE),Color(0xFF073A72),Color(0xFF104B88),Color(0xFFC5F4FF), Color(0xFF88F4FF), .22f, .70f, .14f, .16f, .42f)
    }
    if (ambient == null || ambient == Ps4AmbientPeriod.DAY) return base
    val tint = when {
        ambient != Ps4AmbientPeriod.DUSK -> Color(0xFF02091C)
        palette == Ps4Palette.MIDNIGHT -> Color(0xFF473521)
        palette == Ps4Palette.WHITE -> Color(0xFF064F60)
        else -> Color(0xFF58477F)
    }
    return base.copy(
        top = lerp(base.top, tint, .34f),
        middle = lerp(base.middle, tint, .20f),
        bottom = lerp(base.bottom, tint, .10f),
        surface = lerp(base.surface, tint, .20f),
        raised = lerp(base.raised, tint, .24f),
    )
}
