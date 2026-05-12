package com.ecommerce.identity.api.controller;

import com.ecommerce.identity.api.request.LoginRequest;
import com.ecommerce.identity.api.request.RegisterUserRequest;
import com.ecommerce.identity.api.response.LoginResponse;
import com.ecommerce.identity.api.response.RegisterUserResponse;
import com.ecommerce.identity.application.service.IdentityApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final IdentityApplicationService identityService;

    public AuthController(IdentityApplicationService identityService) {
        this.identityService = identityService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterUserResponse register(@Valid @RequestBody RegisterUserRequest request) {
        return identityService.registerCustomer(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return identityService.login(request);
    }
}

