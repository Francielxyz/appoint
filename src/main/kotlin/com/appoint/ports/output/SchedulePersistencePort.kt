package com.appoint.ports.output

import com.appoint.adapters.dto.request.ScheduleFilterRequest
import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.adapters.model.ScheduleModel
import com.appoint.application.domain.ScheduleDomain
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.*

interface SchedulePersistencePort {
    fun getById(id: UUID): ScheduleDomain?

    fun getSchedules(scheduleFilter: ScheduleFilterRequest, pageable: Pageable): Page<ScheduleDomain>

    fun save(scheduleModel: ScheduleModel)

    fun update(id: UUID, scheduleModel: ScheduleModel)

    fun updateStatus(id: UUID, scheduleStatus: ScheduleStatus)
}