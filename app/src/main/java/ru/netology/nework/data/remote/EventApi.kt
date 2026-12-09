package ru.netology.nework.data.remote

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import ru.netology.nework.data.dto.EventDto
import ru.netology.nework.data.dto.EventSaveRequest

interface EventApi {

    @GET("api/events")
    suspend fun getEvents(): List<EventDto>

    @GET("api/events/{eventId}")
    suspend fun getEventById(
        @Path("eventId") eventId: Long,
    ): EventDto

    @POST("api/events")
    suspend fun saveEvent(
        @Body request: EventSaveRequest,
    ): EventDto

    @POST("api/events/{eventId}/likes")
    suspend fun likeEvent(
        @Path("eventId") eventId: Long,
    ): EventDto

    @DELETE("api/events/{eventId}/likes")
    suspend fun unlikeEvent(
        @Path("eventId") eventId: Long,
    ): EventDto

    @POST("api/events/{eventId}/participants")
    suspend fun participate(
        @Path("eventId") eventId: Long,
    ): EventDto

    @DELETE("api/events/{eventId}/participants")
    suspend fun unparticipate(
        @Path("eventId") eventId: Long,
    ): EventDto

    @DELETE("api/events/{eventId}")
    suspend fun deleteEvent(
        @Path("eventId") eventId: Long,
    )
}