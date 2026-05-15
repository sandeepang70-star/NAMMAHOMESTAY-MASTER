package com.nammahomestay.model

data class Inquiry(
    val id: String = "",
    val travelerName: String = "",
    val message: String = "",
    val phone: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false
)