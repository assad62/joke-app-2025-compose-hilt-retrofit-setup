package com.assad.myapplication.data.remote

import retrofit2.http.GET

interface JokeApiService {
    @GET("joke/Any?safe-mode")
    suspend fun getAnyJoke(): JokeResponse

}