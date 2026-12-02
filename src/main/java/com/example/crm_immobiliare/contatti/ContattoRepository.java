package com.example.crm_immobiliare.contatti;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ContattoRepository extends JpaRepository<Contatto, Long> {
    Optional<Contatto> findByCodiceFiscaleAndIdNot(String codiceFiscale, Long id);
    Optional<Contatto> findByTelefonoAndIdNot(String telefono, Long id);
    List<Contatto> findByAttivoTrue();
}