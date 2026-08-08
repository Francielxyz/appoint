package com.appoint.adapters.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import java.util.UUID

data class TenantRequest(

    @Schema(description = "Unique identifier of the tenant", example = "12345678-abcd-1234-okok-123456789100")
    var id: UUID? = null,

    @field:NotBlank
    @Schema(description = "Name of the tenant", example = "Barbearia LTDA")
    var name: String? = null,

    @field:NotBlank
    @Schema(description = "Hours for notification", example = "24")
    var hoursNotice: Int? = null,
)