package dev.senda.launcher.data

import android.content.ComponentName
import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.withContext
import java.io.IOException

/** Associations use original activity identities, independently of labels and icon replacements. */
internal class AppPopupStore(context: Context) {
    private val store = context.applicationContext.getSharedPreferences("aura_app_popups", Context.MODE_PRIVATE)
    private fun key(owner: ComponentName) = "related_${owner.flattenToString()}"

    fun relatedComponents(owner: ComponentName) = callbackFlow {
        val name = key(owner)
        fun read() = store.getStringSet(name, emptySet()).orEmpty().toSet()
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, changed ->
            if (changed == name || changed == null) trySend(read())
        }
        store.registerOnSharedPreferenceChangeListener(listener)
        trySend(read())
        awaitClose { store.unregisterOnSharedPreferenceChangeListener(listener) }
    }.distinctUntilChanged()

    suspend fun setRelatedComponents(owner: ComponentName, components: Set<String>) = withContext(Dispatchers.IO) {
        val values = components.asSequence().mapNotNull(ComponentName::unflattenFromString)
            .filter { it != owner }.map(ComponentName::flattenToString).distinct().take(6).toSet()
        val edit = store.edit()
        if (values.isEmpty()) edit.remove(key(owner)) else edit.putStringSet(key(owner), values)
        if (!edit.commit()) throw IOException("Could not save app associations")
    }
}
