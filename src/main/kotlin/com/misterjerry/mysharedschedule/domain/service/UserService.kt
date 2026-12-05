package com.misterjerry.mysharedschedule.domain.service

import com.misterjerry.mysharedschedule.data.entity.User
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.domain.repository.UserRepository
import com.misterjerry.mysharedschedule.presentation.dto.SignUpRequest
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class UserService(
    private val userRepository: UserRepository
) {

    fun login(email: String, password: String): Boolean {
        val user = userRepository.findByEmail(email) ?: throw IllegalArgumentException("유저 없음")
        return user.password == password
    }

    fun signUp(signUpRequest: SignUpRequest): Long {
        if (userRepository.existsByEmail(signUpRequest.email)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "이미 가입된 계정입니다.")
        }
        val user = userRepository.save(
            User(
                email = signUpRequest.email,
                password = signUpRequest.password,
                name = signUpRequest.name,
                status = StatusType.LEAVE
            )
        )
        return user.userId
    }
}