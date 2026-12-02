package com.example.crm_immobiliare.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration-ms}")
    private long expirationMs;

    private SecretKey getChiave() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    public String generaToken(String email) {
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(getChiave())
                .compact();
    }

    public String estraiEmail(String token) {
        return estraiClaim(token, Claims::getSubject);
    }

    public boolean isTokenValido(String token, String email) {
        String emailNelToken = estraiEmail(token);
        return emailNelToken.equals(email) && !isTokenScaduto(token);
    }

    private boolean isTokenScaduto(String token) {
        return estraiClaim(token, Claims::getExpiration).before(new Date());
    }

    private <T> T estraiClaim(String token, Function<Claims, T> resolver) {
        Claims claims = Jwts.parser()
                .verifyWith(getChiave())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return resolver.apply(claims);
    }
}