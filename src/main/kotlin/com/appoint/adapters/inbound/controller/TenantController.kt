package com.appoint.adapters.inbound.controller

import com.appoint.adapters.dto.request.TenantRequest
import com.appoint.adapters.dto.response.TenantResponse
import com.appoint.application.mapper.api.TenantApiMapper
import com.appoint.ports.input.TenantServicePort
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/v1/tenants")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Proprietário")
class TenantController(
    private val service: TenantServicePort,
    private val tenantApiMapper: TenantApiMapper
) {

    @GetMapping("/{id}")
    @Operation(summary = "Find tenant by ID", description = "Returns a single tenant")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Tenant found"),
            ApiResponse(responseCode = "404", description = "Tenant not found")
        ]
    )
    fun getById(@PathVariable id: UUID): ResponseEntity<TenantResponse> =
        ResponseEntity.status(HttpStatus.OK).body(
            service.getById(id)?.let { tenantApiMapper.toResponse(it) }
        )

    @PostMapping
    @Operation(summary = "Save a tenant", description = "Returns a single tenant create")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "201", description = "Tenant save"),
            ApiResponse(responseCode = "400", description = "Error saving the tenant")
        ]
    )
    fun save(@Valid @RequestBody tenantRequest: TenantRequest): ResponseEntity<Unit> =
        ResponseEntity.status(HttpStatus.CREATED).body(
            service.save(tenantApiMapper.toDomain(tenantRequest))
        )
}