package com.example.sahanaprabhakardemo.data.datasource

import com.example.sahanaprabhakardemo.domain.db.HoldingEntity

interface HoldingsLocalDataSource {
    suspend fun getHoldings(): List<HoldingEntity>
    suspend fun saveHoldings(list: List<HoldingEntity>)
}
