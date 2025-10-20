package com.interview.android.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.interview.android.data.database.model.PlaceDatabaseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(places: List<PlaceDatabaseEntity>)

    @Query("SELECT * FROM places ORDER BY distance")
    fun getAll(): Flow<List<PlaceDatabaseEntity>>

    @Query("SELECT * FROM places WHERE id=:id")
    fun findById(id: String): Flow<PlaceDatabaseEntity>
}