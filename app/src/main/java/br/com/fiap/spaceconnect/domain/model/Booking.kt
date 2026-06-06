package br.com.fiap.spaceconnect.domain.model

data class Booking(
    val id: String,
    val experienceId: String,
    val passengerName: String,
    val selectedDate: String,
    val status: BookingStatus,
    val createdAt: String
)
