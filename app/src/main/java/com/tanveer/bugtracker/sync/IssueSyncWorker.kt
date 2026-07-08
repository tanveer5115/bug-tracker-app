package com.tanveer.bugtracker.sync

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.tanveer.bugtracker.data.IssueDao
import com.tanveer.bugtracker.network.IssueApiService
import com.tanveer.bugtracker.network.toDto
import com.tanveer.bugtracker.network.toEntity
import retrofit2.HttpException
import java.io.IOException

class IssueSyncWorker(
    appContext: Context,
    params: WorkerParameters,
    private val dao: IssueDao,
    private val api: IssueApiService
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        return try {
            val pending = dao.getPendingIssues()
            for (issue in pending) {
                when {
                    issue.isDeleted -> {
                        api.deleteIssue(issue.id)
                        dao.permanentlyDelete(issue)
                    }
                    else -> {
                        api.updateIssue(
                            issue.id,
                            issue.toDto()
                        )
                        dao.markSynced(issue.id)
                    }
                }
            }
            val remoteIssues = api.getIssues()
            remoteIssues.forEach {
                dao.insertIssue(it.toEntity())
            }
            Result.success()
        } catch (e: IOException) {
            Result.retry()
        } catch (e: HttpException) {
            if (e.code() >= 500) {
                Result.retry()
            } else {
                Result.failure()
            }
        }
    }
}
