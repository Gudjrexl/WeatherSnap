package com.example.weathersnap.Room


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weathersnap.Model.DraftReportEntity

@Dao
interface DraftReportDao {

    @Insert(
        onConflict =
            OnConflictStrategy.REPLACE
    )
    suspend fun saveDraft(
        draft: DraftReportEntity
    )

    @Query(
        "SELECT * FROM draft_reports WHERE id = 1"
    )
    suspend fun getDraft():
            DraftReportEntity?

    @Query(
        "DELETE FROM draft_reports"
    )
    suspend fun clearDraft()
}