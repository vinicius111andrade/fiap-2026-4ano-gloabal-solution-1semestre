package br.com.fiap.spaceconnect

import androidx.lifecycle.ViewModel
import br.com.fiap.spaceconnect.data.repository.SpaceRepository
import br.com.fiap.spaceconnect.domain.model.ExperienceType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SpaceConnectViewModel : ViewModel() {
    private val repository = SpaceRepository()

    private val _state = MutableStateFlow(
        SpaceConnectState(
            experiences = repository.getExperiences(),
            bookings = repository.getBookings(),
            favorites = repository.getFavorites()
        )
    )
    val state: StateFlow<SpaceConnectState> = _state.asStateFlow()

    fun selectType(type: ExperienceType?) {
        _state.update { it.copy(selectedType = type) }
    }

    fun setMaxPrice(price: Double) {
        _state.update { it.copy(maxPrice = price) }
    }

    fun setSearch(value: String) {
        _state.update { it.copy(search = value) }
    }

    fun toggleFavorite(id: String) {
        repository.toggleFavorite(id)
        _state.update { it.copy(favorites = repository.getFavorites()) }
    }

    fun createBooking(experienceId: String, passengerName: String, selectedDate: String): String {
        val booking = repository.createBooking(experienceId, passengerName, selectedDate)
        _state.update { it.copy(bookings = repository.getBookings()) }
        return booking.id
    }

    fun createExperience(
        title: String,
        operatorName: String,
        type: ExperienceType,
        description: String,
        price: Double,
        durationDays: Int
    ): String {
        val experience = repository.addExperience(title, operatorName, type, description, price, durationDays)
        _state.update { it.copy(experiences = repository.getExperiences()) }
        return experience.id
    }
}
