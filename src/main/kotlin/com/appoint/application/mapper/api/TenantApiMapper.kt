package com.appoint.application.mapper.api

import com.appoint.application.domain.TenantDomain
import com.appoint.adapters.dto.request.TenantRequest
import com.appoint.adapters.dto.response.TenantResponse
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface TenantApiMapper {

    fun toDomain(request: TenantRequest): TenantDomain

    fun toResponse(domain: TenantDomain): TenantResponse
}