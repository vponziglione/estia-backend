package com.example.crm_immobiliare.shared;

import java.time.LocalDateTime;
import java.util.List;

public class ErroreResponse {
    private LocalDateTime timestamp;
    private int status;
    private String messaggio;
    private List<String> dettagli; // usato solo per errori di validazione con più campi

    public ErroreResponse(int status, String messaggio) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.messaggio = messaggio;
    }

    public ErroreResponse(int status, String messaggio, List<String> dettagli) {
        this(status, messaggio);
        this.dettagli = dettagli;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getMessaggio() { return messaggio; }
    public List<String> getDettagli() { return dettagli; }
}