package com.example.crm_immobiliare.matching;

import com.example.crm_immobiliare.contatti.Contatto;
import com.example.crm_immobiliare.contatti.ContattoRepository;
import com.example.crm_immobiliare.immobili.Immobile;
import com.example.crm_immobiliare.immobili.ImmobileRepository;
import org.springframework.stereotype.Service;
import com.example.crm_immobiliare.shared.RisorsaNonTrovataException;
import java.util.List;

@Service
public class MatchingService {

    private final ContattoRepository contattoRepository;
    private final ImmobileRepository immobileRepository;

    public MatchingService(ContattoRepository contattoRepository, ImmobileRepository immobileRepository) {
        this.contattoRepository = contattoRepository;
        this.immobileRepository = immobileRepository;
    }

    public List<Immobile> trovaImmobiliPerContatto(Long contattoId) {
        Contatto contatto = contattoRepository.findById(contattoId)
                .orElseThrow(() -> new RisorsaNonTrovataException("Contatto non trovato con id: " + contattoId));

        return immobileRepository.trovaCompatibili(
                contatto.getBudgetMin(),
                contatto.getBudgetMax(),
                contatto.getZonaPreferita(),
                contatto.getTipoImmobileCercato()
        );
    }
}