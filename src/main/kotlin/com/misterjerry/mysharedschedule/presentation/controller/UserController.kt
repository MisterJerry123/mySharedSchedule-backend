package com.misterjerry.mysharedschedule.presentation.controller

import com.misterjerry.mysharedschedule.domain.service.UserService
import com.misterjerry.mysharedschedule.presentation.dto.LoginRequest
import com.misterjerry.mysharedschedule.presentation.dto.SignUpRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("api/users")
class UserController(
    private val userService: UserService
) {
    @PostMapping("/login")
    fun login(@RequestBody loginRequest: LoginRequest): ResponseEntity<Boolean> {
        return ResponseEntity.status(HttpStatus.OK)
            .body(userService.login(loginRequest.email, loginRequest.password))
    }

    @PostMapping("/create")
    fun signUp(@RequestBody signUpRequest: SignUpRequest): ResponseEntity<Long>{
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(userService.signUp(signUpRequest = signUpRequest))
    }
}