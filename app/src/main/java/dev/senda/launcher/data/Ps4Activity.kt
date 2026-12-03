package dev.senda.launcher.data

/**
 * Activity Aura records on this device. It is never PSN data, game trophies or a Sony account.
 * Counters only grow; removing apps never deletes what the user already did.
 */
data class Ps4Activity(
    val launches: Int = 0,
    val distinctApps: Int = 0,
    val activeDays: Int = 0,
    val favorites: Int = 0,
    val quickCenterOpens: Int = 0,
) {
    /** Local level, independent from PSN: one level every twenty launches. */
    val tier: Int get() = (1 + launches / 20).coerceAtMost(99)
    val progress: Float get() = (launches % 20) / 20f
    val toNextTier: Int get() = 20 - launches % 20
}
