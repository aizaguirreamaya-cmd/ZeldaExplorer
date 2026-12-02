
package com.example.navegacion.ui.theme.screens.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navegacion.data.repository.ZeldaRepository
import com.example.navegacion.data.translation.TextTranslator
import com.example.navegacion.ui.theme.screens.common.ScreenState
import com.example.navegacion.ui.theme.screens.common.friendlyError
import kotlinx.coroutines.CancellationException

private val Gold = Color(0xFFDFC17D)
private val DarkGreen = Color(0xFF101E17)
private val CardGreen = Color(0xFF23382B)
private val LightGreen = Color(0xFF315640)
private val WhiteText = Color(0xFFF5F1E6)
private val SecondaryText = Color(0xFFB6C5B8)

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

    var retry by remember {
        mutableIntStateOf(0)
    }

    val category = when (kind) {
        "game" -> "VIDEOJUEGO"
        "character" -> "PERSONAJE"
        "dungeon" -> "MAZMORRA"
        else -> "EXPLORACIÓN"
    }

    val symbol = when (kind) {
        "game" -> "⚔"
        "character" -> "♙"
        "dungeon" -> "♜"
        else -> "✦"
    }

    val result by produceState<ScreenState<DetailUi>>(
        ScreenState.Loading,
        itemId,
        kind,
        retry
    ) {

        value = ScreenState.Loading

        value = try {

            val info = when (kind) {

                "game" -> repository.getGame(itemId).let {

                    DetailUi(
                        it.name,
                        it.description.orEmpty(),
                        listOf(
                            "Desarrollador" to
                                    it.developer.orEmpty(),

                            "Distribuidor" to
                                    it.publisher.orEmpty(),

                            "Lanzamiento" to
                                    it.releasedDate?.trim().orEmpty()
                        )
                    )
                }

                "character" ->
                    repository.getCharacter(itemId).let {

                        DetailUi(
                            it.name,
                            it.description.orEmpty(),
                            listOf(
                                "Género" to
                                        it.gender.orEmpty(),

                                "Raza" to
                                        it.race.orEmpty(),

                                "Apariciones" to
                                        it.appearances.size.toString()
                            )
                        )
                    }

                "dungeon" ->
                    repository.getDungeon(itemId).let {

                        DetailUi(
                            it.name,
                            it.description.orEmpty(),
                            listOf(
                                "Apariciones" to
                                        it.appearances.size.toString()
                            )
                        )
                    }

                else ->
                    error("Tipo de elemento desconocido")
            }

            ScreenState.Success(info)

        } catch (e: CancellationException) {

            throw e

        } catch (e: Exception) {

            ScreenState.Error(friendlyError(e))
        }
    }

    Scaffold(

        containerColor = DarkGreen,

        topBar = {

            Surface(
                color = CardGreen,
                shadowElevation = 4.dp
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 16.dp,
                                vertical = 10.dp
                            ),

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        TextButton(
                            onClick = onBack
                        ) {

                            Text(
                                text = "‹ Regresar",
                                color = Gold,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(Modifier.weight(1f))

                        Text(
                            text = "✦",
                            color = Gold,
                            fontSize = 28.sp
                        )
                    }

                    HorizontalDivider(
                        color = Gold.copy(alpha = 0.5f)
                    )
                }
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(DarkGreen)
                .verticalScroll(rememberScrollState())
                .padding(18.dp),

            verticalArrangement =
                Arrangement.spacedBy(18.dp)

        ) {

            Text(
                text = "✦ FICHA DE EXPLORACIÓN",
                color = Gold,
                fontSize = 11.sp,
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Bold
            )

            when (val state = result) {

                ScreenState.Loading -> {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 80.dp),

                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        CircularProgressIndicator(
                            color = Gold,
                            strokeWidth = 4.dp
                        )

                        Spacer(Modifier.height(18.dp))

                        Text(
                            text = "Explorando Hyrule...",
                            color = Gold,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Cargando información",
                            color = SecondaryText,
                            fontSize = 12.sp
                        )
                    }
                }

                is ScreenState.Error -> {

                    OutlinedCard(

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(20.dp),

                        border = BorderStroke(
                            1.dp,
                            Gold.copy(alpha = 0.5f)
                        ),

                        colors =
                            CardDefaults.outlinedCardColors(
                                containerColor = CardGreen
                            )
                    ) {

                        Column(

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally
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

                                colors =
                                    ButtonDefaults.buttonColors(
                                        containerColor = Gold,
                                        contentColor = DarkGreen
                                    )
                            ) {
                                Text("Reintentar")
                            }
                        }
                    }
                }

                is ScreenState.Success -> {

                    val info = state.data

                    // Tarjeta principal

                    OutlinedCard(

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(24.dp),

                        border = BorderStroke(
                            1.dp,
                            Gold.copy(alpha = 0.6f)
                        ),

                        colors =
                            CardDefaults.outlinedCardColors(
                                containerColor = CardGreen
                            )

                    ) {

                        Column(

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally

                        ) {

                            Surface(

                                modifier = Modifier.size(100.dp),

                                shape = RoundedCornerShape(24.dp),

                                color = LightGreen,

                                border = BorderStroke(
                                    1.dp,
                                    Gold.copy(alpha = 0.5f)
                                )

                            ) {

                                Box(
                                    contentAlignment =
                                        Alignment.Center
                                ) {

                                    Text(
                                        text = symbol,
                                        color = Gold,
                                        fontSize = 52.sp
                                    )
                                }
                            }

                            Spacer(Modifier.height(18.dp))

                            Text(
                                text = category,
                                color = SecondaryText,
                                fontSize = 12.sp,
                                letterSpacing = 2.sp
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = info.name,
                                color = Gold,
                                style = MaterialTheme
                                    .typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(12.dp))

                            HorizontalDivider(
                                color = Gold.copy(alpha = 0.35f)
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = "ARCHIVO DE HYRULE",
                                color = SecondaryText,
                                fontSize = 11.sp,
                                letterSpacing = 2.sp
                            )
                        }
                    }

                    // Descripción traducida

                    DetailDescription(info.description)

                    // Información adicional

                    val validFields = info.fields.filter {
                        it.second.isNotBlank()
                    }

                    if (validFields.isNotEmpty()) {

                        Text(
                            text = "Información adicional",
                            color = Gold,
                            style = MaterialTheme
                                .typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        validFields.forEach { (label, value) ->

                            DetailField(
                                label = label,
                                value = value
                            )
                        }
                    }

                    Button(

                        onClick = onBack,

                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp),

                        shape = RoundedCornerShape(16.dp),

                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor = Gold,
                                contentColor = DarkGreen
                            )

                    ) {

                        Text(
                            text = "‹ Volver al catálogo",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun DetailDescription(original: String) {

    var translated by remember(original) {
        mutableStateOf(original)
    }

    var translating by remember(original) {
        mutableStateOf(original.isNotBlank())
    }

    LaunchedEffect(original) {

        if (original.isNotBlank()) {

            TextTranslator.translate(original) {

                translated = it
                translating = false
            }
        }
    }

    OutlinedCard(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        border = BorderStroke(
            1.dp,
            Gold.copy(alpha = 0.45f)
        ),

        colors = CardDefaults.outlinedCardColors(
            containerColor = CardGreen
        )

    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = "✦ Descripción",
                color = Gold,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(12.dp))

            HorizontalDivider(
                color = Gold.copy(alpha = 0.3f)
            )

            Spacer(Modifier.height(14.dp))

            if (translating) {

                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = Gold,
                    trackColor = LightGreen
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    text = "Traduciendo al español...",
                    color = SecondaryText,
                    fontSize = 12.sp
                )

                Spacer(Modifier.height(10.dp))
            }

            Text(
                text = translated.ifBlank {
                    "Sin descripción disponible."
                },

                color = WhiteText,

                style = MaterialTheme.typography.bodyMedium,

                lineHeight = 24.sp
            )
        }
    }
}

