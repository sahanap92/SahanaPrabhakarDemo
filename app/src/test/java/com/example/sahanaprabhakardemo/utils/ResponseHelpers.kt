package com.example.sahanaprabhakardemo.utils

import com.example.sahanaprabhakardemo.data.model.HoldingsDataDto
import com.example.sahanaprabhakardemo.data.model.UserHoldingBaseDto
import com.example.sahanaprabhakardemo.data.model.UserHoldingDto
import com.example.sahanaprabhakardemo.domain.HoldingsData
import com.example.sahanaprabhakardemo.domain.UserHolding

fun fakeApiResponse(): UserHoldingBaseDto {
    return UserHoldingBaseDto(
        data = HoldingsDataDto(
            userHoldings = listOf(
                UserHoldingDto(
                    symbol = "INFY",
                    quantity = 5,
                    ltp = 1500.0,
                    avgPrice = 1400.0,
                    close = 1450.0
                )
            )
        )
    )
}

fun fakeDomainHoldings(): HoldingsData =
    HoldingsData(
        userHoldings = listOf(
            UserHolding(
                symbol = "INFY",
                quantity = 10,
                ltp = 1500.0,
                close = 1450.0,
                pnl = 1452.0
            )
        ),
        totalInvestment = 14000.0,
        currentValue = 15000.0,
        totalPnL = 1000.0,
        todaysPnL = 1000.8
    )

