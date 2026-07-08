package com.tanveer.bugtracker.network

import com.tanveer.bugtracker.data.IssueEntity

data class IssueDto(
    val id: String,
    val title: String,
    val description: String,
    val priority: String,
    val status: String,
    val creationDate: Long,
    val updatedAt: Long
)

fun IssueDto.toEntity(): IssueEntity = IssueEntity(
    id = id,
    title = title,
    description = description,
    priority = priority,
    status = status,
    creationDate = creationDate,
    updatedAt = updatedAt,
    syncStatus = "SYNCED",
    isDeleted = false
)

fun IssueEntity.toDto(): IssueDto = IssueDto(
    id = id,
    title = title,
    description = description,
    priority = priority,
    status = status,
    creationDate = creationDate,
    updatedAt = updatedAt
)
