package com.example.weathersnap.Room


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weathersnap.Model.LocationResult

@Dao
interface LocationDao {

    @Query(
        """
        SELECT * FROM locations
        WHERE name LIKE '%' || :query || '%'
        """
    )
    suspend fun searchLocation(
        query: String
    ): List<LocationResult>

    @Insert(
        onConflict =
            OnConflictStrategy.REPLACE
    )
    suspend fun insertLocation(
        location: LocationResult
    )
}