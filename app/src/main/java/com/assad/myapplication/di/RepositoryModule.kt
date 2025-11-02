package com.assad.myapplication.di

import com.assad.myapplication.data.repository.JokeRepositoryImpl
import com.assad.myapplication.domain.JokeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds //bind interface to its implementation
    @Singleton
    abstract fun bindJokeRepository(
        jokeRepositoryImpl: JokeRepositoryImpl
    ): JokeRepository

}