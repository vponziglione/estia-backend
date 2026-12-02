package com.example.crm_immobiliare.shared;

public class CredenzialiNonValideException extends RuntimeException {
    public CredenzialiNonValideException(String messaggio) {
        super(messaggio);
    }
}