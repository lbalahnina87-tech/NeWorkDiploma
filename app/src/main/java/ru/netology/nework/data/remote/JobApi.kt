package ru.netology.nework.data.remote

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import ru.netology.nework.data.dto.JobDto
import ru.netology.nework.data.dto.JobSaveRequest

interface JobApi {

    @GET("api/{userId}/jobs")
    suspend fun getJobsByUserId(
        @Path("userId") userId: Long,
    ): List<JobDto>

    @GET("api/my/jobs")
    suspend fun getMyJobs(): List<JobDto>

    @POST("api/my/jobs")
    suspend fun saveJob(
        @Body request: JobSaveRequest,
    ): JobDto

    @DELETE("api/my/jobs/{jobId}")
    suspend fun deleteJob(
        @Path("jobId") jobId: Long,
    )
}