package com.appoint.application.service

import com.appoint.application.domain.TenantDomain
import com.appoint.application.exception.ConflictException
import com.appoint.application.mapper.persistence.TenantPersistenceMapper
import com.appoint.ports.input.TenantServicePort
import com.appoint.ports.output.TenantPersistencePort
import org.springframework.stereotype.Service
import java.util.*

@Service
class TenantService(
    private val tenantPersistencePort: TenantPersistencePort,
    private val tenantPersistenceMapper: TenantPersistenceMapper
) : TenantServicePort {

    override fun getById(id: UUID): TenantDomain? = tenantPersistencePort.getById(id)

    override fun save(tenantDomain: TenantDomain) {
        tenantPersistencePort.findByName(tenantDomain.name!!)?.let {
            throw ConflictException("A tenant with that name already exists.")
        }
        tenantPersistencePort.save(tenantPersistenceMapper.toModel(tenantDomain))
    }
}