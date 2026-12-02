package com.example.crm_immobiliare.note;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/note")
public class NotaController {

    private final NotaService service;

    public NotaController(NotaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Nota> getTutte() {
        return service.trovaTutte();
    }

    @PostMapping
    public Nota crea(@Valid @RequestBody CreaNotaRequest request) {
        return service.crea(request);
    }

    @DeleteMapping("/{id}")
    public void elimina(@PathVariable Long id) {
        service.elimina(id);
    }
}