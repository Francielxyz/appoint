package com.appoint.adapters.outbound

import com.appoint.adapters.model.TenantModel
import com.appoint.adapters.outbound.repository.TenantRepository
import com.appoint.application.domain.TenantDomain
import com.appoint.application.exception.ResourceNotFoundException
import com.appoint.application.mapper.persistence.TenantPersistenceMapper
import com.appoint.ports.output.TenantPersistencePort
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Component
class TenantPersistenceAdapter(
    private val tenantRepository: TenantRepository,
    private val tenantPersistenceMapper: TenantPersistenceMapper
) : TenantPersistencePort {

    override fun getById(id: UUID): TenantDomain? = tenantRepository.findById(id).orElseThrow {
        ResourceNotFoundException("Tenant not found with id = $id.")
    }.let { tenantPersistenceMapper.toDomain(it) }

    @Transactional(rollbackFor = [Throwable::class], propagation = Propagation.REQUIRES_NEW)
    override fun save(tenantModel: TenantModel) {
        tenantRepository.save(tenantModel)
    }

    override fun findByName(name: String): TenantDomain? =
        tenantRepository.findByName(name)?.let { tenantPersistenceMapper.toDomain(it) }
}