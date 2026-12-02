package com.example.crm_immobiliare.auth;

import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/registrazione")
    public AuthResponse registra(@Valid @RequestBody RegistrazioneRequest request) {
        return authService.registra(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PreAuthorize("hasRole('ADMIN_AGENZIA')")
    @PatchMapping("/{id}/promuovi")
    public void promuovi(@PathVariable Long id) {
        authService.promuoviAdAdmin(id);
    }
}