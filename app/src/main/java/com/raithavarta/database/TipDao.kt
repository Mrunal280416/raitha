package com.raithavarta.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.raithavarta.models.TipEntity

@Dao
interface TipDao {
    @Query("SELECT * FROM tips ORDER BY id ASC")
    fun observeTips(): LiveData<List<TipEntity>>

    @Query("SELECT * FROM tips WHERE cropType = :cropType ORDER BY id ASC")
    fun observeTipsByCrop(cropType: String): LiveData<List<TipEntity>>

    @Query("SELECT * FROM tips WHERE isBookmarked = 1 ORDER BY id ASC")
    fun observeBookmarkedTips(): LiveData<List<TipEntity>>

    @Query("SELECT COUNT(*) FROM tips")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTips(tips: List<TipEntity>)

    @Query("UPDATE tips SET isBookmarked = :bookmarked WHERE id = :tipId")
    suspend fun updateBookmark(tipId: Int, bookmarked: Boolean)
}
