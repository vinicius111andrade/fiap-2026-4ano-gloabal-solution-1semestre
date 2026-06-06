package br.com.fiap.spaceconnect.domain.model

enum class BookingStatus(val label: String, val progress: Float) {
    REQUEST_RECEIVED("Solicitacao recebida", 0.2f),
    MEDICAL_ANALYSIS_PENDING("Analise medica pendente", 0.4f),
    TRAINING_PENDING("Treinamento pendente", 0.6f),
    DOCUMENTATION_REVIEW("Documentacao em revisao", 0.8f),
    TRIP_CONFIRMED("Viagem confirmada", 1f)
}
