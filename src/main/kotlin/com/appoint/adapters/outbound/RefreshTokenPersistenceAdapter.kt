package com.appoint.adapters.outbound

import com.appoint.adapters.model.RefreshTokenModel
import com.appoint.adapters.outbound.repository.RefreshTokenRepository
import com.appoint.ports.output.RefreshTokenPersistencePort
import org.springframework.stereotype.Component
import java.util.*

@Component
class RefreshTokenPersistenceAdapter(
    private val refreshTokenRepository: RefreshTokenRepository
) : RefreshTokenPersistencePort {
    override fun save(refreshTokenModel: RefreshTokenModel) {
        refreshTokenRepository.save(refreshTokenModel)
    }

    override fun findByUserIdAndHashedToken(userId: UUID, hashedToken: String) =
        refreshTokenRepository.findByUserIdAndHashedToken(userId, hashedToken)

    override fun deleteByUserIdAndHashedToken(userId: UUID, hashedToken: String) =
        refreshTokenRepository.deleteByUserIdAndHashedToken(userId, hashedToken)

    override fun findByUserId(userId: UUID): List<RefreshTokenModel> =
        refreshTokenRepository.findByUserId(userId)
}