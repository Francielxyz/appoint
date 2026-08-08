package com.appoint.application.domain

data class TokenDomain(
    var accessToken: String,
    var refreshToken: String,
)