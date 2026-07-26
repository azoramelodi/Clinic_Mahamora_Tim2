package web.Clinic_Mahamora.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import web.Clinic_Mahamora.dto.LoginRequest;
import web.Clinic_Mahamora.dto.LoginResponse;
import web.Clinic_Mahamora.entity.UserEntity;
import web.Clinic_Mahamora.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // REGISTER
    @PostMapping("/register")
    public UserEntity register(@RequestBody UserEntity user) {
        return authService.register(user);
    }

    // LOGIN
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}