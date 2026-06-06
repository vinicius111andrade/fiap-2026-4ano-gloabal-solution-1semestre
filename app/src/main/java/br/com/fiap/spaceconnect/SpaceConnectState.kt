package br.com.fiap.spaceconnect

import br.com.fiap.spaceconnect.domain.model.Booking
import br.com.fiap.spaceconnect.domain.model.ExperienceType
import br.com.fiap.spaceconnect.domain.model.SpaceExperience
import br.com.fiap.spaceconnect.domain.model.UserProfile

data class SpaceConnectState(
    val experiences: List<SpaceExperience> = emptyList(),
    val bookings: List<Booking> = emptyList(),
    val favorites: Set<String> = emptySet(),
    val selectedType: ExperienceType? = null,
    val maxPrice: Double = 120000000.0,
    val search: String = "",
    val user: UserProfile = UserProfile()
) {
    val filteredExperiences: List<SpaceExperience>
        get() = experiences.filter { experience ->
            val matchesType = selectedType == null || experience.type == selectedType
            val matchesPrice = experience.price <= maxPrice
            val matchesSearch = search.isBlank() ||
                experience.title.contains(search, ignoreCase = true) ||
                experience.operatorName.contains(search, ignoreCase = true) ||
                experience.type.label.contains(search, ignoreCase = true)

            matchesType && matchesPrice && matchesSearch
        }
}
