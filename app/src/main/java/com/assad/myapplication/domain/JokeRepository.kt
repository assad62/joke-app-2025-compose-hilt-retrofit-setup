package com.assad.myapplication.domain
import com.assad.myapplication.data.remote.JokeResponse

interface JokeRepository {
    suspend fun getJoke(): JokeResponse
}