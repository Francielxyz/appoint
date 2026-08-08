package com.appoint.application.mapper.persistence

import com.appoint.application.domain.ScheduleDomain
import com.appoint.adapters.model.ScheduleModel
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface SchedulePersistenceMapper {

    @Mapping(target = "creationTimestamp", ignore = true)
    @Mapping(target = "lastUpdateTimestamp", ignore = true)
    fun toModel(domain: ScheduleDomain): ScheduleModel

    fun toDomain(model: ScheduleModel): ScheduleDomain
}