package com.example.crm_immobiliare.note;

import com.example.crm_immobiliare.auth.Utente;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "note")
@Getter
@Setter
@NoArgsConstructor
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Il testo della nota è obbligatorio")
    @Size(max = 500, message = "La nota non può superare 500 caratteri")
    @Column(nullable = false, length = 500)
    private String testo;

    @Column(nullable = false)
    private LocalDateTime dataCreazione;

    @ManyToOne
    @JoinColumn(name = "utente_id", nullable = false)
    private Utente utente;

    @PrePersist
    protected void onCreate() {
        dataCreazione = LocalDateTime.now();
    }
}