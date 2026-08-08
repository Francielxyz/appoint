package com.appoint.adapters.outbound

import com.appoint.adapters.dto.request.ScheduleFilterRequest
import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.adapters.model.ScheduleModel
import com.appoint.adapters.outbound.repository.ScheduleRepository
import com.appoint.adapters.outbound.repository.TenantRepository
import com.appoint.adapters.outbound.repository.specification.ScheduleSpecification
import com.appoint.application.domain.ScheduleDomain
import com.appoint.application.exception.IllegalArgumentException
import com.appoint.application.exception.ResourceNotFoundException
import com.appoint.application.mapper.persistence.SchedulePersistenceMapper
import com.appoint.ports.output.SchedulePersistencePort
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Component
class SchedulePersistenceAdapter(
    private val scheduleRepository: ScheduleRepository,
    private val schedulePersistenceMapper: SchedulePersistenceMapper,
    private val tenantRepository: TenantRepository,
) : SchedulePersistencePort {

    override fun getById(id: UUID): ScheduleDomain? = scheduleRepository.findById(id).orElseThrow {
        ResourceNotFoundException("Schedule not found with id = $id.")
    }.let { schedulePersistenceMapper.toDomain(it) }

    override fun getSchedules(
        scheduleFilter: ScheduleFilterRequest,
        pageable: Pageable
    ): Page<ScheduleDomain> = scheduleRepository.findAll(
        ScheduleSpecification.withFilters(scheduleFilter), pageable
    ).map(schedulePersistenceMapper::toDomain)

    @Transactional(rollbackFor = [Throwable::class], propagation = Propagation.REQUIRES_NEW)
    override fun save(scheduleModel: ScheduleModel) {
        if (scheduleModel.tenant == null) throw IllegalArgumentException("Tenant is required")

        scheduleModel.tenant = tenantRepository.getReferenceById(scheduleModel.tenant?.id!!)

        scheduleRepository.save(scheduleModel)
    }

    @Transactional
    override fun update(id: UUID, scheduleModel: ScheduleModel) {
        scheduleRepository.findById(id).orElseThrow {
            ResourceNotFoundException("Schedule not found with id = $id.")
        }.update(scheduleModel)
    }

    @Transactional
    override fun updateStatus(id: UUID, scheduleStatus: ScheduleStatus) {
        getById(id).also { scheduleRepository.updateStatus(id, scheduleStatus) }
    }
}