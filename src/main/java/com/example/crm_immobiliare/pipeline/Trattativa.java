package com.example.crm_immobiliare.pipeline;

import com.example.crm_immobiliare.contatti.Contatto;
import com.example.crm_immobiliare.immobili.Immobile;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "trattative")
@Getter
@Setter
@NoArgsConstructor
public class Trattativa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contatto_id", nullable = false)
    private Contatto contatto;

    @ManyToOne
    @JoinColumn(name = "immobile_id", nullable = false)
    private Immobile immobile;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoTrattativa stato;

    @Column(nullable = false)
    private LocalDateTime dataCreazione;

    private LocalDateTime dataUltimoAggiornamento;

    @PrePersist
    protected void onCreate() {
        dataCreazione = LocalDateTime.now();
        dataUltimoAggiornamento = LocalDateTime.now();
        if (stato == null) {
            stato = StatoTrattativa.LEAD;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        dataUltimoAggiornamento = LocalDateTime.now();
    }
}