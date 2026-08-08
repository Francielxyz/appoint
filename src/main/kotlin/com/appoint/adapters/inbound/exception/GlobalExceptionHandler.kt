package com.appoint.adapters.inbound.exception

import com.appoint.application.exception.*
import jakarta.servlet.http.HttpServletRequest
import org.slf4j.LoggerFactory
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.context.request.WebRequest
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler
import java.time.LocalDateTime

@RestControllerAdvice
class GlobalExceptionHandler : ResponseEntityExceptionHandler() {

    private val log = LoggerFactory.getLogger(javaClass)

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleResourceNotFoundException(
        ex: ResourceNotFoundException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {
        val notFound = HttpStatus.NOT_FOUND
        return ResponseEntity
            .status(notFound)
            .body(
                ApiError(
                    timestamp = LocalDateTime.now(),
                    status = notFound.value(),
                    error = notFound.reasonPhrase,
                    message = ex.message ?: "",
                    path = request.requestURI
                )
            )
    }

    @ExceptionHandler(BusinessException::class)
    fun handleBusinessException(
        ex: BusinessException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {
        val badRequest = HttpStatus.BAD_REQUEST

        return ResponseEntity
            .status(badRequest)
            .body(
                ApiError(
                    timestamp = LocalDateTime.now(),
                    status = badRequest.value(),
                    error = badRequest.reasonPhrase,
                    message = ex.message ?: "",
                    path = request.requestURI
                )
            )
    }

    @ExceptionHandler(ConflictException::class)
    fun handleConflictException(
        ex: ConflictException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {
        val conflict = HttpStatus.CONFLICT

        return ResponseEntity
            .status(conflict)
            .body(
                ApiError(
                    timestamp = LocalDateTime.now(),
                    status = conflict.value(),
                    error = conflict.reasonPhrase,
                    message = ex.message ?: "",
                    path = request.requestURI
                )
            )
    }

    @ExceptionHandler(Exception::class)
    fun handleException(
        ex: Exception,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {
        log.error(ex.message, ex)

        val internalServerError = HttpStatus.INTERNAL_SERVER_ERROR
        return ResponseEntity
            .status(internalServerError)
            .body(
                ApiError(
                    timestamp = LocalDateTime.now(),
                    status = internalServerError.value(),
                    error = internalServerError.reasonPhrase,
                    message = "Unexpected error occurred",
                    path = request.requestURI
                )
            )
    }

    @ExceptionHandler(TokenException::class)
    fun tokenExceptionConflict(
        ex: TokenException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {
        val conflict = HttpStatus.UNAUTHORIZED

        return ResponseEntity
            .status(conflict)
            .body(
                ApiError(
                    timestamp = LocalDateTime.now(),
                    status = conflict.value(),
                    error = conflict.reasonPhrase,
                    message = ex.message ?: "",
                    path = request.requestURI
                )
            )
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun illegalArgumentConflict(
        ex: IllegalArgumentException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {
        val conflict = HttpStatus.BAD_REQUEST

        return ResponseEntity
            .status(conflict)
            .body(
                ApiError(
                    timestamp = LocalDateTime.now(),
                    status = conflict.value(),
                    error = conflict.reasonPhrase,
                    message = ex.message ?: "",
                    path = request.requestURI
                )
            )
    }

    override fun handleMethodArgumentNotValid(
        ex: MethodArgumentNotValidException,
        headers: HttpHeaders,
        status: HttpStatusCode,
        request: WebRequest
    ): ResponseEntity<Any>? {
        return ResponseEntity
            .status(status)
            .headers(headers)
            .body(
                ApiError(
                    timestamp = LocalDateTime.now(),
                    status = status.value(),
                    error = (status as? HttpStatus)?.reasonPhrase ?: "Bad Request",
                    message = "Validation failed",
                    path = request.getDescription(false).removePrefix("uri=")
                )
            )
    }

}
