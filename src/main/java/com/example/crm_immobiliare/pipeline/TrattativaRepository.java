package com.example.crm_immobiliare.pipeline;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TrattativaRepository extends JpaRepository<Trattativa, Long> {
    List<Trattativa> findByContattoId(Long contattoId);
    List<Trattativa> findByImmobileId(Long immobileId);
    List<Trattativa> findByStato(StatoTrattativa stato);
}