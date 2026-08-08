package com.appoint.adapters.dto.request

import com.appoint.adapters.enums.ScheduleStatus
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Future
import jakarta.validation.constraints.NotBlank
import org.jetbrains.annotations.NotNull
import java.time.LocalDateTime
import java.util.UUID

data class ScheduleRequest(

    @Schema(description = "Unique identifier of the schedule", example = "12345678-abcd-1234-okok-123456789100")
    var id: UUID? = null,

    @field:NotBlank
    @field:NotNull
    @Schema(description = "Name of the client", example = "John Doe")
    var name: String? = null,

    @field:NotBlank
    @field:NotNull
    @Schema(description = "Telephone of the client", example = "44988774455")
    var telephone: String? = null,

    @field:Future
    @field:NotNull
    @Schema(description = "Date of the schedule", example = "2026-01-01T00:00:00")
    var schedulingDateTime: LocalDateTime? = null,

    @field:NotNull
    @Schema(description = "Status of the schedule", example = "PENDING")
    var status: ScheduleStatus? = null,

    @field:NotNull
    @Schema(description = "Tenant of the schedule", example = "Barbearia LTDA")
    var tenant: TenantRequest? = null,
)