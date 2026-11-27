package com.example.navegacion.ui.theme.screens.dungeons

import androidx.compose.runtime.Composable
import com.example.navegacion.data.repository.ZeldaRepository
import com.example.navegacion.ui.theme.screens.common.*

@Composable
fun DungeonsScreen(
    repository: ZeldaRepository,
    onOpenDetail: (String) -> Unit,
    onNavigate: (MainSection) -> Unit
) {
    CatalogScreen(
        title = "Mazmorras", subtitle = "Explora los desafíos de la saga",
        section = MainSection.DUNGEONS,
        repositoryCall = { repository.getDungeons().map {
            CatalogEntry(it.id, it.name, it.description.orEmpty(),
                "${it.appearances.size} apariciones")
        } },
        onOpenDetail = onOpenDetail, onNavigate = onNavigate
    )
}
