package com.example.crm_immobiliare.appuntamenti;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppuntamentoRepository extends JpaRepository<Appuntamento, Long> {

    List<Appuntamento> findByUtenteIdOrderByDataOraAsc(Long utenteId);

    List<Appuntamento> findByUtenteIdAndDataOraGreaterThanEqualOrderByDataOraAsc(
            Long utenteId, LocalDateTime daAdesso);

    Optional<Appuntamento> findByIdAndUtenteId(Long id, Long utenteId);
}