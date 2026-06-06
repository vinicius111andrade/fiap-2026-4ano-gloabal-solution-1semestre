package br.com.fiap.spaceconnect.feature.detail

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.fiap.spaceconnect.core.components.InfoChip
import br.com.fiap.spaceconnect.data.repository.toUsd
import br.com.fiap.spaceconnect.domain.model.SpaceExperience

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExperienceDetailScreen(
    experience: SpaceExperience?,
    favorite: Boolean,
    onBack: () -> Unit,
    onFavorite: () -> Unit,
    onBook: () -> Unit
) {
    if (experience == null) {
        Column(modifier = Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.Center) {
            Text("Experiencia nao encontrada")
            Button(onClick = onBack) { Text("Voltar") }
        }
        return
    }

    val accent = Color(experience.accentColor)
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
            Text("Detalhes", modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            IconButton(onClick = onFavorite) {
                AnimatedContent(targetState = favorite, label = "favorite") { selected ->
                    Icon(
                        imageVector = if (selected) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favoritar",
                        tint = if (selected) Color(0xFFFF6B8A) else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.55f))
        ) {
            Column(modifier = Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Icon(Icons.Default.RocketLaunch, contentDescription = null, tint = accent)
                Text(experience.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                Text("${experience.operatorName} | ${experience.type.label}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(experience.description)

                Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                    Column {
                        Text("Preco", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(experience.price.toUsd(), color = accent, fontWeight = FontWeight.Bold)
                    }
                    Column {
                        Text("Duracao", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("${experience.durationDays} dia(s)", fontWeight = FontWeight.Bold)
                    }
                }

                experience.altitudeKm?.let {
                    Text("Altitude/orbita: $it km", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        Section("Incluso") {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                experience.includedItems.forEach { InfoChip(it) }
            }
        }

        Section("Requisitos") {
            experience.requirements.forEach { Text("- $it", color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }

        Section("Disponibilidade") {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                experience.availableDates.forEach {
                    InfoChip(it)
                }
            }
        }

        Button(onClick = onBook, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.CalendarMonth, contentDescription = null)
            Text(" Simular reserva")
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                content()
            }
        }
    }
}
