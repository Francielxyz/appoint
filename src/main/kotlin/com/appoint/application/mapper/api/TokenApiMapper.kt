package com.appoint.application.mapper.api

import com.appoint.adapters.dto.response.TokenResponse
import com.appoint.application.domain.TokenDomain
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.MappingConstants

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    injectionStrategy = InjectionStrategy.CONSTRUCTOR
)
interface TokenApiMapper {
    fun toResponse(domain: TokenDomain): TokenResponse
}