package com.example.crm_immobiliare.shared;

public class RispostaConAvviso<T> {
    private T dato;
    private String avviso;

    public RispostaConAvviso(T dato, String avviso) {
        this.dato = dato;
        this.avviso = avviso;
    }

    public T getDato() { return dato; }
    public String getAvviso() { return avviso; }
}