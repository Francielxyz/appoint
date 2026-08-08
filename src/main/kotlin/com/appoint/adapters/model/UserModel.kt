package com.appoint.adapters.model

import jakarta.persistence.*
import org.hibernate.annotations.UuidGenerator
import java.util.*

@Entity
@Table(name = "users")
class UserModel(

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    var id: UUID? = null,

    @Column(name = "email", nullable = false, unique = true, length = 255)
    var email: String? = null,

    @Column(name = "password", nullable = false, length = 255)
    var password: String? = null,
)