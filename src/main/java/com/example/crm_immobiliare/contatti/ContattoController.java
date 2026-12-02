package com.example.crm_immobiliare.contatti;

import com.example.crm_immobiliare.shared.RispostaConAvviso;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/contatti")
public class ContattoController {

    private final ContattoService service;

    public ContattoController(ContattoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Contatto> getTutti() {
        return service.trovaTutti();
    }

    @GetMapping("/{id}")
    public Contatto getPerId(@PathVariable Long id) {
        return service.trovaPerId(id);
    }

    @PostMapping
    public RispostaConAvviso<Contatto> crea(@Valid @RequestBody Contatto contatto) {
        return service.crea(contatto);
    }

    @PutMapping("/{id}")
    public Contatto aggiorna(@PathVariable Long id, @Valid @RequestBody Contatto contatto) {
        return service.aggiorna(id, contatto);
    }

    @PreAuthorize("hasRole('ADMIN_AGENZIA')")
    @DeleteMapping("/{id}")
    public void elimina(@PathVariable Long id) {
        service.elimina(id);
    }

    @PatchMapping("/{id}/codice-fiscale")
    public RispostaConAvviso<Contatto> aggiungiCodiceFiscale(@PathVariable Long id, @RequestBody String codiceFiscale) {
        return service.aggiungiCodiceFiscale(id, codiceFiscale);
    }

    @PatchMapping("/{id}/riattiva")
    public Contatto riattiva(@PathVariable Long id) {
        return service.riattiva(id);
    }


}