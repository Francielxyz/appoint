package com.appoint.adapters.outbound.repository

import com.appoint.adapters.model.RefreshTokenModel
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface RefreshTokenRepository : JpaRepository<RefreshTokenModel, UUID> {

    fun findByUserIdAndHashedToken(userId: UUID, hashedToken: String): RefreshTokenModel?

    fun deleteByUserIdAndHashedToken(userId: UUID, hashedToken: String)

    fun findByUserId(userId: UUID): List<RefreshTokenModel>
}