package com.example.crm_immobiliare.auth;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UtenteDettagli implements UserDetails {

    private final Utente utente;

    public UtenteDettagli(Utente utente) {
        this.utente = utente;
    }

    public Utente getUtente() {
        return utente;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + utente.getRuolo().name()));
    }

    @Override
    public String getPassword() {
        return utente.getPassword(); // già hashata con BCrypt nel database
    }

    @Override
    public String getUsername() {
        return utente.getEmail(); // usiamo l'email come "username" per il login
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }
}