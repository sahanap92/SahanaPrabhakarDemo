package com.example.sahanaprabhakardemo.data.mapper

import com.example.sahanaprabhakardemo.data.model.HoldingsDataDto
import com.example.sahanaprabhakardemo.data.model.UserHoldingDto
import com.example.sahanaprabhakardemo.domain.HoldingsData
import com.example.sahanaprabhakardemo.domain.UserHolding

fun HoldingsDataDto.toDomain(): HoldingsData{
    val currentValue = this.userHoldings.sumOf { it.ltp * it.quantity }
    val totalInvestment = this.userHoldings.sumOf { it.avgPrice * it.quantity }
    val totalPnL = currentValue - totalInvestment
    val todaysPnL = this.userHoldings.sumOf { (it.close - it.ltp) * it.quantity }
    return HoldingsData(
        userHoldings = this.userHoldings.map { it.toDomain() },
        currentValue = currentValue,
        totalInvestment = totalInvestment,
        todaysPnL = todaysPnL,
        totalPnL = totalPnL
    )
}

fun UserHoldingDto.toDomain(): UserHolding {
    val investedValue = quantity * avgPrice
    val currentValue = quantity * ltp
    val pnl = currentValue - investedValue

    return UserHolding(
        symbol = symbol,
        quantity = quantity,
        ltp = ltp,
        close = close,
        pnl = pnl
    )
}
