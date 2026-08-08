package com.appoint.adapters.model

import jakarta.persistence.*
import org.hibernate.annotations.UuidGenerator
import java.util.*

@Entity
@Table(name = "tenants")
class TenantModel(

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    var id: UUID? = null,

    @Column(name = "name", nullable = false, length = 255)
    var name: String? = null,

    @Column(name = "hours_notice", nullable = false)
    var hoursNotice: Int? = null,
)