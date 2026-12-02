package com.example.crm_immobiliare.contatti;

import com.example.crm_immobiliare.shared.TipoImmobile;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "contatti")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contatto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Il nome è obbligatorio")
    @Size(max = 100, message = "Il nome non può superare 100 caratteri")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "Il telefono è obbligatorio")
    @Pattern(regexp = "^[0-9+\\s]{6,20}$", message = "Formato telefono non valido")
    @Column(nullable = false)
    private String telefono;

    @NotNull(message = "Il tipo di contatto è obbligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoContatto tipo;

    @PositiveOrZero(message = "Il budget minimo non può essere negativo")
    private Double budgetMin;

    @PositiveOrZero(message = "Il budget massimo non può essere negativo")
    private Double budgetMax;

    private String zonaPreferita;

    @Enumerated(EnumType.STRING)
    private TipoImmobile tipoImmobileCercato;

    @Column(unique = true)
    private String codiceFiscale;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean attivo = true;


}