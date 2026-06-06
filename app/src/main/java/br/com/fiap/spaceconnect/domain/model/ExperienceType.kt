package br.com.fiap.spaceconnect.domain.model

enum class ExperienceType(val label: String) {
    SUBORBITAL("Voo suborbital"),
    ORBITAL("Voo orbital"),
    SPACE_STATION("Estacao espacial"),
    LUNAR_FLYBY("Sobrevoo lunar"),
    ASTRONAUT_TRAINING("Treinamento astronauta")
}
