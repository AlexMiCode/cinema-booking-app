package com.example.repository

import com.example.models.Booking

object BookingRepository {

    private val bookings = mutableListOf<Booking>()
    private var idCounter = 1

    fun getAll(): List<Booking> = bookings

    fun getById(id: Int): Booking? =
        bookings.find { it.id == id }

    fun create(movieTitle: String, seatNumber: Int, email: String): Booking {

        val booking = Booking(
            id = idCounter++,
            movieTitle = movieTitle,
            seatNumber = seatNumber,
            customerEmail = email
        )

        bookings.add(booking)
        return booking
    }

    fun update(id: Int, movieTitle: String, seatNumber: Int, email: String): Booking? {

        val index = bookings.indexOfFirst { it.id == id }
        if (index == -1) return null

        val updated = Booking(id, movieTitle, seatNumber, email)
        bookings[index] = updated

        return updated
    }

    fun delete(id: Int): Boolean {
        return bookings.removeIf { it.id == id }
    }
}