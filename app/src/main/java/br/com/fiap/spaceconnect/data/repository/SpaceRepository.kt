package br.com.fiap.spaceconnect.data.repository

import br.com.fiap.spaceconnect.data.mock.MockSpaceData
import br.com.fiap.spaceconnect.domain.model.Booking
import br.com.fiap.spaceconnect.domain.model.BookingStatus
import br.com.fiap.spaceconnect.domain.model.ExperienceType
import br.com.fiap.spaceconnect.domain.model.SpaceExperience
import java.text.NumberFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.UUID

class SpaceRepository {
    private val experiences = MockSpaceData.experiences.toMutableList()
    private val bookings = mutableListOf<Booking>()
    private val favorites = mutableSetOf<String>()

    fun getExperiences(): List<SpaceExperience> = experiences.toList()

    fun getExperience(id: String): SpaceExperience? = experiences.firstOrNull { it.id == id }

    fun getFeatured(): List<SpaceExperience> = experiences.filter { it.isFeatured }

    fun getBookings(): List<Booking> = bookings.toList()

    fun getFavorites(): Set<String> = favorites.toSet()

    fun toggleFavorite(id: String) {
        if (!favorites.add(id)) {
            favorites.remove(id)
        }
    }

    fun createBooking(experienceId: String, passengerName: String, selectedDate: String): Booking {
        val booking = Booking(
            id = UUID.randomUUID().toString(),
            experienceId = experienceId,
            passengerName = passengerName,
            selectedDate = selectedDate,
            status = BookingStatus.REQUEST_RECEIVED,
            createdAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
        )
        bookings.add(0, booking)
        return booking
    }

    fun addExperience(
        title: String,
        operatorName: String,
        type: ExperienceType,
        description: String,
        price: Double,
        durationDays: Int
    ): SpaceExperience {
        val experience = SpaceExperience(
            id = UUID.randomUUID().toString(),
            title = title,
            operatorName = operatorName,
            type = type,
            description = description,
            price = price,
            durationDays = durationDays,
            altitudeKm = null,
            includedItems = listOf("Treinamento", "Suporte especializado", "Seguro simulado"),
            requirements = listOf("Aprovacao medica", "Documentacao valida"),
            availableDates = listOf("A definir"),
            rating = 4.2,
            isFeatured = false,
            accentColor = 0xFF35D6FF
        )
        experiences.add(0, experience)
        return experience
    }
}

fun Double.toUsd(): String {
    return NumberFormat.getCurrencyInstance(Locale.US).format(this)
}
