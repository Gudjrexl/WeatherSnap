package com.example.weathersnap.Room


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weathersnap.Model.ReportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportDao {

    @Insert(
        onConflict =
            OnConflictStrategy.REPLACE
    )
    suspend fun insertReport(
        report: ReportEntity
    )

    @Query(
        "SELECT * FROM reports ORDER BY id DESC"
    )
    fun getReports():
            Flow<List<ReportEntity>>
}