package com.example.sahanaprabhakardemo.di

import androidx.room.Room
import com.example.sahanaprabhakardemo.data.HoldingsApi
import com.example.sahanaprabhakardemo.data.datasource.HoldingsLocalDataSource
import com.example.sahanaprabhakardemo.data.datasource.HoldingsLocalDataSourceImpl
import com.example.sahanaprabhakardemo.data.datasource.HoldingsRemoteDataSource
import com.example.sahanaprabhakardemo.data.datasource.HoldingsRemoteDataSourceImpl
import com.example.sahanaprabhakardemo.data.repository.HoldingsRepository
import com.example.sahanaprabhakardemo.data.repository.HoldingsRepositoryImpl
import com.example.sahanaprabhakardemo.domain.db.HoldingsDatabase
import com.example.sahanaprabhakardemo.viewmodel.HoldingsViewModel
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val json = Json {
    ignoreUnknownKeys = true
}

val frameWorkModule = module {

    // Retrofit
    single {
        Retrofit.Builder()
            .baseUrl("http://35dee773a9ec441e9f38d5fc249406ce.api.mockbin.io/")
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            )
            .build()
    }

    single<HoldingsApi> {
        get<Retrofit>().create(HoldingsApi::class.java)
    }
    single {
        Room.databaseBuilder(
            androidContext(),
            HoldingsDatabase::class.java,
            "holdings_db"
        ).build()
    }
    single { get<HoldingsDatabase>().holdingsDao() }
    single<HoldingsRemoteDataSource> { HoldingsRemoteDataSourceImpl(get()) }
    single<HoldingsLocalDataSource> { HoldingsLocalDataSourceImpl(get()) }
    single<HoldingsRepository> { HoldingsRepositoryImpl(get(), get()) }
    viewModel { HoldingsViewModel(get()) }
}


