package com.example.sahanaprabhakardemo.data.datasource

import com.example.sahanaprabhakardemo.data.model.UserHoldingBaseDto

class FakeHoldingsRemoteDataSource(
    private val response: UserHoldingBaseDto
) : HoldingsRemoteDataSource {

    override suspend fun getAllUserHoldings(): UserHoldingBaseDto {
        return response
    }
}
