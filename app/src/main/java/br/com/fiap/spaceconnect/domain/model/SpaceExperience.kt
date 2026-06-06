package br.com.fiap.spaceconnect.domain.model

data class SpaceExperience(
    val id: String,
    val title: String,
    val operatorName: String,
    val type: ExperienceType,
    val description: String,
    val price: Double,
    val durationDays: Int,
    val altitudeKm: Int?,
    val includedItems: List<String>,
    val requirements: List<String>,
    val availableDates: List<String>,
    val rating: Double,
    val isFeatured: Boolean,
    val accentColor: Long
)
