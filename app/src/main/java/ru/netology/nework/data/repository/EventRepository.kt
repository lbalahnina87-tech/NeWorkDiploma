package ru.netology.nework.data.repository

import javax.inject.Inject
import javax.inject.Singleton
import ru.netology.nework.data.mapper.toDomain
import ru.netology.nework.data.remote.EventApi
import ru.netology.nework.domain.model.Event

@Singleton
class EventRepository @Inject constructor(
    private val eventApi: EventApi,
) {

    suspend fun getEvents(): List<Event> {
        return eventApi.getEvents().map { eventDto ->
            eventDto.toDomain()
        }
    }

    suspend fun likeEvent(eventId: Long): Event {
        return eventApi.likeEvent(eventId).toDomain()
    }

    suspend fun unlikeEvent(eventId: Long): Event {
        return eventApi.unlikeEvent(eventId).toDomain()
    }

    suspend fun participate(eventId: Long): Event {
        return eventApi.participate(eventId).toDomain()
    }

    suspend fun unparticipate(eventId: Long): Event {
        return eventApi.unparticipate(eventId).toDomain()
    }
}
