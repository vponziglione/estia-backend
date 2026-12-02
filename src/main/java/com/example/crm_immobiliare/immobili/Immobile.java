package com.example.crm_immobiliare.immobili;

import com.example.crm_immobiliare.shared.TipoImmobile;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "immobili")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Immobile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "L'indirizzo è obbligatorio")
    @Column(nullable = false)
    private String indirizzo;

    @NotBlank(message = "La zona è obbligatoria")
    @Column(nullable = false)
    private String zona;

    @NotNull(message = "Il prezzo è obbligatorio")
    @Positive(message = "Il prezzo deve essere maggiore di zero")
    @Column(nullable = false)
    private Double prezzo;

    @NotNull(message = "Il tipo di immobile è obbligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoImmobile tipo;

    @NotNull(message = "Lo stato dell'immobile è obbligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoImmobile stato;

    @PositiveOrZero
    private Integer numeroVani;

    @Positive(message = "I metri quadri devono essere maggiori di zero")
    private Double metriQuadri;

    @Column(unique = true)
    private String identificativoCatastale;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean attivo = true;
}