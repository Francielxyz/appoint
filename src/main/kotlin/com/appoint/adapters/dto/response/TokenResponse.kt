package com.appoint.adapters.dto.response

import io.swagger.v3.oas.annotations.media.Schema

data class TokenResponse(

    @Schema(description = "Short-lived access token used to authenticate requests")
    var accessToken: String? = null,

    @Schema(description = "Long-lived refresh token used to obtain a new access token")
    var refreshToken: String? = null,
)
