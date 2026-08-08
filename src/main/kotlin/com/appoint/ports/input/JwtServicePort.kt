package com.appoint.ports.input

interface JwtServicePort {
    fun generateAccessToken(userId: String): String

    fun generateRefreshToken(userId: String): String

    fun validateAccessToken(token: String): Boolean

    fun validateRefreshToken(token: String): Boolean

    fun getUserIdFromToken(token: String): String

    fun getRefreshTokenValidityMs(): Long
}