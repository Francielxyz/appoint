package com.appoint.ports.input

import com.appoint.adapters.dto.request.ScheduleFilterRequest
import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.application.domain.ScheduleDomain
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.*

interface ScheduleServicePort {
    fun getById(id: UUID): ScheduleDomain?

    fun getSchedules(scheduleFilter: ScheduleFilterRequest, pageable: Pageable): Page<ScheduleDomain>

    fun save(scheduleDomain: ScheduleDomain)

    fun update(id: UUID, scheduleDomain: ScheduleDomain)

    fun updateStatus(id: UUID, scheduleStatus: ScheduleStatus)
}