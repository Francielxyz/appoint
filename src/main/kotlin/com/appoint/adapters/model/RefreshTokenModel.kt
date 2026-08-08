package com.appoint.adapters.model

import com.appoint.adapters.model.common.AuditoriaModel
import jakarta.persistence.*
import org.hibernate.annotations.UuidGenerator
import java.time.Instant
import java.util.*

@Entity
@Table(name = "refresh_token")
class RefreshTokenModel(

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    var id: UUID? = null,

    @Column(name = "user_id", nullable = false)
    var userId: UUID? = null,

    @Column(name = "expires_at", nullable = false)
    var expiresAt: Instant,

    @Column(name = "hashed_token", nullable = false)
    var hashedToken: String,

    ) : AuditoriaModel()