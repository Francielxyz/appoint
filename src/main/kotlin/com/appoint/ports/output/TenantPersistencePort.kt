package com.appoint.ports.output

import com.appoint.adapters.model.TenantModel
import com.appoint.application.domain.TenantDomain
import java.util.*

interface TenantPersistencePort {
    fun getById(id: UUID): TenantDomain?

    fun save(tenantModel: TenantModel)

    fun findByName(name: String): TenantDomain?
}