package com.example

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

import com.example.routes.bookingRoutes

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        module()
    }.start(wait = true)
}

fun Application.module() {

    install(CallLogging)

    install(ContentNegotiation) {
        json()
    }

    install(StatusPages) {

        exception<Throwable> { call, cause ->
            call.respond(
                HttpStatusCode.InternalServerError,
                "Server error: ${cause.message}"
            )
        }
    }

    routing {
        bookingRoutes()
    }
}