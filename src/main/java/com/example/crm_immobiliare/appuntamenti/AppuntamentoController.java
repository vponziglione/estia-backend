package com.example.crm_immobiliare.appuntamenti;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appuntamenti")
public class AppuntamentoController {

    private final AppuntamentoService service;

    public AppuntamentoController(AppuntamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Appuntamento> getTutti() {
        return service.trovaTutti();
    }

    @GetMapping("/prossimi")
    public List<Appuntamento> getProssimi() {
        return service.trovaProssimi();
    }

    @PostMapping
    public Appuntamento crea(@Valid @RequestBody CreaAppuntamentoRequest request) {
        return service.crea(request);
    }

    @DeleteMapping("/{id}")
    public void elimina(@PathVariable Long id) {
        service.elimina(id);
    }
}