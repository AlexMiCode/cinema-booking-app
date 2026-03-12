package com.example.routes

import io.ktor.server.routing.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.http.*

import com.example.models.Booking
import com.example.repository.BookingRepository

fun Route.bookingRoutes() {

    route("/bookings") {

        get {
            call.respond(BookingRepository.getAll())
        }

        get("{id}") {

            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest, "Invalid ID")

            val booking = BookingRepository.getById(id)
                ?: return@get call.respond(HttpStatusCode.NotFound, "Booking not found")

            call.respond(booking)
        }

        post {

            val booking = call.receive<Booking>()

            if (booking.movieTitle.isBlank() || booking.customerEmail.isBlank()) {
                return@post call.respond(HttpStatusCode.BadRequest, "Invalid booking data")
            }

            val created = BookingRepository.create(
                booking.movieTitle,
                booking.seatNumber,
                booking.customerEmail
            )

            call.respond(HttpStatusCode.Created, created)
        }

        put("{id}") {

            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@put call.respond(HttpStatusCode.BadRequest, "Invalid ID")

            val booking = call.receive<Booking>()

            val updated = BookingRepository.update(
                id,
                booking.movieTitle,
                booking.seatNumber,
                booking.customerEmail
            ) ?: return@put call.respond(HttpStatusCode.NotFound, "Booking not found")

            call.respond(updated)
        }

        delete("{id}") {

            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@delete call.respond(HttpStatusCode.BadRequest, "Invalid ID")

            val deleted = BookingRepository.delete(id)

            if (!deleted)
                return@delete call.respond(HttpStatusCode.NotFound, "Booking not found")

            call.respond(HttpStatusCode.NoContent)
        }
    }
}