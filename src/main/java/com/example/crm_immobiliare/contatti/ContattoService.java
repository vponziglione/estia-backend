package com.example.crm_immobiliare.contatti;

import com.example.crm_immobiliare.shared.RisorsaNonTrovataException;
import com.example.crm_immobiliare.shared.RispostaConAvviso;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ContattoService {

    private final ContattoRepository repository;

    public ContattoService(ContattoRepository repository) {
        this.repository = repository;
    }

    public List<Contatto> trovaTutti() {
        return repository.findByAttivoTrue();
    }

    public Contatto trovaPerId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Contatto non trovato con id: " + id));
    }

    public RispostaConAvviso<Contatto> crea(Contatto contatto) {
        contatto.setAttivo(true); // sempre attivo alla creazione, indipendentemente da cosa arriva dal client
        Contatto salvato = repository.save(contatto);
        String avviso = costruisciAvvisoDuplicato(contatto, salvato.getId());
        return new RispostaConAvviso<>(salvato, avviso);
    }

    private String costruisciAvvisoDuplicato(Contatto contatto, Long idEscluso) {
        if (contatto.getCodiceFiscale() != null) {
            var esistente = repository.findByCodiceFiscaleAndIdNot(contatto.getCodiceFiscale(), idEscluso);
            if (esistente.isPresent()) {
                return "Esiste già un contatto con questo codice fiscale: " + esistente.get().getNome()
                        + " (id: " + esistente.get().getId() + ")";
            }
        }
        var esistenteTelefono = repository.findByTelefonoAndIdNot(contatto.getTelefono(), idEscluso);
        if (esistenteTelefono.isPresent()) {
            return "Attenzione: esiste già un contatto con lo stesso telefono: " + esistenteTelefono.get().getNome()
                    + " (id: " + esistenteTelefono.get().getId() + "). Potrebbe essere una persona diversa.";
        }
        return null;
    }

    public Contatto aggiorna(Long id, Contatto contattoAggiornato) {
        Contatto esistente = trovaPerId(id);
        esistente.setNome(contattoAggiornato.getNome());
        esistente.setTelefono(contattoAggiornato.getTelefono());
        esistente.setCodiceFiscale(contattoAggiornato.getCodiceFiscale());
        esistente.setTipo(contattoAggiornato.getTipo());
        esistente.setBudgetMin(contattoAggiornato.getBudgetMin());
        esistente.setBudgetMax(contattoAggiornato.getBudgetMax());
        esistente.setZonaPreferita(contattoAggiornato.getZonaPreferita());
        esistente.setTipoImmobileCercato(contattoAggiornato.getTipoImmobileCercato());
        return repository.save(esistente);
    }

    public void elimina(Long id) {
        Contatto contatto = trovaPerId(id);
        contatto.setAttivo(false);
        repository.save(contatto);
    }

    public Contatto riattiva(Long id) {
        Contatto contatto = trovaPerId(id);
        contatto.setAttivo(true);
        return repository.save(contatto);
    }

    public RispostaConAvviso<Contatto> aggiungiCodiceFiscale(Long id, String codiceFiscale) {
        Contatto contatto = trovaPerId(id);
        contatto.setCodiceFiscale(codiceFiscale);
        Contatto salvato = repository.save(contatto);

        String avviso = null;
        var esistente = repository.findByCodiceFiscaleAndIdNot(codiceFiscale, id);
        if (esistente.isPresent()) {
            avviso = "Attenzione: questo codice fiscale è già associato a un altro contatto: "
                    + esistente.get().getNome() + " (id: " + esistente.get().getId() + ")";
        }
        return new RispostaConAvviso<>(salvato, avviso);
    }
}