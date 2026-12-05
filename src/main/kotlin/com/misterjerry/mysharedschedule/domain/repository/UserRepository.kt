package com.misterjerry.mysharedschedule.domain.repository

import com.misterjerry.mysharedschedule.data.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository: JpaRepository<User, Long> {
    fun findByEmail(email: String): User?
    fun existsByEmail(email: String): Boolean
}