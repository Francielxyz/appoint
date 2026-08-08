package com.appoint.adapters.outbound

import com.appoint.adapters.model.UserModel
import com.appoint.adapters.outbound.repository.UserRepository
import com.appoint.application.domain.UserDomain
import com.appoint.application.mapper.persistence.UserPersistenceMapper
import com.appoint.ports.output.UserPersistencePort
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Component
class UserPersistenceAdapter(
    private val userRepository: UserRepository,
    private val userPersistenceMapper: UserPersistenceMapper,
) : UserPersistencePort {

    override fun getById(id: UUID): UserDomain? = userRepository.findById(id).orElse(null).let {
        if (it != null) userPersistenceMapper.toDomain(it) else null
    }

    override fun getByEmail(email: String): UserDomain? = userRepository.findByEmail(email).orElse(null).let {
        if (it != null) userPersistenceMapper.toDomain(it) else null
    }

    @Transactional(rollbackFor = [Throwable::class], propagation = Propagation.REQUIRES_NEW)
    override fun save(userModel: UserModel) {
        userRepository.save(userModel)
    }
}