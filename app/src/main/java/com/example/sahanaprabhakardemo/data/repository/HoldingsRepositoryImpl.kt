package com.example.sahanaprabhakardemo.data.repository

import com.example.sahanaprabhakardemo.data.datasource.HoldingsLocalDataSource
import com.example.sahanaprabhakardemo.data.datasource.HoldingsRemoteDataSource
import com.example.sahanaprabhakardemo.data.mapper.toDomain
import com.example.sahanaprabhakardemo.domain.HoldingsData
import com.example.sahanaprabhakardemo.domain.db.mapper.toDomain
import com.example.sahanaprabhakardemo.domain.db.mapper.toEntity

class HoldingsRepositoryImpl(
    private val remoteDataSource: HoldingsRemoteDataSource,
    private val localDataSource: HoldingsLocalDataSource
) : HoldingsRepository {

    override suspend fun getUserHoldings(): HoldingsData {
        val localHoldings = localDataSource.getHoldings()
        if (localHoldings.isNotEmpty()) {
            return localHoldings.toDomain()
        }
        val remoteResponse = remoteDataSource.getAllUserHoldings().data
        val entities = remoteResponse.userHoldings.map { it.toEntity() }
        localDataSource.saveHoldings(entities)
        return entities.toDomain()
    }

}