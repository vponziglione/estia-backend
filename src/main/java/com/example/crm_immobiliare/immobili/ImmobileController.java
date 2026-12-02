package com.example.crm_immobiliare.immobili;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.crm_immobiliare.shared.RispostaConAvviso;
@RestController
@RequestMapping("/api/immobili")
public class ImmobileController {

    private final ImmobileService service;

    public ImmobileController(ImmobileService service) {
        this.service = service;
    }

    @GetMapping
    public List<Immobile> getTutti() {
        return service.trovaTutti();
    }

    @GetMapping("/{id}")
    public Immobile getPerId(@PathVariable Long id) {
        return service.trovaPerId(id);
    }

    @PostMapping
    public RispostaConAvviso<Immobile> crea(@Valid @RequestBody Immobile immobile) {
        return service.crea(immobile);
    }

    @PutMapping("/{id}")
    public Immobile aggiorna(@PathVariable Long id, @RequestBody Immobile immobile) {
        return service.aggiorna(id, immobile);
    }

    @DeleteMapping("/{id}")
    public void elimina(@PathVariable Long id) {
        service.elimina(id);
    }

    @PostMapping("/bulk")
    public List<Immobile> creaMultipli(@RequestBody List<Immobile> immobili) {
        return service.creaMultipli(immobili);
    }

    @PatchMapping("/{id}/riattiva")
    public Immobile riattiva(@PathVariable Long id) {
        return service.riattiva(id);
    }

}