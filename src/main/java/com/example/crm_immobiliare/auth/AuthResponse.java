package com.example.crm_immobiliare.auth;

public class AuthResponse {
    private String token;
    private String email;
    private String nome;
    private RuoloUtente ruolo;

    public AuthResponse(String token, String email, String nome, RuoloUtente ruolo) {
        this.token = token;
        this.email = email;
        this.nome = nome;
        this.ruolo = ruolo;
    }

    public String getToken() { return token; }
    public String getEmail() { return email; }
    public String getNome() { return nome; }
    public RuoloUtente getRuolo() { return ruolo; }
}