package com.example.sahanaprabhakardemo.data.repository

import com.example.sahanaprabhakardemo.domain.HoldingsData

interface HoldingsRepository {
    suspend fun getUserHoldings(): HoldingsData
}