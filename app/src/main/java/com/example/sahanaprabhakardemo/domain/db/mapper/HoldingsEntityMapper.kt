package com.example.sahanaprabhakardemo.domain.db.mapper

import com.example.sahanaprabhakardemo.data.model.UserHoldingDto
import com.example.sahanaprabhakardemo.domain.HoldingsData
import com.example.sahanaprabhakardemo.domain.UserHolding
import com.example.sahanaprabhakardemo.domain.db.HoldingEntity

fun UserHoldingDto.toEntity(): HoldingEntity =
    HoldingEntity(
        symbol = symbol,
        quantity = quantity,
        ltp = ltp,
        avgPrice = avgPrice,
        close = close
    )


fun List<HoldingEntity>.toDomain(): HoldingsData{
    val currentValue = this.sumOf { it.ltp * it.quantity }
    val totalInvestment = this.sumOf { it.avgPrice * it.quantity }
    val totalPnL = currentValue - totalInvestment
    val todaysPnL = this.sumOf { (it.close - it.ltp) * it.quantity }
    return HoldingsData(
        userHoldings = this.map { it.toDomain() },
        currentValue = currentValue,
        totalInvestment = totalInvestment,
        todaysPnL = todaysPnL,
        totalPnL = totalPnL
    )
}

fun HoldingEntity.toDomain(): UserHolding {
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