@Composable
private fun DetailField(
    label: String,
    value: String
) {

    var translatedValue by remember(label, value) {
        mutableStateOf(value)
    }

    LaunchedEffect(label, value) {

        if (
            label == "Género" ||
            label == "Raza" ||
            label == "Lanzamiento"
        ) {

            TextTranslator.translate(value) {
                translatedValue = it
            }
        }
    }

    val symbol = when (label) {
        "Desarrollador" -> "⚙"
        "Distribuidor" -> "◆"
        "Lanzamiento" -> "▣"
        "Género" -> "♙"
        "Raza" -> "✦"
        "Apariciones" -> "▤"
        else -> "◆"
    }

    OutlinedCard(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(16.dp),

        border = BorderStroke(
            1.dp,
            Gold.copy(alpha = 0.35f)
        ),

        colors = CardDefaults.outlinedCardColors(
            containerColor = CardGreen
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment =
                Alignment.CenterVertically,

            horizontalArrangement =
                Arrangement.spacedBy(14.dp)

        ) {

            Surface(

                modifier = Modifier.size(48.dp),

                color = LightGreen,

                shape = RoundedCornerShape(12.dp)

            ) {

                Box(
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = symbol,
                        color = Gold,
                        fontSize = 25.sp
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = label,
                    color = Gold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = translatedValue,
                    color = WhiteText,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
