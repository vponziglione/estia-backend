package com.example.crm_immobiliare.note;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    List<Nota> findByUtenteIdOrderByDataCreazioneDesc(Long utenteId);
    Optional<Nota> findByIdAndUtenteId(Long id, Long utenteId);
}