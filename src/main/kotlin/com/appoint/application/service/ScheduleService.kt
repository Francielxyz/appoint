package com.appoint.application.service

import com.appoint.adapters.dto.request.ScheduleFilterRequest
import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.application.domain.ScheduleDomain
import com.appoint.application.mapper.persistence.SchedulePersistenceMapper
import com.appoint.ports.input.ScheduleServicePort
import com.appoint.ports.output.SchedulePersistencePort
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.util.*

@Service
class ScheduleService(
    private val schedulePersistencePort: SchedulePersistencePort,
    private val schedulePersistenceMapper: SchedulePersistenceMapper
) : ScheduleServicePort {

    override fun getById(id: UUID): ScheduleDomain? = schedulePersistencePort.getById(id)

    override fun getSchedules(
        scheduleFilter: ScheduleFilterRequest,
        pageable: Pageable
    ): Page<ScheduleDomain> = schedulePersistencePort.getSchedules(scheduleFilter, pageable)

    override fun save(scheduleDomain: ScheduleDomain) {
        schedulePersistencePort.save(schedulePersistenceMapper.toModel(scheduleDomain))
    }

    override fun update(id: UUID, scheduleDomain: ScheduleDomain) =
        schedulePersistencePort.update(id, schedulePersistenceMapper.toModel(scheduleDomain))

    override fun updateStatus(id: UUID, scheduleStatus: ScheduleStatus) {
        schedulePersistencePort.updateStatus(id, scheduleStatus)
    }
}