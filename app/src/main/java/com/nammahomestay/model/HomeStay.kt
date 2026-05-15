package com.nammahomestay.model

data class HomeStay(
    val id: String = "",
    val hostName: String = "",
    val propertyName: String = "",
    val description: String = "",
    val dailyRate: String = "",
    val location: String = "",
    val phone: String = "",
    val photoUrls: List<String> = emptyList(),
    val isClean: Boolean = false,
    val hasSafeWater: Boolean = false,
    val hasToilet: Boolean = false,
    val hasWifi: Boolean = false,
    val isFamilyFriendly: Boolean = false,
    val isVerified: Boolean = false
)