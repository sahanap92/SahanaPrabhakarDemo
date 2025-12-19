package com.example.sahanaprabhakardemo.data.repository

import com.example.sahanaprabhakardemo.data.datasource.FakeHoldingsLocalDataSource
import com.example.sahanaprabhakardemo.data.datasource.FakeHoldingsRemoteDataSource
import com.example.sahanaprabhakardemo.domain.db.HoldingEntity
import com.example.sahanaprabhakardemo.utils.fakeApiResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HoldingsRepositoryImplTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `returns local data when cache exists`() = runTest {
        // GIVEN
        val localEntities = listOf(
            HoldingEntity(
                symbol = "TCS",
                quantity = 10,
                ltp = 100.0,
                avgPrice = 90.0,
                close = 95.0
            )
        )

        val localDataSource = FakeHoldingsLocalDataSource(
            data = localEntities.toMutableList()
        )

        val remoteDataSource = FakeHoldingsRemoteDataSource(
            response = fakeApiResponse()
        )

        val repository = HoldingsRepositoryImpl(
            remoteDataSource = remoteDataSource,
            localDataSource = localDataSource
        )

        // WHEN
        val result = repository.getUserHoldings()

        // THEN
        assert(result.userHoldings.size == 1)
        assert(result.userHoldings.first().symbol == "TCS")
    }

    @Test
    fun `fetches remote and saves locally when cache empty`() = runTest {
        val localDataSource = FakeHoldingsLocalDataSource()

        val remoteDataSource = FakeHoldingsRemoteDataSource(
            response = fakeApiResponse()
        )

        val repository = HoldingsRepositoryImpl(
            remoteDataSource = remoteDataSource,
            localDataSource = localDataSource
        )

        val result = repository.getUserHoldings()

        assert(result.userHoldings.isNotEmpty())
        assert(localDataSource.getHoldings().isNotEmpty())
    }

}
