package com.appoint.application.mapper.persistence

import com.appoint.adapters.model.UserModel
import com.appoint.application.domain.UserDomain
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface UserPersistenceMapper {

    fun toModel(domain: UserDomain): UserModel

    fun toDomain(model: UserModel): UserDomain
}