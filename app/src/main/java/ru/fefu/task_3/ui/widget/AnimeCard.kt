package ru.fefu.task_3.ui.widget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ru.fefu.task_3.model.Anime

@Composable
fun AnimeCard(
    anime: Anime,
    isFavourite: Boolean,
    onToggleFavourite: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp, vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = anime.title, fontWeight = FontWeight.Bold)
                Text("Год: ${anime.year}")
                Text("Тип: ${anime.kind}")
                Text("Статус: ${anime.status}")
                if (anime.genre.isNotEmpty()) {
                    Text("Жанры: ${anime.genre}")
                }
                Text("Эпизоды: ${anime.episodes}")
                anime.score?.let {
                    Text("Рейтинг: $it")
                }
            }

            Text(
                text = if (isFavourite) "★" else "☆",
                color = if (isFavourite) Color.Yellow else Color.Gray,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .clickable(onClick = onToggleFavourite)
            )
        }
    }
}