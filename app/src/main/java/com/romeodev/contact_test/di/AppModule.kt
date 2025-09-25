package com.romeodev.contact_test.di

import com.romeodev.contact_test.data.repository.ContactRepository
import com.romeodev.contact_test.data.repository.InMemoryContactRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideIoDispatcher(): CoroutineDispatcher = Dispatchers.IO

    @Provides
    @Singleton
    fun provideContactRepository(
        dispatcher: CoroutineDispatcher
    ): ContactRepository = InMemoryContactRepository(dispatcher)
}