package com.techcycle.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techcycle.dtos.AuthReq;
import com.techcycle.dtos.RegisterReq;
import com.techcycle.dtos.UserResp;
import com.techcycle.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    /*
     * Desc - Register a BUYER or SELLER
     * URI - /users/register, Method - POST
     * Success - 201 + UserResp, Errors - 400 (validation / role), 409 (email exists)
     */
    @PostMapping("/register")
    public ResponseEntity<UserResp> register(@RequestBody @Valid RegisterReq request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(request));
    }

    /*
     * Desc - User sign in
     * URI - /users/signin, Method - POST
     * Success - 200 + AuthResp (JWT), Error - 401
     */
    @PostMapping("/signin")
    public ResponseEntity<?> signIn(@RequestBody @Valid AuthReq request) {
        log.info("in user controller sign in {}", request.email());
        return ResponseEntity.ok(userService.signIn(request));
    }
}
