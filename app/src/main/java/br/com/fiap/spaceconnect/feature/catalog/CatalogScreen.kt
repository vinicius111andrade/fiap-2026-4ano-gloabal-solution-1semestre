package br.com.fiap.spaceconnect.feature.catalog

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.fiap.spaceconnect.SpaceConnectState
import br.com.fiap.spaceconnect.core.components.ExperienceCard
import br.com.fiap.spaceconnect.core.components.TypeFilterRow
import br.com.fiap.spaceconnect.data.repository.toUsd
import br.com.fiap.spaceconnect.domain.model.ExperienceType

@Composable
fun CatalogScreen(
    state: SpaceConnectState,
    onBack: () -> Unit,
    onSearch: (String) -> Unit,
    onTypeSelected: (ExperienceType?) -> Unit,
    onMaxPrice: (Double) -> Unit,
    onOpenExperience: (String) -> Unit,
    onFavorite: (String) -> Unit
) {
    var filtersVisible by remember { mutableStateOf(true) }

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
                Column(modifier = Modifier.weight(1f)) {
                    Text("Catalogo", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("${state.filteredExperiences.size} experiencias encontradas", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(onClick = { filtersVisible = !filtersVisible }) {
                    Icon(Icons.Default.FilterList, contentDescription = "Filtros")
                }
            }
        }

        item {
            OutlinedTextField(
                value = state.search,
                onValueChange = onSearch,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Buscar experiencia, operadora ou tipo") },
                singleLine = true
            )
        }

        item {
            AnimatedVisibility(visible = filtersVisible, enter = fadeIn()) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        TypeFilterRow(selectedType = state.selectedType, onSelect = onTypeSelected)
                    }
                    Text("Preco maximo: ${state.maxPrice.toUsd()}", style = MaterialTheme.typography.labelLarge)
                    Slider(
                        value = state.maxPrice.toFloat(),
                        onValueChange = { onMaxPrice(it.toDouble()) },
                        valueRange = 10000f..120000000f
                    )
                }
            }
        }

        itemsIndexed(state.filteredExperiences, key = { _, item -> item.id }) { index, experience ->
            ExperienceCard(
                experience = experience,
                favorite = state.favorites.contains(experience.id),
                modifier = Modifier.alpha((0.82f + index * 0.03f).coerceAtMost(1f)),
                onClick = { onOpenExperience(experience.id) },
                onFavorite = { onFavorite(experience.id) }
            )
        }

        item { Spacer(modifier = Modifier.height(22.dp)) }
    }
}
