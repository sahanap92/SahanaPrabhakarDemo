package com.example.sahanaprabhakardemo.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import com.example.sahanaprabhakardemo.R

@Composable
fun OfflineBanner(
    onRefresh: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorResource(R.color.light_gray))
            .padding(dimensionResource(R.dimen.dimen_12dp)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Offline mode. Showing cached data",
            modifier = Modifier.weight(1f),
            color = colorResource(R.color.black)
        )

        Text(
            text = "Refresh",
            color = colorResource(R.color.purple_700),
            modifier = Modifier.clickable { onRefresh() }
        )
    }
}
