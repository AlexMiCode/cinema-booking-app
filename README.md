# Cinema Booking API

Simple REST API server for managing cinema seat bookings built with **Ktor** and **Kotlin**.

The application implements a minimal backend service that allows creating, reading, updating, and deleting booking records.  
All data is stored **in memory** and IDs are generated automatically.

This project was created as a learning example of building a REST API using Ktor.

---

# Technologies

The project uses the following technologies:

- Kotlin
- Ktor
- Gradle
- kotlinx.serialization (JSON)

Ktor plugins used in the project:

- **ContentNegotiation** – JSON serialization and deserialization
- **CallLogging** – HTTP request logging
- **StatusPages** – error handling
- **Routing** – API route definitions

---

# Data Model

Booking entity contains the following fields:

| Field | Type | Description |
|------|------|-------------|
| id | Int | Unique booking ID |
| movieTitle | String | Movie name |
| seatNumber | Int | Seat number |
| customerEmail | String | Customer email |

---

# Project Structure

```
src/main/kotlin
│
├── Application.kt
│
├── models
│    └── Booking.kt
│
├── repository
│    └── BookingRepository.kt
│
└── routes
     └── BookingRoutes.kt
```

---

# Running the Server

## Requirements

- JDK 17+
- Gradle (or use Gradle Wrapper)

## Run the server

From the project root directory run:

```bash
./gradlew run
```

or on Windows:

```bash
gradlew.bat run
```

If the server starts successfully you should see:

```
Application started.
Responding at http://0.0.0.0:8080
```

Server will be available at:

```
http://localhost:8080
```

---

# Testing the API

You can test the API using:

- Postman
- curl
- IntelliJ HTTP Client
- browser (for GET requests)

---

# API Endpoints

## Create booking

```
POST /bookings
```

Request body:

```json
{
  "id": 0,
  "movieTitle": "Dune",
  "seatNumber": 5,
  "customerEmail": "user@mail.com"
}
```

Response:

```
201 Created
```

---

## Get all bookings

```
GET /bookings
```

Returns a list of all bookings.

---

## Get booking by ID

```
GET /bookings/{id}
```

Example:

```
GET /bookings/1
```

---

## Update booking

```
PUT /bookings/{id}
```

Example:

```
PUT /bookings/1
```

Request body:

```json
{
  "id": 1,
  "movieTitle": "Dune Part Two",
  "seatNumber": 7,
  "customerEmail": "user@mail.com"
}
```

---

## Delete booking

```
DELETE /bookings/{id}
```

Example:

```
DELETE /bookings/1
```

Response:

```
204 No Content
```
