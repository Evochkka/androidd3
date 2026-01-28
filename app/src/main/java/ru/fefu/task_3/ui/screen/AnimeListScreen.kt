// ru.fefu.task_3.ui.screen/AnimeListScreen.kt
package ru.fefu.task_3.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.fefu.task_3.model.Anime
import ru.fefu.task_3.model.AnimeFilter
import ru.fefu.task_3.ui.viewmodel.AnimeListState
import ru.fefu.task_3.ui.viewmodel.AnimeUiState
import ru.fefu.task_3.ui.widget.AnimeCard
import ru.fefu.task_3.ui.widget.FilterRow

private fun AnimeListState.isLoading(): Boolean = this is AnimeListState.Loading
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeListScreen(
    state: AnimeUiState,
    anime: List<Anime>,
    onSearch: () -> Unit,
    onSearchChange: (String) -> Unit,
    onFilterChange: (AnimeFilter) -> Unit,
    onToggleFavourite: (Int) -> Unit,
    onSelect: (Int) -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Аниме Шикимори") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = onSearchChange,
                    modifier = Modifier.weight(1f),
                    label = { Text("Поиск аниме") },
                    singleLine = true
                )

                Button(
                    onClick = onSearch,
                    enabled = !state.listState.isLoading()
                ) { Text("Найти") }
            }

            Spacer(modifier = Modifier.height(8.dp))

            FilterRow(filter = state.filter, onFilterChange = onFilterChange)

            Spacer(modifier = Modifier.height(12.dp))

            when (val listState = state.listState) {
                is AnimeListState.Loading -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Загрузка...")
                    }
                }

                is AnimeListState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Ошибка",
                            color = Color.Red,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = listState.message,
                            textAlign = TextAlign.Center,
                            color = Color.Gray
                        )

                        if (listState.canRetry) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = onRetry) {
                                Text("Повторить")
                            }
                        }
                    }
                }

                AnimeListState.Empty -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Ничего не найдено")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Попробуйте изменить запрос или фильтр",
                            color = Color.Gray,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                is AnimeListState.Success -> {
                    if (anime.isEmpty()) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Ничего не найдено")
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Попробуйте изменить запрос или фильтр",
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(items = anime, key = { it.id }) { item ->
                                AnimeCard(
                                    anime = item,
                                    isFavourite = item.id in state.favourites,
                                    onToggleFavourite = { onToggleFavourite(item.id) },
                                    onClick = { onSelect(item.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
