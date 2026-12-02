package com.example.crm_immobiliare.matching;

import com.example.crm_immobiliare.immobili.Immobile;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matching")
public class MatchingController {

    private final MatchingService matchingService;

    public MatchingController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    @GetMapping("/contatto/{contattoId}")
    public List<Immobile> immobiliPerContatto(@PathVariable Long contattoId) {
        return matchingService.trovaImmobiliPerContatto(contattoId);
    }
}