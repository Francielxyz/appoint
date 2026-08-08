package com.appoint.application.domain

import java.time.Instant
import java.util.UUID

data class RefreshTokenDomain(
    val userId: UUID? = null,
    var expiresAt: Instant? = null,
    var hashedToken: String? = null,
)