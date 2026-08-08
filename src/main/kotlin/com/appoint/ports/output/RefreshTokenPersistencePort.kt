package com.appoint.ports.output

import com.appoint.adapters.model.RefreshTokenModel
import java.util.*

interface RefreshTokenPersistencePort {
    fun save(refreshTokenModel: RefreshTokenModel)

    fun findByUserIdAndHashedToken(userId: UUID, hashedToken: String): RefreshTokenModel?

    fun deleteByUserIdAndHashedToken(userId: UUID, hashedToken: String)

    fun findByUserId(userId: UUID): List<RefreshTokenModel>
}