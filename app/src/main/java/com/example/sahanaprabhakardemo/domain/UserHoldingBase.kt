package com.example.sahanaprabhakardemo.domain

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class UserHoldingBase(
    val data: HoldingsData,
)

@Serializable
data class HoldingsData(
    val userHoldings: List<UserHolding>,
    val currentValue: Double,
    val totalInvestment: Double,
    val todaysPnL: Double,
    val totalPnL: Double
)

@Serializable
data class UserHolding(
    val symbol: String,
    val quantity: Int,
    val ltp: Double,
    val close: Double,
    val pnl: Double
)