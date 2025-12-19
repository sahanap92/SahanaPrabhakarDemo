package com.example.sahanaprabhakardemo.presentation.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.sahanaprabhakardemo.R
import com.example.sahanaprabhakardemo.domain.HoldingsData
import com.example.sahanaprabhakardemo.utils.getFormattedPrice

@Composable
fun ProfitLossBottomSheet(
    holdingsData: HoldingsData,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        HorizontalDivider(color = colorResource(R.color.light_gray))
        Column(
            modifier = modifier
                .fillMaxWidth()
                .background(colorResource(R.color.light_gray1))
                .animateContentSize(
                    animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
                )
                .clickable { expanded = !expanded }
                .padding(dimensionResource(R.dimen.dimen_16dp))
        ) {

            if (expanded) {
                Spacer(Modifier.height(dimensionResource(R.dimen.dimen_12dp)))
                SummaryRow(stringResource(R.string.current_value), holdingsData.currentValue)
                Spacer(Modifier.height(dimensionResource(R.dimen.dimen_12dp)))
                SummaryRow(stringResource(R.string.total_investment), holdingsData.totalInvestment)
                Spacer(Modifier.height(dimensionResource(R.dimen.dimen_12dp)))
                SummaryRow(
                    stringResource(R.string.todays_pnl),
                    holdingsData.todaysPnL,
                    isPnl = true
                )
                Spacer(Modifier.height(dimensionResource(R.dimen.dimen_12dp)))
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = dimensionResource(R.dimen.dimen_12dp)),
                    color = colorResource(R.color.light_gray)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = stringResource(R.string.profit_and_loss),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = colorResource(R.color.dark_gray2)
                    )

                    Spacer(Modifier.width(dimensionResource(R.dimen.dimen_4dp)))
                    Icon(
                        imageVector = if (expanded)
                            Icons.Default.KeyboardArrowDown
                        else
                            Icons.Default.KeyboardArrowUp,
                        contentDescription = null,
                        tint = colorResource(R.color.dark_gray2)
                    )
                }

                Text(
                    text = getFormattedPrice(holdingsData.totalPnL),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (holdingsData.totalPnL >= 0) colorResource(R.color.green) else colorResource(
                        R.color.red
                    )
                )
            }
        }

    }
}

@Composable
private fun SummaryRow(
    label: String,
    value: Double,
    isPnl: Boolean = false,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = colorResource(R.color.dark_gray2)
        )

        Row {
            Text(
                text = getFormattedPrice(value),
                fontSize = 14.sp,
                color = when {
                    !isPnl -> colorResource(R.color.dark_gray2)
                    value >= 0 -> colorResource(R.color.green)
                    else -> colorResource(R.color.red)
                }
            )
        }
    }
}


