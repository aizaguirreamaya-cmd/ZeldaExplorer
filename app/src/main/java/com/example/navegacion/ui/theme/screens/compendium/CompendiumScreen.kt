
package com.example.navegacion.ui.theme.screens.compendium

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.navegacion.data.compendium.CompendiumItem
import com.example.navegacion.data.translation.TextTranslator
import kotlinx.coroutines.CancellationException

private val Gold = Color(0xFFDFC17D)
private val DarkGreen = Color(0xFF101E17)
private val CardGreen = Color(0xFF23382B)
private val LightGreen = Color(0xFF315640)
private val WhiteText = Color(0xFFF5F1E6)
private val SecondaryText = Color(0xFFB6C5B8)

@Composable
fun CompendiumScreen(
    title: String,
    loadItems: suspend () -> List<CompendiumItem>
) {

    var elements by remember {
        mutableStateOf<List<CompendiumItem>>(emptyList())
    }

    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var search by remember { mutableStateOf("") }
    var retry by remember { mutableIntStateOf(0) }

    val translatedNames = remember {
        mutableStateMapOf<Int, String>()
    }

    LaunchedEffect(title, retry) {

        loading = true
        error = null

        try {

            elements = loadItems()

            elements.forEach { item ->
                TextTranslator.translate(item.name) {
                    translatedNames[item.id] = it
                }
            }

        } catch (e: CancellationException) {

            throw e

        } catch (e: Exception) {

            error = "No se pudo conectar con la API."

        } finally {

            loading = false
        }
    }

    val filteredItems = elements.filter {

        val spanishName =
            translatedNames[it.id] ?: it.name

        spanishName.contains(search, ignoreCase = true) ||
                it.name.contains(search, ignoreCase = true) ||
                it.description.contains(search, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkGreen)
            .padding(horizontal = 16.dp)
    ) {

        Text(
            text = "✦ COMPENDIO DE HYRULE",
            color = Gold,
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = title,
            color = WhiteText,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "Descubre los secretos del reino de Hyrule.",
            color = SecondaryText,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = search,

            onValueChange = { search = it },

            placeholder = {
                Text("Buscar en el compendio...")
            },

            leadingIcon = {
                Text(
                    text = "⌕",
                    fontSize = 28.sp,
                    color = Gold
                )
            },

            trailingIcon = {
                if (search.isNotEmpty()) {
                    TextButton(
                        onClick = { search = "" }
                    ) {
                        Text("✕", color = Gold)
                    }
                }
            },

            modifier = Modifier.fillMaxWidth(),

            singleLine = true,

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

        Spacer(Modifier.height(14.dp))

        when {

            loading -> {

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
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = "Cargando información del compendio",
                        color = SecondaryText,
                        fontSize = 12.sp
                    )
                }
            }

            error != null -> {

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
                        fontSize = 45.sp,
                        color = Gold
                    )

                    Text(
                        text = error ?: "",
                        color = WhiteText
                    )

                    Spacer(Modifier.height(12.dp))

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

            filteredItems.isEmpty() -> {

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),

                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "No se encontraron elementos.",
                        color = SecondaryText
                    )
                }
            }

            else -> {

                Surface(
                    color = LightGreen,
                    shape = RoundedCornerShape(20.dp)
                ) {

                    Text(
                        text = "✦ ${filteredItems.size} elementos encontrados",

                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 8.dp
                        ),

                        color = Gold,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(Modifier.height(14.dp))

                LazyColumn(

                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),

                    contentPadding = PaddingValues(
                        bottom = 24.dp
                    ),

                    verticalArrangement =
                        Arrangement.spacedBy(18.dp)

                ) {

                    items(
                        items = filteredItems,
                        key = { it.id }
                    ) { item ->

                        CompendiumCard(
                            item = item,

                            translatedName =
                                translatedNames[item.id]
                                    ?: item.name
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CompendiumCard(
    item: CompendiumItem,
    translatedName: String
) {

    var description by remember(item.id) {
        mutableStateOf(item.description)
    }

    var locations by remember(item.id) {
        mutableStateOf(
            item.commonLocations?.joinToString(", ") ?: ""
        )
    }

    var drops by remember(item.id) {
        mutableStateOf(
            item.drops?.joinToString(", ") ?: ""
        )
    }

    var cookingEffect by remember(item.id) {
        mutableStateOf(item.cookingEffect ?: "")
    }

    LaunchedEffect(item.id) {

        TextTranslator.translate(item.description) {
            description = it
        }

        TextTranslator.translate(
            item.commonLocations?.joinToString(", ") ?: ""
        ) {
            locations = it
        }

        TextTranslator.translate(
            item.drops?.joinToString(", ") ?: ""
        ) {
            drops = it
        }

        TextTranslator.translate(
            item.cookingEffect ?: ""
        ) {
            cookingEffect = it
        }
    }

    OutlinedCard(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(22.dp),

        border = BorderStroke(
            1.dp,
            Gold.copy(alpha = 0.55f)
        ),

        colors = CardDefaults.outlinedCardColors(
            containerColor = CardGreen
        )

    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {

                AsyncImage(
                    model = item.image,

                    contentDescription = translatedName,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(16.dp)),

                    contentScale = ContentScale.Fit
                )

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),

                    color = DarkGreen.copy(alpha = 0.9f),

                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text(
                        text = "N.º ${item.id}",

                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),

                        color = Gold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = translatedName.replaceFirstChar {
                        it.uppercase()
                    },

                    color = Gold,

                    style =
                        MaterialTheme.typography.headlineSmall,

                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(10.dp))

                HorizontalDivider(
                    color = Gold.copy(alpha = 0.35f)
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = description,
                    color = WhiteText,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )

                item.properties?.let { properties ->

                    if (
                        properties.attack != null ||
                        properties.defense != null
                    ) {

                        Spacer(Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),

                            horizontalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {

                            properties.attack?.let {

                                StatCard(
                                    icon = "⚔",
                                    title = "Ataque",
                                    value = it.toString(),
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            properties.defense?.let {

                                StatCard(
                                    icon = "◆",
                                    title = "Defensa",
                                    value = it.toString(),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                if (locations.isNotBlank()) {

                    InfoSection(
                        title = "◆ Ubicación",
                        description = locations
                    )
                }

                item.heartsRecovered?.let {

                    InfoSection(
                        title = "♥ Corazones recuperados",
                        description = it.toString()
                    )
                }

                if (drops.isNotBlank()) {

                    InfoSection(
                        title = "✦ Objetos obtenidos",
                        description = drops
                    )
                }

                if (cookingEffect.isNotBlank()) {

                    InfoSection(
                        title = "✦ Efecto al cocinar",
                        description = cookingEffect
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoSection(
    title: String,
    description: String
) {

    Spacer(Modifier.height(14.dp))

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = DarkGreen.copy(alpha = 0.55f),
        shape = RoundedCornerShape(14.dp)
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = title,
                color = Gold,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = description,
                color = SecondaryText,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun StatCard(
    icon: String,
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Surface(
        modifier = modifier,
        color = LightGreen,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(
            1.dp,
            Gold.copy(alpha = 0.3f)
        )
    ) {

        Column(
            modifier = Modifier.padding(14.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = icon,
                color = Gold,
                fontSize = 24.sp
            )

            Text(
                text = value,
                color = WhiteText,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = title,
                color = Gold,
                fontSize = 12.sp
            )
        }
    }
}
