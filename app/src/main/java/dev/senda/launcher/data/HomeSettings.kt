package dev.senda.launcher.data

data class HeaderSettings(
    val showAlarm: Boolean = true,
    val showCalendar: Boolean = false,
    val weatherMotion: WeatherMotionSettings = WeatherMotionSettings(),
    val showMotivationalHeader: Boolean = true,
    val showAudioWidget: Boolean = true,
    val ps4ClockMotion: Ps4ClockMotion = Ps4ClockMotion.MARKED,
    val searchHeight: Int = 56,
    val clockSize: Int = 48,
    val headerHeight: Int = 120,
    val ps4Ambient: Boolean = true,
    val homePositionPercent: Int = 0,
)
enum class Ps4ClockMotion(val label: String, val durationMs: Int, val travelDp: Int, val light: Float) {
    SOFT("Suave", 280, 4, .28f),
    MARKED("Marcada", 540, 12, .75f),
    SPECTACULAR("Espectacular", 900, 18, 1f);

    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.name == value } ?: MARKED
    }
}

enum class HomeRotation(val label: String) { SYSTEM("Seguir el sistema"), PORTRAIT("Vertical"), LANDSCAPE("Horizontal") }
enum class GestureDirection(val label: String) { UP("Arriba"), DOWN("Abajo"), LEFT("Izquierda"), RIGHT("Derecha") }

data class GestureBindings(val up: String = "SEARCH", val down: String = "NONE", val left: String = "NONE", val right: String = "NONE") {
    operator fun get(direction: GestureDirection): String = when (direction) { GestureDirection.UP -> up; GestureDirection.DOWN -> down; GestureDirection.LEFT -> left; GestureDirection.RIGHT -> right }
    fun with(direction: GestureDirection, action: String): GestureBindings = when (direction) {
        GestureDirection.UP -> copy(up = action); GestureDirection.DOWN -> copy(down = action)
        GestureDirection.LEFT -> copy(left = action); GestureDirection.RIGHT -> copy(right = action)
    }
    companion object {
        fun valid(value: String): Boolean = value in setOf("NONE", "SEARCH", "NOTIFICATIONS", "QUICK_MENU", "MEDIA_PANEL", "STATUS_CENTER") || (value.startsWith("APP:") && Regex("[A-Za-z0-9_]+(?:\\.[A-Za-z0-9_]+)+").matches(value.removePrefix("APP:")))
    }
}

enum class AccentChoice(val label: String, val argb: Long?) {
    DEFAULT("Del tema", null), RED("Rojo", 0xFFFF3654), MINT("Menta", 0xFFA6D1B5), BLUE("Azul", 0xFF80BFFF),
    CMF("Naranja CMF", 0xFFFF7A3D), AMBER("Ámbar", 0xFFFFBF69), VIOLET("Violeta", 0xFFB8A1FF), PINK("Rosa", 0xFFF08CC8), WHITE("Neutro", 0xFFF4F5F2)
}
enum class ShapeChoice(val label: String) { DEFAULT("Del tema"), SQUIRCLE("Suave"), CIRCLE("Círculo"), ROUNDED("Redondeado"), BEVELED("Angular"), PILL("Cápsula") }
enum class IconTreatment(val label: String) { AUTO("Temáticos"), ORIGINAL("Normales"), MONOCHROME("Monocromáticos") }

// Stable IDs retain existing preferences, Room snapshots and portable backups.
enum class Ps4Palette(val label: String, val description: String) {
    CLASSIC("Clásica · PS4/XMB", "Ondas azules, placas nítidas y tipografía ligera."),
    MIDNIGHT("Next-Gen · PS5", "Paneles compactos, foco blanco y atmósfera azul grafito."),
    WHITE("Portátil · Vita/Play", "Azul LiveArea, placas brillantes y tipografía ligera."),
}

data class ThemeFinish(val accent: AccentChoice = AccentChoice.DEFAULT, val shape: ShapeChoice = ShapeChoice.DEFAULT, val icons: IconTreatment = IconTreatment.AUTO, val wallpaperDim: Int = 64, val ps4Palette: Ps4Palette = Ps4Palette.MIDNIGHT, val ps4AccentIntensity: Int = 100)

/** Optional double tap; accessibility permission is never granted by this preference. */
enum class LockGesture(val label: String) {
    OFF("Desactivado"), LOGO("Solo logotipo"), BACKGROUND("Todos los espacios vacíos"), BOTH("Logotipo y espacios vacíos");
    val onLogo get() = this == LOGO || this == BOTH
    val onBackground get() = this == BACKGROUND || this == BOTH
}
