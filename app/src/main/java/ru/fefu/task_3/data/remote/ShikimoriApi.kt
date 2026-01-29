package ru.fefu.task_3.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface ShikimoriApi {
    @GET("api/animes")
    suspend fun getAnimes(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("order") order: String = "popularity",
        @Query("search") search: String? = null
    ): List<ShikimoriAnimeDto>
}