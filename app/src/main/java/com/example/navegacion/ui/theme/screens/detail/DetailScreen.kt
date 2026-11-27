
package com.example.navegacion.ui.theme.screens.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.navegacion.data.repository.ZeldaRepository
import com.example.navegacion.data.translation.TextTranslator
import com.example.navegacion.ui.theme.screens.common.ScreenState
import com.example.navegacion.ui.theme.screens.common.friendlyError
import kotlinx.coroutines.CancellationException

data class DetailUi(
    val name: String,
    val description: String,
    val fields: List<Pair<String, String>>
)

@Composable
fun DetailScreen(
    itemId: String,
    kind: String,
    repository: ZeldaRepository,
    onBack: () -> Unit
) {
    var retry by remember { mutableIntStateOf(0) }

    val result by produceState<ScreenState<DetailUi>>(
        ScreenState.Loading, itemId, kind, retry
    ) {
        value = ScreenState.Loading

        value = try {
            val info = when (kind) {
                "game" -> repository.getGame(itemId).let {
                    DetailUi(
                        it.name,
                        it.description.orEmpty(),
                        listOf(
                            "Desarrollador" to it.developer.orEmpty(),
                            "Distribuidor" to it.publisher.orEmpty(),
                            "Lanzamiento" to it.releasedDate?.trim().orEmpty()
                        )
                    )
                }

                "character" -> repository.getCharacter(itemId).let {
                    DetailUi(
                        it.name,
                        it.description.orEmpty(),
                        listOf(
                            "Género" to it.gender.orEmpty(),
                            "Raza" to it.race.orEmpty(),
                            "Apariciones" to it.appearances.size.toString()
                        )
                    )
                }

                "dungeon" -> repository.getDungeon(itemId).let {
                    DetailUi(
                        it.name,
                        it.description.orEmpty(),
                        listOf(
                            "Apariciones" to it.appearances.size.toString()
                        )
                    )
                }

                else -> error("Tipo de elemento desconocido")
            }

            ScreenState.Success(info)

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            ScreenState.Error(friendlyError(e))
        }
    }

    Scaffold(topBar = {
        Surface(tonalElevation = 2.dp) {
            Row(Modifier.fillMaxWidth().padding(12.dp)) {
                TextButton(onClick = onBack) {
                    Text("‹ Regresar")
                }
            }
        }
    }) { padding ->

        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                "FICHA DE EXPLORACIÓN",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            when (val state = result) {

                ScreenState.Loading -> {
                    LinearProgressIndicator(Modifier.fillMaxWidth())
                    Text("Cargando información...")
                }

                is ScreenState.Error -> {
                    Text(
                        state.message,
                        color = MaterialTheme.colorScheme.error
                    )

                    Button(onClick = { retry++ }) {
                        Text("Reintentar")
                    }
                }

                is ScreenState.Success -> {

                    // Traducción automática de la descripción
                    val original = state.data.description

                    val translatedState = remember(original) {
                        mutableStateOf(original)
                    }

                    val translatingState = remember(original) {
                        mutableStateOf(original.isNotBlank())
                    }

                    LaunchedEffect(original) {
                        if (original.isNotBlank()) {
                            TextTranslator.translate(original) { translation ->
                                translatedState.value = translation
                                translatingState.value = false
                            }
                        }
                    }

                    Text(
                        state.data.name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {

                        Column(
                            Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Text(
                                "Descripción",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )

                            if (translatingState.value) {
                                LinearProgressIndicator(
                                    Modifier.fillMaxWidth()
                                )
                                Text("Traduciendo al español...")
                            } else {
                                Text(
                                    translatedState.value.ifBlank {
                                        "Sin descripción disponible."
                                    }
                                )
                            }
                        }
                    }

                    state.data.fields
                        .filter { it.second.isNotBlank() }
                        .forEach { (label, value) ->

                            OutlinedCard(
                                shape = RoundedCornerShape(12.dp)
                            ) {

                                Column(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp)
                                ) {

                                    Text(
                                        label,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Text(
                                        value,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            }
                        }
                }
            }
        }
    }
}
