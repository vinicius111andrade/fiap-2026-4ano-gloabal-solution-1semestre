package br.com.fiap.spaceconnect.feature.booking

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.fiap.spaceconnect.data.repository.toUsd
import br.com.fiap.spaceconnect.domain.model.SpaceExperience

@Composable
fun BookingScreen(
    experience: SpaceExperience?,
    onBack: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    if (experience == null) {
        Column(modifier = Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.Center) {
            Text("Experiencia nao encontrada")
            Button(onClick = onBack) { Text("Voltar") }
        }
        return
    }

    var passengerName by remember { mutableStateOf("Marina Costa") }
    var selectedDate by remember { mutableStateOf(experience.availableDates.first()) }
    val canConfirm = passengerName.isNotBlank() && selectedDate.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
            }
            Text("Reserva simulada", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.84f))) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(experience.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(experience.operatorName, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(experience.price.toUsd(), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }

        OutlinedTextField(
            value = passengerName,
            onValueChange = { passengerName = it },
            label = { Text("Nome do passageiro") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Text("Escolha uma data", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            experience.availableDates.forEach { date ->
                FilterChip(
                    selected = selectedDate == date,
                    onClick = { selectedDate = date },
                    label = { Text(date) }
                )
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f))) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Etapas apos a solicitacao", fontWeight = FontWeight.Bold)
                Text("1. Analise medica")
                Text("2. Validacao documental")
                Text("3. Agendamento de treinamento")
                Text("4. Confirmacao da janela de lancamento")
            }
        }

        AnimatedContent(targetState = canConfirm, label = "booking-button") { enabled ->
            Button(
                onClick = { onConfirm(passengerName, selectedDate) },
                enabled = enabled,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirmar solicitacao")
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}
