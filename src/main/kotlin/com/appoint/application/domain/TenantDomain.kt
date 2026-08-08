package com.appoint.application.domain

import java.util.*

data class TenantDomain(
    var id: UUID? = null,
    var name: String? = null,
    var hoursNotice: Int? = null,
)