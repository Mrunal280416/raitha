package com.raithavarta.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.raithavarta.models.FarmerStoryEntity

@Dao
interface FarmerStoryDao {
    @Query("SELECT * FROM farmer_stories ORDER BY id ASC")
    fun observeStories(): LiveData<List<FarmerStoryEntity>>

    @Query("SELECT COUNT(*) FROM farmer_stories")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStories(stories: List<FarmerStoryEntity>)
}
