package com.example.shalatku.navigation

import kotlinx.serialization.Serializable

/** Start destination of the small nested graph inside the Tracker tab. */
@Serializable
object Home

/** Detail screen for one prayer; [name] is the argument read back with toRoute(). */
@Serializable
data class PrayerDetail(val name: String)
