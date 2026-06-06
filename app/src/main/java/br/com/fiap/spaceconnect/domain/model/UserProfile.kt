package br.com.fiap.spaceconnect.domain.model

data class UserProfile(
    val name: String = "Marina Costa",
    val email: String = "marina.costa@email.com",
    val passportStatus: String = "Passaporte valido",
    val medicalStatus: String = "Pre-analise nao iniciada"
)
