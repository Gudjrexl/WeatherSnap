package com.example.weathersnap.Repository


import com.example.weathersnap.Model.DraftReportEntity
import com.example.weathersnap.Model.ReportEntity
import com.example.weathersnap.Room.DraftReportDao
import com.example.weathersnap.Room.ReportDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ReportRepositoryImpl @Inject constructor(

    private val dao: ReportDao,
    private val daoDraft: DraftReportDao


) : ReportRepository {

    override suspend fun saveReport(
        report: ReportEntity
    ): Boolean {

        return try {

            dao.insertReport(report)

            true

        } catch (e: Exception) {

            false
        }
    }

    override fun getReports():
            Flow<List<ReportEntity>> {

        return dao.getReports()
    }





    override suspend fun saveDraft(
        draft: DraftReportEntity
    ) {

        daoDraft.saveDraft(draft)
    }

    override suspend fun getDraft():
            DraftReportEntity? {

        return daoDraft.getDraft()
    }

    override suspend fun clearDraft() {

        daoDraft.clearDraft()
    }
}