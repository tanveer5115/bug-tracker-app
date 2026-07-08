package com.tanveer.bugtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "issues")
data class IssueEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val priority: String,
    val status: String,
    val creationDate: Long,
    val updatedAt: Long,
    val syncStatus: String = "PENDING",
    val isDeleted: Boolean = false
)
