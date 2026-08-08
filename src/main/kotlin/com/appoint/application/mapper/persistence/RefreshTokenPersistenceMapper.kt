package com.appoint.application.mapper.persistence

import com.appoint.adapters.model.RefreshTokenModel
import com.appoint.application.domain.RefreshTokenDomain
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface RefreshTokenPersistenceMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationTimestamp", ignore = true)
    @Mapping(target = "lastUpdateTimestamp", ignore = true)
    fun toModel(domain: RefreshTokenDomain): RefreshTokenModel

    fun toDomain(model: RefreshTokenModel): RefreshTokenDomain
}