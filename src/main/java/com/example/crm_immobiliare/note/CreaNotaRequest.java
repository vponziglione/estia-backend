package com.example.crm_immobiliare.note;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreaNotaRequest {

    @NotBlank(message = "Il testo della nota è obbligatorio")
    @Size(max = 500, message = "La nota non può superare 500 caratteri")
    private String testo;

    public String getTesto() { return testo; }
    public void setTesto(String testo) { this.testo = testo; }
}