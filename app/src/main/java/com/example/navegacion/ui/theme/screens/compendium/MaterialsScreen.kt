
package com.example.navegacion.ui.theme.screens.compendium

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.example.navegacion.data.compendium.CompendiumRepository

@Composable
fun MaterialsScreen() {
    val repository = remember { CompendiumRepository() }

    CompendiumScreen(
        title = "Materiales",
        loadItems = { repository.getMaterials() }
    )
}
