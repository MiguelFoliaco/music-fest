package com.example.music_fest.modules.client

import com.example.music_fest.modules.ui.actions.MusicvService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient{
    private val retrofit = Retrofit.Builder()
        .baseUrl("http://192.168.80.41:3000/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: MusicvService = retrofit.create(MusicvService::class.java)
}