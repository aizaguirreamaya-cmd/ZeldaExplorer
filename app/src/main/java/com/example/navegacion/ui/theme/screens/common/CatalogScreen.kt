
package com.example.navegacion.ui.theme.screens.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navegacion.data.translation.TextTranslator
import kotlinx.coroutines.CancellationException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import retrofit2.HttpException

private val Gold = Color(0xFFDFC17D)
private val DarkGreen = Color(0xFF101E17)
private val CardGreen = Color(0xFF23382B)
private val LightGreen = Color(0xFF315640)
private val WhiteText = Color(0xFFF5F1E6)
private val SecondaryText = Color(0xFFB6C5B8)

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

private val translationCache =
    mutableMapOf<String, String>()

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
        ScreenState.Loading,
        section,
        retry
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

    ZeldaScaffold(
        title,
        section,
        onNavigate
    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(DarkGreen)
                .padding(horizontal = 16.dp)

        ) {

            Spacer(Modifier.height(18.dp))

            Text(
                text = "✦ UNIVERSO ZELDA",
                color = Gold,
                fontSize = 11.sp,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = subtitle,
                color = SecondaryText,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(

                value = query,

                onValueChange = {
                    query = it
                },

                singleLine = true,

                placeholder = {
                    Text("Buscar por nombre...")
                },

                leadingIcon = {
                    Text(
                        text = "⌕",
                        color = Gold,
                        fontSize = 28.sp
                    )
                },

                trailingIcon = {
                    if (query.isNotEmpty()) {
                        TextButton(
                            onClick = { query = "" }
                        ) {
                            Text("✕", color = Gold)
                        }
                    }
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(18.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Gold,
                    unfocusedBorderColor =
                        Gold.copy(alpha = 0.5f),
                    focusedContainerColor = CardGreen,
                    unfocusedContainerColor = CardGreen,
                    focusedTextColor = WhiteText,
                    unfocusedTextColor = WhiteText,
                    cursorColor = Gold
                )
            )

            Spacer(Modifier.height(16.dp))

            when (val state = result) {

                ScreenState.Loading -> {

                    Column(

                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),

                        horizontalAlignment =
                            Alignment.CenterHorizontally,

                        verticalArrangement =
                            Arrangement.Center

                    ) {

                        CircularProgressIndicator(
                            color = Gold,
                            strokeWidth = 4.dp
                        )

                        Spacer(Modifier.height(16.dp))

                        Text(
                            text = "Explorando Hyrule...",
                            color = Gold,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Consultando Zelda API",
                            color = SecondaryText,
                            fontSize = 12.sp
                        )
                    }
                }

                is ScreenState.Error -> {

                    Column(

                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),

                        horizontalAlignment =
                            Alignment.CenterHorizontally,

                        verticalArrangement =
                            Arrangement.Center

                    ) {

                        Text(
                            text = "⚠",
                            color = Gold,
                            fontSize = 42.sp
                        )

                        Text(
                            text = state.message,
                            color = WhiteText
                        )

                        Spacer(Modifier.height(16.dp))

                        Button(
                            onClick = { retry++ },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = Gold,
                                contentColor = DarkGreen
                            )
                        ) {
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

                    Surface(

                        color = LightGreen,

                        shape = RoundedCornerShape(20.dp)

                    ) {

                        Text(
                            text = "✦ ${filtered.size} elementos encontrados",

                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 8.dp
                            ),

                            color = Gold,

                            fontSize = 12.sp,

                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    if (filtered.isEmpty()) {

                        Box(

                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),

                            contentAlignment = Alignment.Center

                        ) {

                            Text(
                                text = "No se encontraron resultados.",
                                color = SecondaryText
                            )
                        }

                    } else {

                        LazyColumn(

                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),

                            contentPadding =
                                PaddingValues(bottom = 24.dp),

                            verticalArrangement =
                                Arrangement.spacedBy(16.dp)

                        ) {

                            items(
                                items = filtered,
                                key = { it.id }
                            ) { item ->

                                ZeldaCatalogCard(
                                    item = item,
                                    section = section,

                                    onClick = {
                                        onOpenDetail(item.id)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ZeldaCatalogCard(
    item: CatalogEntry,
    section: MainSection,
    onClick: () -> Unit
) {

    val summarySpanish =
        translatedText(item.summary)

    val metaSpanish =
        translatedText(item.meta)

    val symbol = when (section) {

        MainSection.GAMES -> "⚔"

        MainSection.CHARACTERS -> "♙"

        MainSection.DUNGEONS -> "♜"

        else -> "✦"
    }

    OutlinedCard(

        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),

        shape = RoundedCornerShape(22.dp),

        border = BorderStroke(
            1.dp,
            Gold.copy(alpha = 0.55f)
        ),

        colors = CardDefaults.outlinedCardColors(
            containerColor = CardGreen
        )

    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(

                modifier = Modifier.fillMaxWidth(),

                verticalAlignment =
                    Alignment.CenterVertically,

                horizontalArrangement =
                    Arrangement.spacedBy(14.dp)

            ) {

                Surface(

                    modifier = Modifier.size(58.dp),

                    shape = RoundedCornerShape(16.dp),

                    color = LightGreen,

                    border = BorderStroke(
                        1.dp,
                        Gold.copy(alpha = 0.4f)
                    )

                ) {

                    Box(
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = symbol,
                            color = Gold,
                            fontSize = 30.sp
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = section.title.uppercase(),
                        color = SecondaryText,
                        fontSize = 10.sp,
                        letterSpacing = 1.sp
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = item.name,
                        color = Gold,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            HorizontalDivider(
                color = Gold.copy(alpha = 0.35f)
            )

            if (metaSpanish.isNotBlank()) {

                Spacer(Modifier.height(12.dp))

                Surface(

                    color = DarkGreen.copy(alpha = 0.6f),

                    shape = RoundedCornerShape(12.dp),

                    modifier = Modifier.fillMaxWidth()

                ) {

                    Text(
                        text = "✦ $metaSpanish",

                        modifier = Modifier.padding(12.dp),

                        color = Gold,

                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = summarySpanish.ifBlank {
                    "Sin descripción disponible."
                },

                color = WhiteText,

                style = MaterialTheme.typography.bodyMedium,

                lineHeight = 22.sp,

                maxLines = 4,

                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(16.dp))

            Button(

                onClick = onClick,

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(14.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Gold,
                    contentColor = DarkGreen
                )

            ) {

                Text(
                    text = "Ver detalles  ›",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
