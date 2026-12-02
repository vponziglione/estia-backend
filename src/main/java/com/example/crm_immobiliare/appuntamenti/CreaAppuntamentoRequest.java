package com.example.crm_immobiliare.appuntamenti;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreaAppuntamentoRequest {

    @NotBlank(message = "Il titolo è obbligatorio")
    private String titolo;

    @NotNull(message = "Data e ora sono obbligatorie")
    private String dataOra; // arriva come stringa ISO dal frontend, convertita nel service

    private String descrizione;
    private Long contattoId; // opzionale

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }
    public String getDataOra() { return dataOra; }
    public void setDataOra(String dataOra) { this.dataOra = dataOra; }
    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }
    public Long getContattoId() { return contattoId; }
    public void setContattoId(Long contattoId) { this.contattoId = contattoId; }
}