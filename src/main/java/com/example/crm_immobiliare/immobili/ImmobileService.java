package com.example.crm_immobiliare.immobili;

import com.example.crm_immobiliare.shared.RisorsaNonTrovataException;
import com.example.crm_immobiliare.shared.RispostaConAvviso;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImmobileService {

    private final ImmobileRepository repository;

    public ImmobileService(ImmobileRepository repository) {
        this.repository = repository;
    }

    public List<Immobile> trovaTutti() {
        return repository.findByAttivoTrue();
    }

    public Immobile trovaPerId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Immobile non trovato con id: " + id));
    }

    public RispostaConAvviso<Immobile> crea(Immobile immobile) {
        immobile.setAttivo(true);
        Immobile salvato = repository.save(immobile);
        String avviso = costruisciAvvisoDuplicato(immobile, salvato.getId());
        return new RispostaConAvviso<>(salvato, avviso);
    }

    private String costruisciAvvisoDuplicato(Immobile immobile, Long idEscluso) {
        if (immobile.getIdentificativoCatastale() != null) {
            var esistente = repository.findByIdentificativoCatastaleAndIdNot(immobile.getIdentificativoCatastale(), idEscluso);
            if (esistente.isPresent()) {
                return "Esiste già un immobile con questo identificativo catastale: " + esistente.get().getIndirizzo()
                        + " (id: " + esistente.get().getId() + ")";
            }
        }
        var esistenteIndirizzo = repository.findByIndirizzoAndIdNot(immobile.getIndirizzo(), idEscluso);
        if (esistenteIndirizzo.isPresent()) {
            return "Attenzione: esiste già un immobile con lo stesso indirizzo: " + esistenteIndirizzo.get().getIndirizzo()
                    + " (id: " + esistenteIndirizzo.get().getId() + "). Potrebbe essere un'unità diversa nello stesso stabile.";
        }
        return null;
    }

    public Immobile aggiorna(Long id, Immobile immobileAggiornato) {
        Immobile esistente = trovaPerId(id);
        esistente.setIndirizzo(immobileAggiornato.getIndirizzo());
        esistente.setZona(immobileAggiornato.getZona());
        esistente.setPrezzo(immobileAggiornato.getPrezzo());
        esistente.setTipo(immobileAggiornato.getTipo());
        esistente.setStato(immobileAggiornato.getStato());
        esistente.setNumeroVani(immobileAggiornato.getNumeroVani());
        esistente.setMetriQuadri(immobileAggiornato.getMetriQuadri());
        return repository.save(esistente);
    }

    public void elimina(Long id) {
        Immobile immobile = trovaPerId(id);
        immobile.setAttivo(false);
        repository.save(immobile);
    }

    public Immobile riattiva(Long id) {
        Immobile immobile = trovaPerId(id);
        immobile.setAttivo(true);
        return repository.save(immobile);
    }

    public List<Immobile> creaMultipli(List<Immobile> immobili) {
        immobili.forEach(i -> i.setAttivo(true));
        return repository.saveAll(immobili);
    }
}