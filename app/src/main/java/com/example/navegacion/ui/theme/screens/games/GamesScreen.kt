package com.example.navegacion.ui.theme.screens.games

import androidx.compose.runtime.Composable
import com.example.navegacion.data.repository.ZeldaRepository
import com.example.navegacion.ui.theme.screens.common.*

@Composable
fun GamesScreen(
    repository: ZeldaRepository,
    onOpenDetail: (String) -> Unit,
    onNavigate: (MainSection) -> Unit
) {
    CatalogScreen(
        title = "Juegos", subtitle = "Títulos de The Legend of Zelda",
        section = MainSection.GAMES,
        repositoryCall = { repository.getGames().map {
            CatalogEntry(it.id, it.name, it.description.orEmpty(), it.releasedDate?.trim().orEmpty())
        } },
        onOpenDetail = onOpenDetail, onNavigate = onNavigate
    )
}
