package com.example.sahanaprabhakardemo.data.datasource

import com.example.sahanaprabhakardemo.data.model.UserHoldingBaseDto

interface HoldingsRemoteDataSource{
    suspend fun getAllUserHoldings() : UserHoldingBaseDto
}