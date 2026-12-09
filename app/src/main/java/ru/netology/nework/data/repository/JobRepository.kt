package ru.netology.nework.data.repository

import javax.inject.Inject
import javax.inject.Singleton
import ru.netology.nework.data.dto.JobSaveRequest
import ru.netology.nework.data.mapper.toDomain
import ru.netology.nework.data.remote.JobApi
import ru.netology.nework.domain.model.Job

@Singleton
class JobRepository @Inject constructor(
    private val jobApi: JobApi,
) {

    suspend fun getJobsByUserId(
        userId: Long,
    ): List<Job> {
        return jobApi
            .getJobsByUserId(userId)
            .map { jobDto ->
                jobDto.toDomain()
            }
    }

    suspend fun getMyJobs(): List<Job> {
        return jobApi
            .getMyJobs()
            .map { jobDto ->
                jobDto.toDomain()
            }
    }

    suspend fun saveJob(
        jobId: Long = 0,
        name: String,
        position: String,
        start: String,
        finish: String?,
        link: String?,
    ): Job {
        val request = JobSaveRequest(
            id = jobId,
            name = name,
            position = position,
            start = start,
            finish = finish,
            link = link,
        )

        return jobApi
            .saveJob(request)
            .toDomain()
    }

    suspend fun deleteJob(
        jobId: Long,
    ) {
        jobApi.deleteJob(jobId)
    }
}