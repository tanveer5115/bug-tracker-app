package com.tanveer.bugtracker.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface IssueDao {

    @Query(
        """
        SELECT * FROM issues
        WHERE isDeleted = 0
        ORDER BY creationDate DESC
        """
    )
    fun observeIssues(): Flow<List<IssueEntity>>

    @Query("SELECT * FROM issues WHERE id = :id")
    suspend fun getIssue(id: String): IssueEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIssue(issue: IssueEntity)

    @Update
    suspend fun updateIssue(issue: IssueEntity)

    @Query(
        """
        UPDATE issues
        SET isDeleted = 1,
            syncStatus = 'PENDING'
        WHERE id = :id
        """
    )
    suspend fun markDeleted(id: String)

    @Query("SELECT * FROM issues WHERE syncStatus = 'PENDING'")
    suspend fun getPendingIssues(): List<IssueEntity>

    @Query(
        """
        UPDATE issues
        SET syncStatus = 'SYNCED'
        WHERE id = :id
        """
    )
    suspend fun markSynced(id: String)

    @Delete
    suspend fun permanentlyDelete(issue: IssueEntity)
}
