package com.example.navegacion.ui.theme.screens.characters

import androidx.compose.runtime.Composable
import com.example.navegacion.data.repository.ZeldaRepository
import com.example.navegacion.ui.theme.screens.common.*

@Composable
fun CharactersScreen(
    repository: ZeldaRepository,
    onOpenDetail: (String) -> Unit,
    onNavigate: (MainSection) -> Unit
) {
    CatalogScreen(
        title = "Personajes", subtitle = "Héroes, aliados y habitantes de Hyrule",
        section = MainSection.CHARACTERS,
        repositoryCall = { repository.getCharacters().map {
            CatalogEntry(it.id, it.name, it.description.orEmpty(), it.race.orEmpty())
        } },
        onOpenDetail = onOpenDetail, onNavigate = onNavigate
    )
}
