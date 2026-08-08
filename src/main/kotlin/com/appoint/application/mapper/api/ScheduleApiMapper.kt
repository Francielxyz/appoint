package com.appoint.application.mapper.api

import com.appoint.application.domain.ScheduleDomain
import com.appoint.adapters.dto.request.ScheduleRequest
import com.appoint.adapters.dto.response.ScheduleResponse
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface ScheduleApiMapper {

    fun toDomain(request: ScheduleRequest): ScheduleDomain

    fun toResponse(domain: ScheduleDomain): ScheduleResponse

}