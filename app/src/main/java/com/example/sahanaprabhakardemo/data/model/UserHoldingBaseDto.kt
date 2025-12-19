package com.example.sahanaprabhakardemo.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserHoldingBaseDto(
    @SerialName("data") val data: HoldingsDataDto,
)

@Serializable
data class HoldingsDataDto(
    @SerialName("userHolding") val userHoldings: List<UserHoldingDto>,
)

@Serializable
data class UserHoldingDto(
    @SerialName("symbol")
    val symbol: String,
    @SerialName("quantity")
    val quantity: Int,
    @SerialName("ltp")
    val ltp: Double,
    @SerialName("avgPrice")
    val avgPrice: Double,
    @SerialName("close")
    val close: Double
)