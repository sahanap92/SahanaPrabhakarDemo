package com.example.sahanaprabhakardemo.domain.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface HoldingsDao {

    @Query("SELECT * FROM holdings")
    suspend fun getAllHoldings(): List<HoldingEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHoldings(list: List<HoldingEntity>)

    @Query("DELETE FROM holdings")
    suspend fun clearAll()
}
