package com.appoint.adapters.outbound.repository

import com.appoint.adapters.model.UserModel
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UserRepository : JpaRepository<UserModel, UUID> {

    fun findByEmail(email: String): Optional<UserModel>
}