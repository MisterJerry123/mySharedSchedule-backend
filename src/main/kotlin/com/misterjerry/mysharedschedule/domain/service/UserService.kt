package com.misterjerry.mysharedschedule.domain.service

import com.misterjerry.mysharedschedule.domain.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository
) {

    fun login(email:String, password: String): Boolean{
        val user = userRepository.findByEmail(email) ?: throw IllegalArgumentException("유저 없음")
        return user.password == password
    }
}