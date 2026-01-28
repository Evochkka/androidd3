package ru.fefu.task_3.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import ru.fefu.task_3.data.AnimeRepository
import ru.fefu.task_3.model.Anime
import ru.fefu.task_3.model.AnimeFilter

sealed interface AnimeListState {
    object Loading : AnimeListState
    data class Error(val message: String, val canRetry: Boolean = true) : AnimeListState
    object Empty : AnimeListState
    data class Success(val anime: List<Anime>) : AnimeListState
}

data class AnimeUiState(
    val query: String = "",
    val filter: AnimeFilter = AnimeFilter.ALL,
    val favourites: Set<Int> = emptySet(),
    val listState: AnimeListState = AnimeListState.Loading,
    val allAnimes: List<Anime> = emptyList(),
)

class AnimeViewModel(private val repository: AnimeRepository = AnimeRepository()) : ViewModel() {

    var uiState by mutableStateOf(AnimeUiState())
        private set

    init {
        loadAnime()
    }

    private var searchJob: Job? = null

    private fun loadAnime() {
        val query = uiState.query.trim()
        searchJob?.cancel()

        uiState = uiState.copy(
            listState = AnimeListState.Loading
        )

        searchJob = viewModelScope.launch {
            try {
                val result = repository.searchAnime(query)

                val newState = if (result.isEmpty()) {
                    AnimeListState.Empty
                } else {
                    AnimeListState.Success(result)
                }

                uiState = uiState.copy(
                    listState = newState,
                    allAnimes = result
                )
            } catch (ex: Exception) {
                ex.printStackTrace()
                uiState = uiState.copy(
                    listState = AnimeListState.Error(
                        message = "Ошибка загрузки: ${ex.message ?: "Неизвестная ошибка"}",
                        canRetry = true
                    )
                )
            }
        }
    }

    fun onQueryChange(query: String) {
        uiState = uiState.copy(query = query)
    }

    fun onFilterChange(filter: AnimeFilter) {
        uiState = uiState.copy(filter = filter)
    }

    fun onToggleFavourites(id: Int) {
        val favourites = uiState.favourites
        uiState = uiState.copy(
            favourites = if (id in favourites) favourites - id else favourites + id
        )
    }

    fun search() {
        loadAnime()
    }

    fun retry() {
        loadAnime()
    }

    fun animeById(id: Int): Anime? =
        uiState.allAnimes.firstOrNull { it.id == id }

    val visibleAnime: List<Anime>
        get() {
            val filtered = when (uiState.filter) {
                AnimeFilter.ALL -> uiState.allAnimes
                AnimeFilter.FAVOURITES -> uiState.allAnimes.filter { it.id in uiState.favourites }
            }

            return if (uiState.query.isBlank()) {
                filtered
            } else {
                filtered.filter { anime ->
                    anime.title.contains(uiState.query, ignoreCase = true)
                }
            }
        }
}