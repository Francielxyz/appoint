package com.appoint.adapters.outbound.repository

import com.appoint.adapters.model.TenantModel
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface TenantRepository : JpaRepository<TenantModel, UUID> {
    fun findByName(name: String): TenantModel?
}