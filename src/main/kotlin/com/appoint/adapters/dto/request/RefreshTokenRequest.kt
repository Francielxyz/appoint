package com.appoint.adapters.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank

data class RefreshTokenRequest(

    @field:NotBlank
    @Schema(description = "Refresh token previously issued", example = "eyJhbGciOiJIUzI1NiJ9...")
    var refreshToken: String? = null,
)
