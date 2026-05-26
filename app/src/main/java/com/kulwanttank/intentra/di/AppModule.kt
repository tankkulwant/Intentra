package com.kulwanttank.intentra.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    // Providers will be added in Phase 2 (Room, Retrofit) and Phase 3 (ADK)
}
