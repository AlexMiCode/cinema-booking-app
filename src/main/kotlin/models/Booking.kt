package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class Booking(
    val id: Int,
    val movieTitle: String,
    val seatNumber: Int,
    val customerEmail: String
)