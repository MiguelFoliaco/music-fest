package com.example.music_fest.modules.ui.actions

import retrofit2.http.GET
import retrofit2.http.Query

interface MusicvService {
    @GET("search")
    suspend fun searchMusic(
        @Query("q") query: String
    ): MusicResponse
}