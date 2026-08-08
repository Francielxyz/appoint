package com.appoint.ports.output

import com.appoint.adapters.model.UserModel
import com.appoint.application.domain.UserDomain
import java.util.*

interface UserPersistencePort {
    fun getById(id: UUID): UserDomain?

    fun getByEmail(email: String): UserDomain?

    fun save(userModel: UserModel)
}