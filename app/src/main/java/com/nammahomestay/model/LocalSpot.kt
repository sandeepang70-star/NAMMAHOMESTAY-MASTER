package com.nammahomestay.model

data class LocalSpot(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val distanceKm: String = "",
    val type: String = "" // waterfall, viewpoint, temple, farm, beach
)