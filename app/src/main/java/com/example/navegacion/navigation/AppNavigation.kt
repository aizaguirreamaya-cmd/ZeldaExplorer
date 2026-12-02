
package com.example.navegacion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.navegacion.data.repository.ZeldaRepository
import com.example.navegacion.ui.theme.screens.characters.CharactersScreen
import com.example.navegacion.ui.theme.screens.detail.DetailScreen
import com.example.navegacion.ui.theme.screens.dungeons.DungeonsScreen
import com.example.navegacion.ui.theme.screens.games.GamesScreen
import com.example.navegacion.ui.theme.screens.home.HomeScreen
import com.example.navegacion.ui.theme.screens.common.MainSection
import com.example.navegacion.ui.theme.screens.compendium.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val repository = remember { ZeldaRepository() }

    fun openSection(section: MainSection) {

        when (section) {

            MainSection.HOME ->
                navController.navigate(Destination.Home) {
                    popUpTo<Destination.Home> {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }

            MainSection.GAMES ->
                navController.navigate(Destination.Games) {
                    popUpTo<Destination.Home> {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }

            MainSection.CHARACTERS ->
                navController.navigate(Destination.Characters) {
                    popUpTo<Destination.Home> {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }

            MainSection.DUNGEONS ->
                navController.navigate(Destination.Dungeons) {
                    popUpTo<Destination.Home> {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }

            MainSection.MONSTERS ->
                navController.navigate(Destination.Monsters) {
                    launchSingleTop = true
                }

            MainSection.EQUIPMENT ->
                navController.navigate(Destination.Equipment) {
                    launchSingleTop = true
                }

            MainSection.CREATURES ->
                navController.navigate(Destination.Creatures) {
                    launchSingleTop = true
                }

            MainSection.MATERIALS ->
                navController.navigate(Destination.Materials) {
                    launchSingleTop = true
                }

            MainSection.TREASURE ->
                navController.navigate(Destination.Treasure) {
                    launchSingleTop = true
                }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Destination.Home
    ) {

        composable<Destination.Home> {
            HomeScreen(onNavigate = ::openSection)
        }

        composable<Destination.Games> {
            GamesScreen(
                repository,
                onOpenDetail = {
                    navController.navigate(
                        Destination.Detail(it, "game")
                    )
                },
                onNavigate = ::openSection
            )
        }

        composable<Destination.Characters> {
            CharactersScreen(
                repository,
                onOpenDetail = {
                    navController.navigate(
                        Destination.Detail(it, "character")
                    )
                },
                onNavigate = ::openSection
            )
        }

        composable<Destination.Dungeons> {
            DungeonsScreen(
                repository,
                onOpenDetail = {
                    navController.navigate(
                        Destination.Detail(it, "dungeon")
                    )
                },
                onNavigate = ::openSection
            )
        }

        composable<Destination.Detail> { entry ->

            val route = entry.toRoute<Destination.Detail>()

            DetailScreen(
                route.itemId,
                route.kind,
                repository
            ) {
                navController.popBackStack()
            }
        }

        // Nuevas pantallas de Hyrule Compendium

        composable<Destination.Monsters> {
            CompendiumPage(
                onBack = { navController.popBackStack() }
            ) {
                MonstersScreen()
            }
        }

        composable<Destination.Equipment> {
            CompendiumPage(
                onBack = { navController.popBackStack() }
            ) {
                EquipmentScreen()
            }
        }

        composable<Destination.Creatures> {
            CompendiumPage(
                onBack = { navController.popBackStack() }
            ) {
                CreaturesScreen()
            }
        }

        composable<Destination.Materials> {
            CompendiumPage(
                onBack = { navController.popBackStack() }
            ) {
                MaterialsScreen()
            }
        }

        composable<Destination.Treasure> {
            CompendiumPage(
                onBack = { navController.popBackStack() }
            ) {
                TreasureScreen()
            }
        }
    }
}

@Composable
private fun CompendiumPage(
    onBack: () -> Unit,
    content: @Composable () -> Unit
) {
    Scaffold { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            TextButton(
                onClick = onBack,
                modifier = Modifier.padding(
                    horizontal = 8.dp
                )
            ) {
                Text("← Regresar")
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                content()
            }
        }
    }
}
