package br.com.fiap.spaceconnect.feature.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.fiap.spaceconnect.SpaceConnectState
import br.com.fiap.spaceconnect.core.components.BookingProgress
import br.com.fiap.spaceconnect.data.repository.toUsd

@Composable
fun ProfileScreen(
    state: SpaceConnectState,
    onBack: () -> Unit,
    onOpenExperience: (String) -> Unit
) {
    val favoriteExperiences = state.experiences.filter { state.favorites.contains(it.id) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                }
                Text("Perfil", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.86f))) {
                Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column(modifier = Modifier.padding(start = 14.dp)) {
                        Text(state.user.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(state.user.email, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(state.user.passportStatus, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        item {
            Text("Reservas", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        if (state.bookings.isEmpty()) {
            item {
                EmptyCard("Nenhuma reserva simulada ainda.")
            }
        } else {
            items(state.bookings, key = { it.id }) { booking ->
                val experience = state.experiences.firstOrNull { it.id == booking.experienceId }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenExperience(booking.experienceId) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.82f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(experience?.title.orEmpty(), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Data: ${booking.selectedDate} | Criada em ${booking.createdAt}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        BookingProgress(booking.status)
                    }
                }
            }
        }

        item {
            Text("Favoritos", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        if (favoriteExperiences.isEmpty()) {
            item {
                EmptyCard("Favorite experiencias para comparar depois.")
            }
        } else {
            items(favoriteExperiences, key = { it.id }) { experience ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenExperience(experience.id) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.82f))
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Favorite, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Column(modifier = Modifier.padding(start = 12.dp)) {
                            Text(experience.title, fontWeight = FontWeight.Bold)
                            Text("${experience.type.label} | ${experience.price.toUsd()}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(22.dp)) }
    }
}

@Composable
private fun EmptyCard(message: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f))
    ) {
        Text(message, modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
