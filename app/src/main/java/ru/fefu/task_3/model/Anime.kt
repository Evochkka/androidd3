package ru.fefu.task_3.model

data class Anime(
    val id: Int,
    val title: String,
    val year: String,
    val genre: String,
    val episodes: Int,
    val score: String?,
    val kind: String,
    val status: String,
    val description: String?,
)