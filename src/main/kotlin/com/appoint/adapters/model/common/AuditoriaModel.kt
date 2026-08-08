package com.appoint.adapters.model.common

import jakarta.persistence.Column
import jakarta.persistence.EntityListeners
import jakarta.persistence.MappedSuperclass
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDateTime

@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
abstract class AuditoriaModel(

    @Column(name = "creation_timestamp", updatable = false)
    @CreatedDate
    open var creationTimestamp: LocalDateTime? = null,

    @Column(name = "last_update_timestamp")
    @LastModifiedDate
    open var lastUpdateTimestamp: LocalDateTime? = null
)
