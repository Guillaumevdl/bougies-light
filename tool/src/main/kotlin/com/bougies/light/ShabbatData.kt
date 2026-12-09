package com.bougies.light

@kotlinx.serialization.Serializable
data class ShabbatPeriod(
    val candleLighting: String,      // e.g. "21:35"
    val havdalah: String,            // e.g. "22:56"
    val parasha: String,             // e.g. "Balak"
    val candleLightingFull: String,  // ISO-8601 string, e.g. "2026-07-03T21:35:00+02:00"
    val havdalahFull: String         // ISO-8601 string, e.g. "2026-07-04T22:56:00+02:00"
)

@kotlinx.serialization.Serializable
data class ShabbatData(
    val city: String,
    val candleLighting: String,      // e.g. "21:35"
    val havdalah: String,            // e.g. "22:56"
    val parasha: String,             // e.g. "Balak"
    val candleLightingFull: String,  // ISO-8601 string, e.g. "2026-07-03T21:35:00+02:00"
    val havdalahFull: String,        // ISO-8601 string, e.g. "2026-07-04T22:56:00+02:00"
    val lastSyncTime: Long,
    val upcomingPeriods: List<ShabbatPeriod> = emptyList()
)
