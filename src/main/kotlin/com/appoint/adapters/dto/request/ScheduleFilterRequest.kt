package com.appoint.adapters.dto.request

import com.appoint.adapters.enums.ScheduleStatus
import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

data class ScheduleFilterRequest(
    var name: String? = null,

    var telephone: String? = null,

    var status: List<ScheduleStatus>? = null,

    @Schema(example = "2026-01-01T00:00:00")
    var startDate: LocalDateTime?,

    @Schema(example = "2026-01-01T00:00:00")
    var endDate: LocalDateTime?,

    val search: String? = null,
)