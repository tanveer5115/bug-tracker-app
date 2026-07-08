package com.tanveer.bugtracker.data

import com.tanveer.bugtracker.network.IssueApiService
import com.tanveer.bugtracker.network.toEntity
import com.tanveer.bugtracker.sync.SyncScheduler
import kotlinx.coroutines.flow.Flow

class IssueRepository(
    private val dao: IssueDao,
    private val api: IssueApiService,
    private val syncScheduler: SyncScheduler
) {

    fun observeIssues(): Flow<List<IssueEntity>> =
        dao.observeIssues()

    suspend fun createIssue(issue: IssueEntity) {
        dao.insertIssue(
            issue.copy(syncStatus = "PENDING")
        )
        syncScheduler.schedule()
    }

    suspend fun updateIssue(issue: IssueEntity) {
        dao.updateIssue(
            issue.copy(
                updatedAt = System.currentTimeMillis(),
                syncStatus = "PENDING"
            )
        )
        syncScheduler.schedule()
    }

    suspend fun deleteIssue(id: String) {
        dao.markDeleted(id)
        syncScheduler.schedule()
    }

    suspend fun refreshFromServer() {
        val remoteIssues = api.getIssues()
        remoteIssues.forEach { dto ->
            dao.insertIssue(dto.toEntity())
        }
    }
}
