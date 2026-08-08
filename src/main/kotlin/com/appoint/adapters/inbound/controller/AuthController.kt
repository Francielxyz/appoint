package com.appoint.adapters.inbound.controller

import com.appoint.adapters.dto.request.RefreshTokenRequest
import com.appoint.adapters.dto.request.UserRequest
import com.appoint.adapters.dto.response.TokenResponse
import com.appoint.application.mapper.api.TokenApiMapper
import com.appoint.application.mapper.api.UserApiMapper
import com.appoint.ports.input.AuthServicePort
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticação")
class AuthController(
    private val service: AuthServicePort,
    private val userApiMapper: UserApiMapper,
    private val tokenApiMapper: TokenApiMapper
) {

    @PostMapping("/register")
    @Operation(summary = "Register a user", description = "Creates a new user account")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "201", description = "User registered"),
            ApiResponse(responseCode = "409", description = "A user with that email already exists")
        ]
    )
    fun register(@Valid @RequestBody userRequest: UserRequest): ResponseEntity<Unit> =
        ResponseEntity.status(HttpStatus.CREATED).body(
            service.register(userApiMapper.toDomain(userRequest))
        )

    @PostMapping("/login")
    @Operation(
        summary = "Request tokens",
        description = "Authenticates a user and returns an access/refresh token pair"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Tokens issued"),
            ApiResponse(responseCode = "401", description = "Invalid credentials")
        ]
    )
    fun login(@Valid @RequestBody userRequest: UserRequest): ResponseEntity<TokenResponse> =
        ResponseEntity.status(HttpStatus.OK).body(
            service.login(userApiMapper.toDomain(userRequest)).let { tokenApiMapper.toResponse(it) }
        )

    @PostMapping("/refresh")
    @Operation(
        summary = "Refresh tokens",
        description = "Exchanges a valid refresh token for a new access/refresh token pair"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Tokens refreshed"),
            ApiResponse(responseCode = "401", description = "Invalid refresh token")
        ]
    )
    fun refresh(@Valid @RequestBody request: RefreshTokenRequest): ResponseEntity<TokenResponse> =
        ResponseEntity.status(HttpStatus.OK).body(
            service.refresh(request.refreshToken!!).let { tokenApiMapper.toResponse(it) }
        )
}
