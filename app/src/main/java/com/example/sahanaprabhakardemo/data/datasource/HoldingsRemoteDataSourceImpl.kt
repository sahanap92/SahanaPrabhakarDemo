package com.example.sahanaprabhakardemo.data.datasource

import com.example.sahanaprabhakardemo.data.HoldingsApi
import com.example.sahanaprabhakardemo.data.model.UserHoldingBaseDto
import retrofit2.HttpException

class HoldingsRemoteDataSourceImpl(private val api: HoldingsApi) : HoldingsRemoteDataSource {

    override suspend fun getAllUserHoldings() : UserHoldingBaseDto{
        val response = api.getHoldings()

        if (response.isSuccessful) {
            return response.body()
                ?: throw IllegalStateException("Empty response body")
        } else {
            throw HttpException(response)
        }
    }

}