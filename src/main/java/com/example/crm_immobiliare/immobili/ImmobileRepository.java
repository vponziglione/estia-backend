package com.example.crm_immobiliare.immobili;

import com.example.crm_immobiliare.shared.TipoImmobile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ImmobileRepository extends JpaRepository<Immobile, Long> {

    List<Immobile> findByAttivoTrue();

    Optional<Immobile> findByIdentificativoCatastaleAndIdNot(String identificativoCatastale, Long id);

    Optional<Immobile> findByIndirizzoAndIdNot(String indirizzo, Long id);

    @Query("""
        SELECT i FROM Immobile i
        WHERE i.stato = com.example.crm_immobiliare.immobili.StatoImmobile.DISPONIBILE
        AND i.attivo = true
        AND (:budgetMin IS NULL OR i.prezzo >= :budgetMin)
        AND (:budgetMax IS NULL OR i.prezzo <= :budgetMax)
        AND (:zona IS NULL OR LOWER(i.zona) = LOWER(:zona))
        AND (:tipo IS NULL OR i.tipo = :tipo)
        """)
    List<Immobile> trovaCompatibili(
            @Param("budgetMin") Double budgetMin,
            @Param("budgetMax") Double budgetMax,
            @Param("zona") String zona,
            @Param("tipo") TipoImmobile tipo
    );
}