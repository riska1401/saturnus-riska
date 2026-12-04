package com.example.saturnus_riska.data.api

import com.example.saturnus_riska.data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}