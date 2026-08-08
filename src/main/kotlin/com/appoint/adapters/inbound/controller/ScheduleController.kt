package com.appoint.adapters.inbound.controller

import com.appoint.adapters.dto.request.ScheduleFilterRequest
import com.appoint.adapters.dto.request.ScheduleRequest
import com.appoint.adapters.dto.response.ScheduleResponse
import com.appoint.adapters.enums.ScheduleStatus
import com.appoint.application.mapper.api.ScheduleApiMapper
import com.appoint.ports.input.ScheduleServicePort
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/v1/schedules")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Agendamento")
class ScheduleController(
    private val service: ScheduleServicePort,
    private val scheduleApiMapper: ScheduleApiMapper
) {

    @GetMapping("/{id}")
    @Operation(summary = "Find schedule by ID", description = "Returns a single schedule")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Schedule found"),
            ApiResponse(responseCode = "404", description = "Schedule not found")
        ]
    )
    fun getById(@PathVariable id: UUID): ResponseEntity<ScheduleResponse> =
        ResponseEntity.status(HttpStatus.OK).body(
            service.getById(id)?.let { scheduleApiMapper.toResponse(it) }
        )

    @GetMapping()
    @Operation(summary = "Search for a list of schedules", description = "Returns a list of schedules")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Schedule found"),
            ApiResponse(responseCode = "404", description = "Schedule not found")
        ]
    )
    fun getSchedules(
        scheduleFilter: ScheduleFilterRequest, @ParameterObject pageable: Pageable
    ): Page<ScheduleResponse> =
        service.getSchedules(scheduleFilter, pageable).map { scheduleApiMapper.toResponse(it) }

    @PostMapping
    @Operation(summary = "Save a schedule", description = "Save a new schedule")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "201", description = "Schedule save"),
            ApiResponse(responseCode = "400", description = "Error saving the schedule")
        ]
    )
    fun save(@Valid @RequestBody scheduleRequest: ScheduleRequest): ResponseEntity<Unit> =
        ResponseEntity.status(HttpStatus.CREATED).body(
            service.save(scheduleApiMapper.toDomain(scheduleRequest))
        )

    @PutMapping("/{id}")
    @Operation(summary = "Update a schedule", description = "Updates an existing schedule")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Schedule updated"),
            ApiResponse(responseCode = "400", description = "Error saving the schedule")
        ]
    )
    fun update(@PathVariable id: UUID, @Valid @RequestBody scheduleRequest: ScheduleRequest): ResponseEntity<Unit> =
        ResponseEntity.status(HttpStatus.OK).body(
            service.update(id, scheduleApiMapper.toDomain(scheduleRequest))
        )

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update schedule status", description = "Updates the status of a schedule.")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Status updated successfully"),
            ApiResponse(responseCode = "404", description = "Schedule not found")
        ]
    )
    fun updateStatus(@PathVariable id: UUID, @RequestParam status: ScheduleStatus): ResponseEntity<Unit> =
        ResponseEntity.status(HttpStatus.OK).body(
            service.updateStatus(id, status)
        )
}