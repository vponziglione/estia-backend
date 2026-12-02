package com.example.crm_immobiliare.auth;

import com.example.crm_immobiliare.shared.CredenzialiNonValideException;
import com.example.crm_immobiliare.shared.RisorsaNonTrovataException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UtenteRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final RateLimiterService rateLimiterService;

    public AuthService(UtenteRepository repository, PasswordEncoder passwordEncoder,
                       JwtService jwtService, AuthenticationManager authenticationManager,
                       RateLimiterService rateLimiterService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.rateLimiterService = rateLimiterService;
    }

    public AuthResponse registra(RegistrazioneRequest request) {
        if (repository.findByEmail(request.getEmail()).isPresent()) {
            throw new CredenzialiNonValideException("Registrazione non riuscita");
        }

        Utente utente = new Utente();
        utente.setNome(request.getNome());
        utente.setEmail(request.getEmail());
        utente.setPassword(passwordEncoder.encode(request.getPassword()));
        utente.setRuolo(RuoloUtente.AGENTE);

        Utente salvato = repository.save(utente);
        String token = jwtService.generaToken(salvato.getEmail());
        return new AuthResponse(token, salvato.getEmail(), salvato.getNome(), salvato.getRuolo());
    }

    public AuthResponse login(LoginRequest request) {
        if (rateLimiterService.isBloccato(request.getEmail())) {
            throw new CredenzialiNonValideException(
                    "Troppi tentativi falliti. Riprova tra qualche minuto.");
        }

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (Exception e) {
            rateLimiterService.registraTentativoFallito(request.getEmail());
            throw new CredenzialiNonValideException("Email o password non corretti");
        }

        rateLimiterService.registraLoginRiuscito(request.getEmail());

        Utente utente = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new CredenzialiNonValideException("Email o password non corretti"));

        String token = jwtService.generaToken(utente.getEmail());
        return new AuthResponse(token, utente.getEmail(), utente.getNome(), utente.getRuolo());
    }

    public void promuoviAdAdmin(Long id) {
        Utente utente = repository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Utente non trovato con id: " + id));
        utente.setRuolo(RuoloUtente.ADMIN_AGENZIA);
        repository.save(utente);
    }
}