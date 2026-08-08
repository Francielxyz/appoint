package com.appoint.adapters.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UserRequest(

    @field:NotBlank
    @field:Email
    @Schema(description = "Email of the user", example = "user@appoint.com")
    var email: String? = null,

    @field:NotBlank
    @Schema(description = "Password of the user", example = "P@ssw0rd")
    var password: String? = null,
)
