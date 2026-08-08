package com.appoint.adapters.dto.response

import java.util.UUID

data class TenantResponse(
    var id: UUID? = null,
    var name: String? = null,
    var hoursNotice: Int? = null,
)