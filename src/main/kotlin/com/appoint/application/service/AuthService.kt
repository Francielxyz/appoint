package com.appoint.application.service

import com.appoint.adapters.security.HashEncoder
import com.appoint.application.domain.RefreshTokenDomain
import com.appoint.application.domain.TokenDomain
import com.appoint.application.domain.UserDomain
import com.appoint.application.exception.ConflictException
import com.appoint.application.exception.TokenException
import com.appoint.application.exception.ResourceNotFoundException
import com.appoint.application.mapper.persistence.RefreshTokenPersistenceMapper
import com.appoint.application.mapper.persistence.UserPersistenceMapper
import com.appoint.ports.input.AuthServicePort
import com.appoint.ports.input.JwtServicePort
import com.appoint.ports.output.RefreshTokenPersistencePort
import com.appoint.ports.output.UserPersistencePort
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.security.MessageDigest
import java.time.Instant
import java.util.*

@Service
class AuthService(
    private val userPersistencePort: UserPersistencePort,
    private val userPersistenceMapper: UserPersistenceMapper,
    private val hashEncoder: HashEncoder,
    private val jwtServicePort: JwtServicePort,
    private val refreshTokenPersistencePort: RefreshTokenPersistencePort,
    private val refreshTokenPersistenceMapper: RefreshTokenPersistenceMapper
) : AuthServicePort {

    override fun register(userDomain: UserDomain) {
        val existing = userPersistencePort.getByEmail(userDomain.email.trim())
        if (existing != null) throw ConflictException("A user with that email already exists.")

        val hashed = hashEncoder.encode(userDomain.password)
            ?: throw IllegalStateException("Could not hash password")

        userPersistencePort.save(
            userPersistenceMapper.toModel(
                userDomain.copy(
                    email = userDomain.email.trim(),
                    password = hashed
                )
            )
        )
    }

    override fun login(userDomain: UserDomain): TokenDomain {
        val user = userPersistencePort.getByEmail(userDomain.email.trim())
            ?: throw ResourceNotFoundException("Email or Password invalid.")

        if (!hashEncoder.matches(userDomain.password, user.password)) {
            throw TokenException("Invalid credentials.")
        }

        val newAccessToken = jwtServicePort.generateAccessToken(user.id.toString())
        val newRefreshToken = jwtServicePort.generateRefreshToken(user.id.toString())

        storeRefreshToken(user.id, newRefreshToken)

        return TokenDomain(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken
        )
    }

    @Transactional
    override fun refresh(refreshToken: String): TokenDomain {
        // TODO - Remover Tokens salvos no banco ou deixar de salvar e ficar apenas em memória.
        if (!jwtServicePort.validateRefreshToken(refreshToken)) {
            throw TokenException("Invalid refresh token.")
        }

        val userId = jwtServicePort.getUserIdFromToken(refreshToken)
        val user = userPersistencePort.getById(UUID.fromString(userId))
            ?: throw TokenException("Invalid refresh token.")

        val hashedToken = hashToken(refreshToken)
        refreshTokenPersistencePort.findByUserIdAndHashedToken(user.id!!, hashedToken)
            ?: throw TokenException("Refresh token not recognized (maybe used or expired?)")

        refreshTokenPersistencePort.deleteByUserIdAndHashedToken(user.id!!, hashedToken)

        val newAccessToken = jwtServicePort.generateAccessToken(userId)
        val newRefreshToken = jwtServicePort.generateRefreshToken(userId)

        storeRefreshToken(user.id, newRefreshToken)

        return TokenDomain(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken
        )
    }

    private fun storeRefreshToken(userId: UUID?, rawRefreshToken: String) {
        val hashed = hashToken(rawRefreshToken)
        val expiryMs = jwtServicePort.getRefreshTokenValidityMs()
        val expiresAt = Instant.now().plusMillis(expiryMs)

        refreshTokenPersistencePort.save(
            refreshTokenPersistenceMapper.toModel(
                RefreshTokenDomain(
                    userId = userId,
                    expiresAt = expiresAt,
                    hashedToken = hashed
                )
            )
        )
    }

    private fun hashToken(token: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(token.encodeToByteArray())
        return Base64.getEncoder().encodeToString(hashBytes)
    }
}