package com.example.navegacion.ui.theme.screens.common

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ZeldaScaffold(
    title: String,
    selected: MainSection,
    onNavigate: (MainSection) -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            Surface(tonalElevation = 2.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().height(72.dp).padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("HYRULE ARCHIVE", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary)
                        Text(title, style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold)
                    }
                    Text("✦", style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.tertiary)
                }
            }
        },
        bottomBar = {
            NavigationBar {
                MainSection.entries.forEach { section ->
                    NavigationBarItem(
                        selected = selected == section,
                        onClick = { onNavigate(section) },
                        icon = { Text(section.symbol, style = MaterialTheme.typography.titleMedium) },
                        label = { Text(section.title) },
                        alwaysShowLabel = true
                    )
                }
            }
        },
        content = content
    )
}
