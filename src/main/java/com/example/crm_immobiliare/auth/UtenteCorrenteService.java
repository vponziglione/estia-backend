package com.example.crm_immobiliare.auth;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UtenteCorrenteService {

    public Utente getUtenteCorrente() {
        UtenteDettagli dettagli = (UtenteDettagli) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
        return dettagli.getUtente();
    }
}