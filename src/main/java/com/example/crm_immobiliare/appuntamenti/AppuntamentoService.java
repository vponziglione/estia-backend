package com.example.crm_immobiliare.appuntamenti;

import com.example.crm_immobiliare.auth.UtenteCorrenteService;
import com.example.crm_immobiliare.contatti.Contatto;
import com.example.crm_immobiliare.contatti.ContattoRepository;
import com.example.crm_immobiliare.shared.RisorsaNonTrovataException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AppuntamentoService {

    private final AppuntamentoRepository repository;
    private final ContattoRepository contattoRepository;
    private final UtenteCorrenteService utenteCorrenteService;

    public AppuntamentoService(AppuntamentoRepository repository,
                               ContattoRepository contattoRepository,
                               UtenteCorrenteService utenteCorrenteService) {
        this.repository = repository;
        this.contattoRepository = contattoRepository;
        this.utenteCorrenteService = utenteCorrenteService;
    }

    public List<Appuntamento> trovaTutti() {
        Long utenteId = utenteCorrenteService.getUtenteCorrente().getId();
        return repository.findByUtenteIdOrderByDataOraAsc(utenteId);
    }

    public List<Appuntamento> trovaProssimi() {
        Long utenteId = utenteCorrenteService.getUtenteCorrente().getId();
        return repository.findByUtenteIdAndDataOraGreaterThanEqualOrderByDataOraAsc(
                utenteId, LocalDateTime.now());
    }

    public Appuntamento crea(CreaAppuntamentoRequest request) {
        Appuntamento appuntamento = new Appuntamento();
        appuntamento.setTitolo(request.getTitolo());
        appuntamento.setDataOra(LocalDateTime.parse(request.getDataOra(), DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        appuntamento.setDescrizione(request.getDescrizione());
        appuntamento.setUtente(utenteCorrenteService.getUtenteCorrente());

        if (request.getContattoId() != null) {
            Contatto contatto = contattoRepository.findById(request.getContattoId())
                    .orElseThrow(() -> new RisorsaNonTrovataException(
                            "Contatto non trovato con id: " + request.getContattoId()));
            appuntamento.setContatto(contatto);
        }

        return repository.save(appuntamento);
    }

    public void elimina(Long id) {
        Long utenteId = utenteCorrenteService.getUtenteCorrente().getId();
        Appuntamento appuntamento = repository.findByIdAndUtenteId(id, utenteId)
                .orElseThrow(() -> new RisorsaNonTrovataException(
                        "Appuntamento non trovato con id: " + id));
        repository.delete(appuntamento);
    }
}