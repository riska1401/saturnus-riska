package com.example.saturnus_riska.data.api

import com.example.saturnus_riska.data.model.PhotoModel
import retrofit2.http.GET

interface PhotoApiService {
    @GET("list")
    suspend fun getPhotos(): List<PhotoModel>
}