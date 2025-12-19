package com.example.sahanaprabhakardemo.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.sahanaprabhakardemo.R
import com.example.sahanaprabhakardemo.domain.UserHolding
import com.example.sahanaprabhakardemo.utils.getFormattedPrice

@Composable
fun HoldingsList(
    userHoldings: List<UserHolding>,
    modifier: Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.white))
    ) {
        items(userHoldings) { holding ->
            HoldingItem(holding)
            HorizontalDivider(color = colorResource(R.color.light_gray))
        }
    }
}

@Composable
fun HoldingItem(
    holding: UserHolding
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = dimensionResource(R.dimen.dimen_16dp),
                vertical = dimensionResource(R.dimen.dimen_16dp)
            ),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Column {
            Text(
                text = holding.symbol,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.dark_gray)
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.dimen_14dp)))

            Row {
                Text(
                    text = stringResource(R.string.net_qty),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.light_gray)
                )
                Text(
                    text = " ${holding.quantity}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.dark_gray)
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Row {
                Text(
                    text = stringResource(R.string.ltp),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.light_gray)
                )
                Text(
                    text = getFormattedPrice(holding.ltp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.dark_gray)
                )
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.dimen_14dp)))

            val pnlColor =
                if (holding.pnl >= 0) colorResource(R.color.green) else colorResource(R.color.red)

            Row {
                Text(
                    text = stringResource(R.string.pnl),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.light_gray)
                )
                Text(
                    text = getFormattedPrice(holding.pnl),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = pnlColor
                )
            }
        }
    }
}

