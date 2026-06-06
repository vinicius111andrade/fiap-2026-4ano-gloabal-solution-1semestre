package br.com.fiap.spaceconnect.feature.operator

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
import androidx.compose.material.icons.filled.Business
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import br.com.fiap.spaceconnect.domain.model.ExperienceType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OperatorCreateExperienceScreen(
    onBack: () -> Unit,
    onCreate: (String, String, ExperienceType, String, Double, Int) -> Unit
) {
    var title by remember { mutableStateOf("Mars Prep Training") }
    var operator by remember { mutableStateOf("Frontier Space Lab") }
    var description by remember { mutableStateOf("Programa imersivo para preparar turistas espaciais para ambientes extremos.") }
    var price by remember { mutableStateOf("42000") }
    var duration by remember { mutableStateOf("6") }
    var type by remember { mutableStateOf(ExperienceType.ASTRONAUT_TRAINING) }
    var expanded by remember { mutableStateOf(false) }

    val parsedPrice = price.toDoubleOrNull() ?: 0.0
    val parsedDuration = duration.toIntOrNull() ?: 0
    val valid = title.isNotBlank() && operator.isNotBlank() && description.isNotBlank() && parsedPrice > 0 && parsedDuration > 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
            }
            Column {
                Text("Area da operadora", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Cadastre uma nova experiencia", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        Icon(Icons.Default.Business, contentDescription = null, tint = MaterialTheme.colorScheme.primary)

        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Nome do pacote") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = operator, onValueChange = { operator = it }, label = { Text("Operadora") }, modifier = Modifier.fillMaxWidth())

        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
            OutlinedTextField(
                value = type.label,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tipo") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                ExperienceType.entries.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option.label) },
                        onClick = {
                            type = option
                            expanded = false
                        }
                    )
                }
            }
        }

        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Descricao") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
        OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Preco em USD") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duracao em dias") }, modifier = Modifier.fillMaxWidth())

        Button(
            onClick = { onCreate(title, operator, type, description, parsedPrice, parsedDuration) },
            enabled = valid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cadastrar experiencia")
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}
