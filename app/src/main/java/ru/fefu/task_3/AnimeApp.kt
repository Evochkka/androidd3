package ru.fefu.task_3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import ru.fefu.task_3.ui.screen.AnimeDetailScreen
import ru.fefu.task_3.ui.screen.AnimeListScreen
import ru.fefu.task_3.ui.viewmodel.AnimeViewModel

sealed class AnimeRoute(val route: String) {
    data object List : AnimeRoute("list")

    data object Detail : AnimeRoute("detail/{id}") {
        const val ARG_ID = "id"
        fun createRoute(id: Int): String = "detail/$id"
    }
}

@Composable
fun AnimeApp() {
    val holder: AnimeViewModel = viewModel()
    val state = holder.uiState
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = AnimeRoute.List.route) {
        composable(route = AnimeRoute.List.route) {
            AnimeListScreen(
                state = state,
                anime = holder.visibleAnime,
                onSearch = holder::search,
                onSearchChange = holder::onQueryChange,
                onFilterChange = holder::onFilterChange,
                onToggleFavourite = holder::onToggleFavourites,
                onSelect = { id ->
                    val anime = holder.animeById(id)
                    if (anime != null) {
                        navController.navigate(AnimeRoute.Detail.createRoute(id))
                    }
                },
                onRetry = holder::retry
            )
        }

        composable(
            route = AnimeRoute.Detail.route,
            arguments = listOf(navArgument(AnimeRoute.Detail.ARG_ID) { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt(AnimeRoute.Detail.ARG_ID) ?: -1
            val anime = holder.animeById(id)

            if (anime == null) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Аниме не найдено")
                    TextButton(onClick = { navController.popBackStack() }) {
                        Text("Вернуться назад")
                    }
                }
            } else {
                val state = holder.uiState
                AnimeDetailScreen(
                    anime = anime,
                    isFavourite = anime.id in state.favourites,
                    onBack = { navController.popBackStack() },
                    onToggleFavourite = { holder.onToggleFavourites(anime.id) }
                )
            }
        }
    }
}