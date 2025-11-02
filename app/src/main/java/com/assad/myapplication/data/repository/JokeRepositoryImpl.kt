package com.assad.myapplication.data.repository


import com.assad.myapplication.data.remote.JokeApiService
import com.assad.myapplication.data.remote.JokeResponse
import com.assad.myapplication.domain.JokeRepository
import javax.inject.Inject

class JokeRepositoryImpl @Inject constructor(
    private val apiService: JokeApiService // Hilt injects the service we made in NetworkModule
) : JokeRepository {

    override suspend fun getJoke(): JokeResponse {
        return apiService.getAnyJoke()
    }
}