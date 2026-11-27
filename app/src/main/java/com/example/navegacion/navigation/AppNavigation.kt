package com.example.navegacion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val repository = remember { ZeldaRepository() }

    fun openSection(section: MainSection) {
        // Se navega a cada clase concreta: no al tipo sellado Destination.
        when (section) {
            MainSection.HOME -> navController.navigate(Destination.Home) {
                popUpTo<Destination.Home> { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
            MainSection.GAMES -> navController.navigate(Destination.Games) {
                popUpTo<Destination.Home> { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
            MainSection.CHARACTERS -> navController.navigate(Destination.Characters) {
                popUpTo<Destination.Home> { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
            MainSection.DUNGEONS -> navController.navigate(Destination.Dungeons) {
                popUpTo<Destination.Home> { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    NavHost(navController, startDestination = Destination.Home) {
        composable<Destination.Home> {
            HomeScreen(onNavigate = ::openSection)
        }
        composable<Destination.Games> {
            GamesScreen(repository,
                onOpenDetail = { navController.navigate(Destination.Detail(it, "game")) },
                onNavigate = ::openSection
            )
        }
        composable<Destination.Characters> {
            CharactersScreen(repository,
                onOpenDetail = { navController.navigate(Destination.Detail(it, "character")) },
                onNavigate = ::openSection
            )
        }
        composable<Destination.Dungeons> {
            DungeonsScreen(repository,
                onOpenDetail = { navController.navigate(Destination.Detail(it, "dungeon")) },
                onNavigate = ::openSection
            )
        }
        composable<Destination.Detail> { entry ->
            val route = entry.toRoute<Destination.Detail>()
            DetailScreen(route.itemId, route.kind, repository) {
                navController.popBackStack()
            }
        }
    }
}
