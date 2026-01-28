package ru.fefu.task_3.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.fefu.task_3.NetworkModule
import ru.fefu.task_3.data.remote.ShikimoriApi
import ru.fefu.task_3.data.remote.toDomainOrNull
import ru.fefu.task_3.model.Anime

class AnimeRepository(private val api: ShikimoriApi = NetworkModule.api) {
    suspend fun searchAnime(query: String): List<Anime> = withContext(Dispatchers.IO) {
        try {
            val result = api.getAnimes(search = query)
            result.mapNotNull { it.toDomainOrNull() }
        } catch (e: Exception) {
            throw Exception("Не удалось загрузить данные: ${e.message}", e)
        }
    }
}