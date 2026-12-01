package dev.senda.launcher.data

import android.content.Context

/** Bridges auxiliary preference files into Aura's portable backup. */
object BackupExtras {
    val keys = setOf("unlock_style", "unlock_duration", "unlock_intensity", "performance_light", "performance_adaptive",
        "launcher_button_tap", "launcher_button_swipe_up", "app_popup_related")
    private val styles = setOf("AUTO", "NONE", "SLIDE", "CRT", "FOLD", "ORBITAL", "RIPPLE", "RIBBON")
    private val packageName = Regex("[A-Za-z_][A-Za-z0-9_]*(\\.[A-Za-z_][A-Za-z0-9_]*)+")
    private val activityName = Regex("\\.?[A-Za-z_$][A-Za-z0-9_$]*(\\.[A-Za-z_$][A-Za-z0-9_$]*)*")

    private fun validComponent(value: String): Boolean {
        val parts = value.split('/')
        return value.length <= 508 && parts.size == 2 && packageName.matches(parts[0]) && activityName.matches(parts[1])
    }

    private fun popupAssociations(value: String): Map<String, Set<String>> {
        require(value.length <= 512_000) { "Demasiadas asociaciones" }
        if (value.isEmpty()) return emptyMap()
        val rows = value.split('\n')
        require(rows.size <= 500) { "Demasiadas apps con asociaciones" }
        val result = linkedMapOf<String, Set<String>>()
        rows.forEach { row ->
            val entries = row.split('|')
            require(entries.size in 2..7 && entries.all(::validComponent)) { "Asociación de app inválida" }
            val owner = entries.first()
            val related = entries.drop(1).toSet()
            require(owner !in related && related.size == entries.size - 1 && owner !in result) { "Asociación repetida" }
            result[owner] = related
        }
        return result
    }

    fun isLauncherButtonAction(value: String): Boolean {
        if (value == "SEARCH" || value == "QUICK_CENTER") return true
        if (!value.startsWith("APP:") || value.length > 512) return false
        val target = value.removePrefix("APP:").split('/')
        return when (target.size) {
            1 -> packageName.matches(target[0])
            2 -> validComponent(value.removePrefix("APP:"))
            else -> false
        }
    }

    fun validate(key: String, value: Any) {
        require(when (key) {
            "unlock_style" -> value is String && value in styles
            "unlock_duration" -> value is Int && value in 200..650
            "unlock_intensity" -> value is Int && value in 0..100
            "performance_light", "performance_adaptive" -> value is Boolean
            "launcher_button_tap", "launcher_button_swipe_up" -> value is String && isLauncherButtonAction(value)
            "app_popup_related" -> value is String && runCatching { popupAssociations(value) }.isSuccess
            else -> false
        }) { "Ajuste adicional inválido" }
    }

    fun snapshot(context: Context): Map<String, Any> {
        val unlock = context.getSharedPreferences("aura_unlock", Context.MODE_PRIVATE)
        val intensity = unlock.getFloat("intensity", .7f)
        val button = context.getSharedPreferences("quick_center_shortcuts", Context.MODE_PRIVATE)
        val popups = context.getSharedPreferences("aura_app_popups", Context.MODE_PRIVATE).all
            .filterKeys { it.startsWith("related_") }
            .entries.sortedBy { it.key }.mapNotNull { (key, value) ->
                val owner = key.removePrefix("related_")
                val related = (value as? Set<*>)?.filterIsInstance<String>().orEmpty().filter { validComponent(it) && it != owner }.distinct().sorted()
                if (validComponent(owner) && related.isNotEmpty()) (listOf(owner) + related).joinToString("|") else null
            }.joinToString("\n").also { popupAssociations(it) }
        return mapOf(
            "unlock_style" to (unlock.getString("style", "AUTO")?.takeIf { it in styles } ?: "AUTO"),
            "unlock_duration" to unlock.getInt("duration", 420).coerceIn(200, 650),
            "unlock_intensity" to ((if (intensity.isFinite()) intensity else .7f).coerceIn(0f, 1f) * 100).toInt(),
            "performance_light" to context.getSharedPreferences("aura_performance", Context.MODE_PRIVATE).getBoolean("light", false),
            "performance_adaptive" to context.getSharedPreferences("aura_performance", Context.MODE_PRIVATE).getBoolean("adaptive", true),
            "launcher_button_tap" to (button.getString("launcher_button_tap", "QUICK_CENTER")?.takeIf(::isLauncherButtonAction) ?: "QUICK_CENTER"),
            "launcher_button_swipe_up" to (button.getString("launcher_button_swipe_up", "SEARCH")?.takeIf(::isLauncherButtonAction) ?: "SEARCH"),
            "app_popup_related" to popups,
        )
    }

    fun restore(context: Context, settings: Map<String, Any>) {
        settings["app_popup_related"]?.let { saved ->
            require(saved is String)
            val associations = popupAssociations(saved)
            val preferences = context.getSharedPreferences("aura_app_popups", Context.MODE_PRIVATE)
            val editor = preferences.edit()
            preferences.all.keys.filter { it.startsWith("related_") }.forEach(editor::remove)
            associations.forEach { (owner, related) -> editor.putStringSet("related_$owner", related) }
            check(editor.commit()) { "No se pudieron guardar las apps relacionadas" }
        }
        val buttonKeys = listOf("launcher_button_tap", "launcher_button_swipe_up")
        val buttonValues = settings.filterKeys { it in buttonKeys }
        if (buttonValues.isNotEmpty()) {
            buttonValues.forEach { (key, value) -> validate(key, value) }
            val button = context.getSharedPreferences("quick_center_shortcuts", Context.MODE_PRIVATE).edit()
            buttonValues.forEach { (key, value) -> button.putString(key, value as String) }
            check(button.commit()) { "No se pudo guardar el botón de Inicio" }
        }
        val unlock = context.getSharedPreferences("aura_unlock", Context.MODE_PRIVATE).edit()
        settings["unlock_style"]?.let { unlock.putString("style", it as String) }
        settings["unlock_duration"]?.let { unlock.putInt("duration", it as Int) }
        settings["unlock_intensity"]?.let { unlock.putFloat("intensity", (it as Int) / 100f) }
        check(unlock.commit()) { "No se pudo guardar el desbloqueo" }
        settings["performance_light"]?.let {
            check(context.getSharedPreferences("aura_performance", Context.MODE_PRIVATE).edit().putBoolean("light", it as Boolean).commit()) {
                "No se pudo guardar el modo ligero"
            }
        }
        settings["performance_adaptive"]?.let {
            check(context.getSharedPreferences("aura_performance", Context.MODE_PRIVATE).edit().putBoolean("adaptive", it as Boolean).commit()) {
                "No se pudo guardar el movimiento adaptativo"
            }
        }
    }
}
