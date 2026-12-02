package com.example.crm_immobiliare.appuntamenti;

import com.example.crm_immobiliare.auth.Utente;
import com.example.crm_immobiliare.contatti.Contatto;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "appuntamenti")
@Getter
@Setter
@NoArgsConstructor
public class Appuntamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Il titolo è obbligatorio")
    @Size(max = 150, message = "Il titolo non può superare 150 caratteri")
    @Column(nullable = false)
    private String titolo;

    @NotNull(message = "Data e ora sono obbligatorie")
    @Column(nullable = false)
    private LocalDateTime dataOra;

    @Size(max = 500, message = "La descrizione non può superare 500 caratteri")
    private String descrizione;

    @ManyToOne
    @JoinColumn(name = "contatto_id")
    private Contatto contatto; // opzionale

    @ManyToOne
    @JoinColumn(name = "utente_id", nullable = false)
    private Utente utente; // proprietario: chi ha creato l'appuntamento
}