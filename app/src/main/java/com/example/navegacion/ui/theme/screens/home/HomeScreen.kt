package com.example.navegacion.ui.theme.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.navegacion.ui.theme.screens.common.MainSection
import com.example.navegacion.ui.theme.screens.common.ZeldaScaffold

@Composable
fun HomeScreen(onNavigate: (MainSection) -> Unit) {
    ZeldaScaffold("Inicio", MainSection.HOME, onNavigate) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("TU AVENTURA EMPIEZA AQUÍ", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary)
                    Text("Explora el mundo de Zelda", style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold)
                    Text("Consulta juegos, personajes y mazmorras directamente desde una API pública.")
                    Button(onClick = { onNavigate(MainSection.GAMES) }) {
                        Text("Explorar juegos")
                    }
                }
            }
            Text("Descubre las colecciones", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold)
            SectionCard("01", "Videojuegos", "Historia, estudios y fecha de lanzamiento") {
                onNavigate(MainSection.GAMES)
            }
            SectionCard("02", "Personajes", "Conoce a los habitantes de Hyrule") {
                onNavigate(MainSection.CHARACTERS)
            }
            SectionCard("03", "Mazmorras", "Lugares y desafíos de la saga") {
                onNavigate(MainSection.DUNGEONS)
            }
            Text("Desarrollo de Aplicaciones Móviles I · Segundo avance",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun SectionCard(number: String, title: String, desc: String, onClick: () -> Unit) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(Modifier.padding(18.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(number, color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleLarge)
            Column {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(desc, style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
