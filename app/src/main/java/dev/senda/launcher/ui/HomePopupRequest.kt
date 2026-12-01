package dev.senda.launcher.ui

import androidx.compose.runtime.staticCompositionLocalOf
import dev.senda.launcher.data.LaunchableApp

internal val LocalAppPopupRequest = staticCompositionLocalOf<((LaunchableApp) -> Unit)?> { null }
