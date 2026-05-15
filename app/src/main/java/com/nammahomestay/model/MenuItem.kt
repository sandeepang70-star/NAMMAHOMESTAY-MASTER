package com.nammahomestay.model

data class MenuItem(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val isVeg: Boolean = true,
    val isAvailableToday: Boolean = true,
    val photoUrl: String = ""
)