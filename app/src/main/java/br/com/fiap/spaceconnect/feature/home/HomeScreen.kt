package br.com.fiap.spaceconnect.feature.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.fiap.spaceconnect.SpaceConnectState
import br.com.fiap.spaceconnect.core.components.ExperienceCard

@Composable
fun HomeScreen(
    state: SpaceConnectState,
    onOpenCatalog: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenOperator: () -> Unit,
    onOpenExperience: (String) -> Unit,
    onFavorite: (String) -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (visible) 1f else 0.96f, label = "hero-scale")
    LaunchedEffect(Unit) { visible = true }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Space Connect", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    Text("Marketplace de turismo espacial", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = onOpenProfile) {
                    Icon(Icons.Default.Person, contentDescription = "Perfil")
                }
                IconButton(onClick = onOpenOperator) {
                    Icon(Icons.Default.Business, contentDescription = "Operadora")
                }
            }
        }

        item {
            AnimatedVisibility(visible = visible, enter = fadeIn() + slideInVertically { it / 3 }) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .scale(scale),
                    colors = CardDefaults.cardColors(containerColor = Color(0xCC10243A)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Icon(Icons.Default.Public, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            "Compare, reserve e acompanhe experiencias espaciais em uma unica plataforma.",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Do voo suborbital ao sobrevoo lunar: transparencia para um mercado que esta nascendo.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(onClick = onOpenCatalog) {
                                Text("Explorar")
                            }
                            FilledTonalButton(onClick = onOpenProfile) {
                                Text("Reservas")
                            }
                        }
                    }
                }
            }
        }

        item {
            Text("Destaques", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.experiences.filter { it.isFeatured }) { experience ->
                    ExperienceCard(
                        experience = experience,
                        favorite = state.favorites.contains(experience.id),
                        modifier = Modifier.fillParentMaxWidth(0.86f),
                        onClick = { onOpenExperience(experience.id) },
                        onFavorite = { onFavorite(experience.id) }
                    )
                }
            }
        }

        item {
            Text("Experiencias acessiveis para comecar", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        items(state.experiences.sortedBy { it.price }.take(3)) { experience ->
            ExperienceCard(
                experience = experience,
                favorite = state.favorites.contains(experience.id),
                onClick = { onOpenExperience(experience.id) },
                onFavorite = { onFavorite(experience.id) }
            )
        }

        item { Spacer(modifier = Modifier.height(22.dp)) }
    }
}
