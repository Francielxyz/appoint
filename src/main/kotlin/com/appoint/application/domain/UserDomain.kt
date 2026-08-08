package com.appoint.application.domain

import java.util.UUID

data class UserDomain(
    var id: UUID? = null,
    var email: String,
    var password: String,
)