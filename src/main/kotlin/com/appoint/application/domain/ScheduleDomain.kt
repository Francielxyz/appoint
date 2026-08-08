package com.appoint.application.domain

import com.appoint.adapters.dto.request.TenantRequest
import com.appoint.adapters.enums.ScheduleStatus
import java.time.LocalDateTime
import java.util.*

data class ScheduleDomain(
    var id: UUID? = null,
    var name: String? = null,
    var telephone: String? = null,
    var schedulingDateTime: LocalDateTime? = null,
    var status: ScheduleStatus? = null,
    var tenant: TenantRequest? = null,
)