package com.example.weathersnap.Repository

import com.example.weathersnap.Model.DraftReportEntity
import com.example.weathersnap.Model.ReportEntity
import kotlinx.coroutines.flow.Flow


interface ReportRepository {

    suspend fun saveReport(
        report: ReportEntity
    ): Boolean

    fun getReports():
            Flow<List<ReportEntity>>



    suspend fun saveDraft(
        draft: DraftReportEntity
    )

    suspend fun getDraft():
            DraftReportEntity?

    suspend fun clearDraft()

}

