package com.example.sahanaprabhakardemo.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.sahanaprabhakardemo.R
import com.example.sahanaprabhakardemo.domain.HoldingsData
import com.example.sahanaprabhakardemo.presentation.ui.theme.SahanaPrabhakarDemoTheme
import com.example.sahanaprabhakardemo.utils.isOnline
import com.example.sahanaprabhakardemo.viewmodel.HoldingsUiState
import com.example.sahanaprabhakardemo.viewmodel.HoldingsViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val viewModel: HoldingsViewModel by viewModel()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SahanaPrabhakarDemoTheme {
                var holdingsData by remember { mutableStateOf<HoldingsData?>(null) }
                var showOfflineBanner by rememberSaveable { mutableStateOf(false) }

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colorResource(R.color.white)),
                    topBar = {
                        Column {
                            TopAppBar(
                                title = {
                                    Text(
                                        text = "Holdings",
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            )
                            if (showOfflineBanner) {
                                OfflineBanner {
                                    viewModel.fetchHoldings()
                                }
                            }
                        }
                    },
                    bottomBar = {
                        if (holdingsData != null) {
                            ProfitLossBottomSheet(
                                holdingsData = holdingsData!!,
                                modifier = Modifier
                            )
                        }
                    }
                ) { innerPadding ->

                    val uiState by viewModel.uiState.collectAsState()


                    val context = LocalContext.current

                    when (uiState) {
                        is HoldingsUiState.Loading -> {
                            ProgressBarUi()
                        }

                        is HoldingsUiState.Success -> {
                            holdingsData = (uiState as HoldingsUiState.Success).holdingsData
                            val userHoldings = holdingsData!!.userHoldings
                            showOfflineBanner = userHoldings.isNotEmpty() && context.isOnline().not()
                            HoldingsList(
                                userHoldings = userHoldings,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                        is HoldingsUiState.Error -> {
                            val message =
                                if (context.isOnline())
                                    (uiState as HoldingsUiState.Error).message
                                else
                                    stringResource(R.string.offline)
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(colorResource(R.color.white)),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = message,
                                    modifier = Modifier.padding(dimensionResource(R.dimen.dimen_16dp)),
                                    color = colorResource(R.color.red),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = stringResource(R.string.refresh),
                                    modifier = Modifier
                                        .padding(dimensionResource(R.dimen.dimen_20dp))
                                        .clickable { viewModel.fetchHoldings() },
                                    color = colorResource(R.color.red),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }
        viewModel.fetchHoldings()
    }
}

@Composable
fun ProgressBarUi(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.white)),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}
