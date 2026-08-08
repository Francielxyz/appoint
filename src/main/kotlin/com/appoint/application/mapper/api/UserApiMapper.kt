package com.appoint.application.mapper.api

import com.appoint.adapters.dto.request.UserRequest
import com.appoint.application.domain.UserDomain
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface UserApiMapper {
    @Mapping(target = "id", ignore = true)
    fun toDomain(request: UserRequest): UserDomain
}