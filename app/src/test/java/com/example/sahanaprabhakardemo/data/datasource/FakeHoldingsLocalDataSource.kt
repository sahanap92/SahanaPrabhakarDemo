package com.example.sahanaprabhakardemo.data.datasource

import com.example.sahanaprabhakardemo.domain.db.HoldingEntity

class FakeHoldingsLocalDataSource(
    private var data: MutableList<HoldingEntity> = mutableListOf()
) : HoldingsLocalDataSource {

    override suspend fun getHoldings(): List<HoldingEntity> = data

    override suspend fun saveHoldings(list: List<HoldingEntity>) {
        data.clear()
        data.addAll(list)
    }
}
