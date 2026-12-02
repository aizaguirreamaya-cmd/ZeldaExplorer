
package com.example.navegacion.ui.theme.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.navegacion.data.compendium.CompendiumItem
import com.example.navegacion.data.compendium.CompendiumRepository
import com.example.navegacion.ui.theme.screens.common.MainSection
import com.example.navegacion.ui.theme.screens.common.ZeldaScaffold
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import com.example.navegacion.R
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

@Composable
fun HomeScreen(onNavigate: (MainSection) -> Unit) {

    val repository = remember {
        CompendiumRepository()
    }

    var monsters by remember {
        mutableStateOf<List<CompendiumItem>>(emptyList())
    }

    var equipment by remember {
        mutableStateOf<List<CompendiumItem>>(emptyList())
    }

    var creatures by remember {
        mutableStateOf<List<CompendiumItem>>(emptyList())
    }

    var materials by remember {
        mutableStateOf<List<CompendiumItem>>(emptyList())
    }

    var treasure by remember {
        mutableStateOf<List<CompendiumItem>>(emptyList())
    }

    LaunchedEffect(Unit) {

        launch {
            monsters = loadImages {
                repository.getMonsters()
            }
        }

        launch {
            equipment = loadImages {
                repository.getEquipment()
            }
        }

        launch {
            creatures = loadImages {
                repository.getCreatures()
            }
        }

        launch {
            materials = loadImages {
                repository.getMaterials()
            }
        }

        launch {
            treasure = loadImages {
                repository.getTreasure()
            }
        }
    }

    val swordImage = findImage(
        equipment, "master sword"
    )

    val shieldImage = findImage(
        equipment, "hylian shield"
    )

    val monsterImage = findImage(
        monsters, "lynel"
    )

    val dungeonImage = findImage(
        monsters, "guardian stalker"
    )

    val creatureImage = findImage(
        creatures, "horse"
    )

    val fairyImage = findImage(
        creatures, "fairy"
    )

    val materialImage = findImage(
        materials, "silent princess"
    )

    val treasureImage = findImage(
        treasure, "treasure chest"
    )

    ZeldaScaffold(
        "Inicio",
        MainSection.HOME,
        onNavigate
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding = PaddingValues(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {


            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF23382B)
                    )
                ) {
                    Column {

                        Image(
                            painter = painterResource(
                                id = R.drawable.hyrule_portada
                            ),
                            contentDescription = "Paisaje de Hyrule",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp),
                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {

                            Text(
                                text = "TU AVENTURA EMPIEZA AQUÍ",
                                color = Color(0xFFDFC17D),
                                style = MaterialTheme.typography.labelMedium
                            )

                            Text(
                                text = "Explora Hyrule",
                                color = Color.White,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Descubre un mundo lleno de aventuras y secretos.",
                                color = Color(0xFFF5F1E6),
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Button(
                                onClick = {
                                    onNavigate(MainSection.GAMES)
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFDFC17D),
                                    contentColor = Color(0xFF101E17)
                                )
                            ) {
                                Text("Comenzar aventura")
                            }
                        }
                    }
                }
            }


            item {
                SectionTitle(
                    "Universo Zelda",
                    "Conoce la historia de la saga"
                )
            }

            item {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    MenuImageCard(
                        title = "Videojuegos",
                        subtitle = "Explora la saga",
                        image = swordImage,
                        modifier = Modifier.weight(1f)
                    ) {
                        onNavigate(MainSection.GAMES)
                    }

                    MenuImageCard(
                        title = "Personajes",
                        subtitle = "Habitantes de Hyrule",
                        image = fairyImage,
                        modifier = Modifier.weight(1f)
                    ) {
                        onNavigate(MainSection.CHARACTERS)
                    }
                }
            }

            item {

                MenuImageCard(
                    title = "Mazmorras",
                    subtitle = "Lugares y desafíos",
                    image = dungeonImage,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    onNavigate(MainSection.DUNGEONS)
                }
            }

            item {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline
                )
            }

            item {
                SectionTitle(
                    "Compendio de Hyrule",
                    "Descubre criaturas, armas y tesoros"
                )
            }

            item {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    MenuImageCard(
                        title = "Monstruos",
                        subtitle = "Enemigos de Hyrule",
                        image = monsterImage,
                        modifier = Modifier.weight(1f)
                    ) {
                        onNavigate(MainSection.MONSTERS)
                    }

                    MenuImageCard(
                        title = "Equipamiento",
                        subtitle = "Armas y escudos",
                        image = shieldImage,
                        modifier = Modifier.weight(1f)
                    ) {
                        onNavigate(MainSection.EQUIPMENT)
                    }
                }
            }

            item {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    MenuImageCard(
                        title = "Criaturas",
                        subtitle = "Fauna de Hyrule",
                        image = creatureImage,
                        modifier = Modifier.weight(1f)
                    ) {
                        onNavigate(MainSection.CREATURES)
                    }

                    MenuImageCard(
                        title = "Materiales",
                        subtitle = "Plantas y recursos",
                        image = materialImage,
                        modifier = Modifier.weight(1f)
                    ) {
                        onNavigate(MainSection.MATERIALS)
                    }
                }
            }

            item {

                MenuImageCard(
                    title = "Tesoros",
                    subtitle = "Descubre objetos valiosos",
                    image = treasureImage,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    onNavigate(MainSection.TREASURE)
                }
            }

            item {

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "✦ ZELDA EXPLORER ✦",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Desarrollo de Aplicaciones Móviles I",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

private suspend fun loadImages(
    loader: suspend () -> List<CompendiumItem>
): List<CompendiumItem> {

    return try {

        loader()

    } catch (e: CancellationException) {

        throw e

    } catch (e: Exception) {

        emptyList()
    }
}

private fun findImage(
    items: List<CompendiumItem>,
    name: String
): String {

    return items.firstOrNull {
        it.name.equals(name, ignoreCase = true) &&
                it.image.isNotBlank()
    }?.image

        ?: items.firstOrNull {
            it.name.contains(name, ignoreCase = true) &&
                    it.image.isNotBlank()
        }?.image

        ?: items.firstOrNull {
            it.image.isNotBlank()
        }?.image

        ?: ""
}

@Composable
private fun SectionTitle(
    title: String,
    subtitle: String
) {

    Column {

        Text(
            title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(4.dp))

        Text(
            subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun MenuImageCard(
    title: String,
    subtitle: String,
    image: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    OutlinedCard(
        modifier = modifier
            .height(180.dp)
            .clickable(onClick = onClick),

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.outlinedCardColors(
            containerColor = Color(0xFF23382B)
        )
    ) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            AsyncImage(
                model = image,
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0x44101E17),
                                Color(0xFF101E17)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {

                Text(
                    title,
                    color = Color(0xFFDFC17D),
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    subtitle,
                    color = Color.White,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
