package com.holdemgto.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PreflopSpotDao {

    @Query(
        "SELECT * FROM preflop_spots " +
            "WHERE stackBb = :stackBb AND position = :position AND scenario = :scenario " +
            "ORDER BY row ASC, col ASC"
    )
    suspend fun getMatrix(stackBb: Int, position: String, scenario: String): List<PreflopSpotEntity>

    @Query(
        "SELECT * FROM preflop_spots " +
            "WHERE stackBb = :stackBb AND (raiseFreq + callFreq) >= 0.05 " +
            "ORDER BY RANDOM() LIMIT 1"
    )
    suspend fun getRandomPlayableSpot(stackBb: Int): PreflopSpotEntity?

    @Query("SELECT * FROM preflop_spots ORDER BY RANDOM() LIMIT 1")
    suspend fun getAnyRandomSpot(): PreflopSpotEntity?

    @Query("SELECT COUNT(*) FROM preflop_spots")
    suspend fun countAll(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(spots: List<PreflopSpotEntity>)
}
