
package com.example.navegacion.ui.theme.screens.common

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ZeldaScaffold(
    title: String,
    selected: MainSection,
    onNavigate: (MainSection) -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {

    val gold = Color(0xFFDFC17D)
    val darkGreen = Color(0xFF101E17)
    val cardGreen = Color(0xFF23382B)
    val lightGreen = Color(0xFF315640)
    val white = Color(0xFFF5F1E6)

    val bottomSections = listOf(
        MainSection.HOME,
        MainSection.GAMES,
        MainSection.CHARACTERS,
        MainSection.DUNGEONS
    )

    Scaffold(

        containerColor = darkGreen,

        topBar = {

            Surface(
                color = cardGreen,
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
                            .height(76.dp)
                            .padding(horizontal = 20.dp),

                        verticalAlignment =
                            Alignment.CenterVertically,

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(
                                text = "✦ ZELDA EXPLORER",
                                color = gold,
                                fontSize = 12.sp,
                                letterSpacing = 2.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(4.dp)
                            )

                            Text(
                                text = title,
                                color = white,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = "✦",
                            color = gold,
                            fontSize = 32.sp
                        )
                    }

                    HorizontalDivider(
                        color = gold.copy(alpha = 0.5f),
                        thickness = 1.dp
                    )
                }
            }
        },

        bottomBar = {

            Column {

                HorizontalDivider(
                    color = gold.copy(alpha = 0.5f),
                    thickness = 1.dp
                )

                NavigationBar(
                    containerColor = cardGreen,
                    contentColor = gold,
                    tonalElevation = 0.dp
                ) {

                    bottomSections.forEach { section ->

                        val symbol = when (section) {
                            MainSection.HOME -> "⌂"
                            MainSection.GAMES -> "⚔"
                            MainSection.CHARACTERS -> "♙"
                            MainSection.DUNGEONS -> "♜"
                            else -> "✦"
                        }

                        NavigationBarItem(

                            selected = selected == section,

                            onClick = {
                                onNavigate(section)
                            },

                            icon = {
                                Text(
                                    text = symbol,
                                    fontSize = 27.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },

                            label = {
                                Text(
                                    text = section.title,
                                    fontSize = 11.sp,
                                    fontWeight =
                                        FontWeight.Medium
                                )
                            },

                            alwaysShowLabel = true,

                            colors =
                                NavigationBarItemDefaults.colors(

                                    selectedIconColor = gold,

                                    selectedTextColor = gold,

                                    indicatorColor = lightGreen,

                                    unselectedIconColor =
                                        gold.copy(alpha = 0.75f),

                                    unselectedTextColor =
                                        white.copy(alpha = 0.8f)
                                )
                        )
                    }
                }
            }
        },

        content = content
    )
}