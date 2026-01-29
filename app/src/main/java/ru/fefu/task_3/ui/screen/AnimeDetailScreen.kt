package ru.fefu.task_3.ui.screen

import android.text.Html
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.fefu.task_3.model.Anime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeDetailScreen(
    anime: Anime,
    isFavourite: Boolean,
    onBack: () -> Unit,
    onToggleFavourite: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали аниме") },

                actions = {
                    Text(
                        text = if (isFavourite) "★" else "☆",
                        color = if (isFavourite) Color.Yellow else Color.Gray,
                        fontSize = 24.sp,
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clickable { onToggleFavourite() }
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            TextButton(onClick = onBack) { Text("Назад") }

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = anime.title,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Год выхода: ${anime.year}")
                    Text("Тип: ${anime.kind}")
                    Text("Статус: ${anime.status}")

                    Spacer(modifier = Modifier.height(8.dp))

                    if (anime.genre.isNotEmpty()) {
                        Text("Жанры: ${anime.genre}")
                    }

                    Text("Эпизодов: ${anime.episodes}")

                    anime.score?.let {
                        Text("Рейтинг: $it")
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Избранное: ${if (isFavourite) "Да ★" else "Нет ☆"}")
                }
            }
        }
    }
}