package com.appoint.ports.input

import com.appoint.application.domain.TenantDomain
import java.util.*

interface TenantServicePort {
    fun getById(id: UUID): TenantDomain?

    fun save(tenantDomain: TenantDomain)
}