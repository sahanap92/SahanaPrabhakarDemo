package com.example.sahanaprabhakardemo.viewmodel

import com.example.sahanaprabhakardemo.data.repository.HoldingsRepository
import com.example.sahanaprabhakardemo.domain.HoldingsData
import com.example.sahanaprabhakardemo.utils.fakeDomainHoldings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HoldingsViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `emits Success when repository returns data`() = runTest {
        val fakeRepository = object : HoldingsRepository {
            override suspend fun getUserHoldings(): HoldingsData {
                return fakeDomainHoldings()
            }
        }

        val viewModel = HoldingsViewModel(fakeRepository)

        viewModel.fetchHoldings()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assert(state is HoldingsUiState.Success)
    }
}
