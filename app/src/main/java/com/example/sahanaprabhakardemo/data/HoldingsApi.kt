package com.example.sahanaprabhakardemo.data

import com.example.sahanaprabhakardemo.data.model.UserHoldingBaseDto
import retrofit2.Response
import retrofit2.http.GET

interface HoldingsApi {
    @GET("/")
    suspend fun getHoldings(): Response<UserHoldingBaseDto>
}
