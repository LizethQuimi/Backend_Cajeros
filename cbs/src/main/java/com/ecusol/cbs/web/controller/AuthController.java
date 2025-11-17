package com.ecusol.cbs.web.controller;

import com.ecusol.cbs.web.dto.LoginRequest;
import com.ecusol.cbs.web.dto.LoginResponse;
import com.ecusol.cbs.web.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/web/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
