
package com.example.navegacion.ui.theme.screens.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.navegacion.data.translation.TextTranslator
import kotlinx.coroutines.CancellationException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import retrofit2.HttpException

data class CatalogEntry(
    val id: String,
    val name: String,
    val summary: String,
    val meta: String
)

fun friendlyError(error: Exception): String = when (error) {
    is UnknownHostException ->
        "No hay conexión a Internet. Comprueba el Wi-Fi o los datos."

    is SocketTimeoutException ->
        "La API tardó demasiado. Intenta de nuevo."

    is HttpException ->
        "El servidor devolvió un error HTTP ${error.code()}."

    else ->
        error.message ?: "No se pudo completar la consulta."
}

// Guardar traducciones para evitar repetirlas
private val translationCache = mutableMapOf<String, String>()

@Composable
private fun translatedText(original: String): String {

    val translated = remember(original) {
        mutableStateOf(
            translationCache[original] ?: original
        )
    }

    LaunchedEffect(original) {

        if (original.isNotBlank()) {

            val cached = translationCache[original]

            if (cached != null) {
                translated.value = cached
            } else {
                TextTranslator.translate(original) { result ->

                    translated.value = result

                    if (result != original) {
                        translationCache[original] = result
                    }
                }
            }
        }
    }

    return translated.value
}

@Composable
fun CatalogScreen(
    title: String,
    subtitle: String,
    section: MainSection,
    repositoryCall: suspend () -> List<CatalogEntry>,
    onOpenDetail: (String) -> Unit,
    onNavigate: (MainSection) -> Unit
) {

    var query by remember {
        mutableStateOf("")
    }

    var retry by remember {
        mutableIntStateOf(0)
    }

    val result by produceState<ScreenState<List<CatalogEntry>>>(
        ScreenState.Loading, retry
    ) {

        value = ScreenState.Loading

        value = try {
            ScreenState.Success(repositoryCall())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            ScreenState.Error(friendlyError(e))
        }
    }

    ZeldaScaffold(title, section, onNavigate) { padding ->

        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp)
        ) {

            Spacer(Modifier.height(16.dp))

            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                singleLine = true,
                placeholder = {
                    Text("Buscar por nombre...")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(Modifier.height(14.dp))

            when (val state = result) {

                ScreenState.Loading -> {

                    LinearProgressIndicator(
                        Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(16.dp))

                    Text("Consultando Zelda API...")
                }

                is ScreenState.Error -> {

                    Column(
                        verticalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {

                        Text(
                            state.message,
                            color = MaterialTheme.colorScheme.error
                        )

                        Button(onClick = { retry++ }) {
                            Text("Reintentar")
                        }
                    }
                }

                is ScreenState.Success -> {

                    val filtered = state.data.filter {
                        it.name.contains(
                            query.trim(),
                            ignoreCase = true
                        )
                    }

                    Text(
                        "${filtered.size} resultados",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.height(12.dp))

                    if (filtered.isEmpty()) {

                        Text("No se encontraron resultados.")

                    } else {

                        LazyColumn(
                            contentPadding =
                                PaddingValues(bottom = 24.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {

                            items(
                                filtered,
                                key = { it.id }
                            ) { item ->

                                // Traducir descripción
                                val summarySpanish =
                                    translatedText(item.summary)

                                // Traducir información secundaria
                                val metaSpanish =
                                    translatedText(item.meta)

                                ElevatedCard(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            onOpenDetail(item.id)
                                        },
                                    shape = RoundedCornerShape(18.dp)
                                ) {

                                    Column(
                                        Modifier.padding(16.dp),
                                        verticalArrangement =
                                            Arrangement.spacedBy(6.dp)
                                    ) {

                                        // Nombre original
                                        Text(
                                            item.name,
                                            style = MaterialTheme
                                                .typography.titleMedium,
                                            fontWeight =
                                                FontWeight.SemiBold
                                        )

                                        // Información en español
                                        if (item.meta.isNotBlank()) {

                                            Text(
                                                metaSpanish,
                                                style = MaterialTheme
                                                    .typography.labelMedium,
                                                color = MaterialTheme
                                                    .colorScheme.primary
                                            )
                                        }

                                        // Descripción en español
                                        Text(
                                            summarySpanish.ifBlank {
                                                "Sin descripción disponible."
                                            },
                                            style = MaterialTheme
                                                .typography.bodyMedium,
                                            maxLines = 3,
                                            overflow =
                                                TextOverflow.Ellipsis
                                        )

                                        Text(
                                            "Ver detalles  ›",
                                            style = MaterialTheme
                                                .typography.labelLarge,
                                            color = MaterialTheme
                                                .colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
