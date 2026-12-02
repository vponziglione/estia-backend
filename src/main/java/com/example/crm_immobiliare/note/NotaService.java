package com.example.crm_immobiliare.note;

import com.example.crm_immobiliare.auth.UtenteCorrenteService;
import com.example.crm_immobiliare.shared.RisorsaNonTrovataException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotaService {

    private final NotaRepository repository;
    private final UtenteCorrenteService utenteCorrenteService;

    public NotaService(NotaRepository repository, UtenteCorrenteService utenteCorrenteService) {
        this.repository = repository;
        this.utenteCorrenteService = utenteCorrenteService;
    }

    public List<Nota> trovaTutte() {
        Long utenteId = utenteCorrenteService.getUtenteCorrente().getId();
        return repository.findByUtenteIdOrderByDataCreazioneDesc(utenteId);
    }

    public Nota crea(CreaNotaRequest request) {
        Nota nota = new Nota();
        nota.setTesto(request.getTesto());
        nota.setUtente(utenteCorrenteService.getUtenteCorrente());
        return repository.save(nota);
    }

    public void elimina(Long id) {
        Long utenteId = utenteCorrenteService.getUtenteCorrente().getId();
        Nota nota = repository.findByIdAndUtenteId(id, utenteId)
                .orElseThrow(() -> new RisorsaNonTrovataException("Nota non trovata con id: " + id));
        repository.delete(nota);
    }
}