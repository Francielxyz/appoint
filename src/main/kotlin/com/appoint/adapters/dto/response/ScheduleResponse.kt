package com.appoint.adapters.dto.response

import com.appoint.adapters.enums.ScheduleStatus
import java.time.LocalDateTime
import java.util.UUID

data class ScheduleResponse(
    var id: UUID? = null,
    var name: String? = null,
    var telephone: String? = null,
    var schedulingDateTime: LocalDateTime? = null,
    var status: ScheduleStatus? = null,
)