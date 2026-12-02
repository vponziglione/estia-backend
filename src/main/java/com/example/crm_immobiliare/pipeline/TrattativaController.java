package com.example.crm_immobiliare.pipeline;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trattative")
public class TrattativaController {

    private final TrattativaService service;

    public TrattativaController(TrattativaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Trattativa> getTutte() {
        return service.trovaTutte();
    }

    @GetMapping("/{id}")
    public Trattativa getPerId(@PathVariable Long id) {
        return service.trovaPerId(id);
    }

    @GetMapping("/contatto/{contattoId}")
    public List<Trattativa> getPerContatto(@PathVariable Long contattoId) {
        return service.trovaPerContatto(contattoId);
    }

    @GetMapping("/stato/{stato}")
    public List<Trattativa> getPerStato(@PathVariable StatoTrattativa stato) {
        return service.trovaPerStato(stato);
    }

    @PostMapping
    public Trattativa crea(@RequestBody CreaTrattativaRequest request) {
        return service.crea(request.getContattoId(), request.getImmobileId());
    }

    @PatchMapping("/{id}/stato")
    public Trattativa aggiornaStato(@PathVariable Long id, @RequestBody StatoTrattativa nuovoStato) {
        return service.aggiornaStato(id, nuovoStato);
    }

    @DeleteMapping("/{id}")
    public void elimina(@PathVariable Long id) {
        service.elimina(id);
    }
}