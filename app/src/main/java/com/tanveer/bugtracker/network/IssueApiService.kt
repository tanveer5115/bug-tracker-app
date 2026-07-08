package com.tanveer.bugtracker.network

import retrofit2.Response
import retrofit2.http.*

interface IssueApiService {

    @GET("issues")
    suspend fun getIssues(): List<IssueDto>

    @POST("issues")
    suspend fun createIssue(
        @Body issue: IssueDto
    ): IssueDto

    @PUT("issues/{id}")
    suspend fun updateIssue(
        @Path("id") id: String,
        @Body issue: IssueDto
    ): IssueDto

    @DELETE("issues/{id}")
    suspend fun deleteIssue(
        @Path("id") id: String
    ): Response<Unit>
}
