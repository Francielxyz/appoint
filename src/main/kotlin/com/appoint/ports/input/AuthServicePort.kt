package com.appoint.ports.input

import com.appoint.application.domain.TokenDomain
import com.appoint.application.domain.UserDomain

interface AuthServicePort {
    fun register(userDomain: UserDomain)

    fun login(userDomain: UserDomain): TokenDomain

    fun refresh(refreshToken: String): TokenDomain
}