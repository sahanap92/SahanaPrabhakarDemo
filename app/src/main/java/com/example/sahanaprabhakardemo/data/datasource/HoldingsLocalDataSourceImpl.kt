package com.example.sahanaprabhakardemo.data.datasource

import com.example.sahanaprabhakardemo.domain.db.HoldingEntity
import com.example.sahanaprabhakardemo.domain.db.HoldingsDao

class HoldingsLocalDataSourceImpl(
    private val dao: HoldingsDao
) : HoldingsLocalDataSource {

    override suspend fun getHoldings(): List<HoldingEntity> =
        dao.getAllHoldings()

    override suspend fun saveHoldings(list: List<HoldingEntity>) {
        dao.clearAll()
        dao.insertHoldings(list)
    }
}
