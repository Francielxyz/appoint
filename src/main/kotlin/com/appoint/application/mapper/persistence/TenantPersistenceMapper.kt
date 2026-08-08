package com.appoint.application.mapper.persistence

import com.appoint.application.domain.TenantDomain
import com.appoint.adapters.model.TenantModel
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface TenantPersistenceMapper {

    fun toModel(domain: TenantDomain): TenantModel

    fun toDomain(model: TenantModel): TenantDomain
}