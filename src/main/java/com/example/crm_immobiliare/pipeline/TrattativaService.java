package com.example.crm_immobiliare.pipeline;

import com.example.crm_immobiliare.contatti.Contatto;
import com.example.crm_immobiliare.contatti.ContattoRepository;
import com.example.crm_immobiliare.immobili.Immobile;
import com.example.crm_immobiliare.immobili.ImmobileRepository;
import org.springframework.stereotype.Service;
import com.example.crm_immobiliare.shared.RisorsaNonTrovataException;
import java.util.List;

@Service
public class TrattativaService {

    private final TrattativaRepository repository;
    private final ContattoRepository contattoRepository;
    private final ImmobileRepository immobileRepository;

    public TrattativaService(TrattativaRepository repository,
                             ContattoRepository contattoRepository,
                             ImmobileRepository immobileRepository) {
        this.repository = repository;
        this.contattoRepository = contattoRepository;
        this.immobileRepository = immobileRepository;
    }

    public List<Trattativa> trovaTutte() {
        return repository.findAll();
    }

    public Trattativa trovaPerId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Trattativa non trovata con id: " + id));
    }

    public List<Trattativa> trovaPerContatto(Long contattoId) {
        return repository.findByContattoId(contattoId);
    }

    public List<Trattativa> trovaPerStato(StatoTrattativa stato) {
        return repository.findByStato(stato);
    }

    public Trattativa crea(Long contattoId, Long immobileId) {
        Contatto contatto = contattoRepository.findById(contattoId)
                .orElseThrow(() -> new RuntimeException("Contatto non trovato con id: " + contattoId));
        Immobile immobile = immobileRepository.findById(immobileId)
                .orElseThrow(() -> new RuntimeException("Immobile non trovato con id: " + immobileId));

        Trattativa trattativa = new Trattativa();
        trattativa.setContatto(contatto);
        trattativa.setImmobile(immobile);
        trattativa.setStato(StatoTrattativa.LEAD);
        return repository.save(trattativa);
    }

    public Trattativa aggiornaStato(Long id, StatoTrattativa nuovoStato) {
        Trattativa trattativa = trovaPerId(id);
        trattativa.setStato(nuovoStato);
        return repository.save(trattativa);
    }

    public void elimina(Long id) {
        repository.deleteById(id);
    }
}