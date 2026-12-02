package com.example.crm_immobiliare.auth;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class RateLimiterService {

    private static final int MAX_TENTATIVI = 5;
    private static final long FINESTRA_MINUTI = 15;

    private final ConcurrentHashMap<String, TentativiInfo> tentativiPerEmail = new ConcurrentHashMap<>();

    public boolean isBloccato(String email) {
        TentativiInfo info = tentativiPerEmail.get(email);
        if (info == null) {
            return false;
        }
        if (Instant.now().isAfter(info.primoTentativo.plusSeconds(FINESTRA_MINUTI * 60))) {
            tentativiPerEmail.remove(email); // finestra scaduta, reset
            return false;
        }
        return info.contatore.get() >= MAX_TENTATIVI;
    }

    public void registraTentativoFallito(String email) {
        tentativiPerEmail.compute(email, (key, info) -> {
            if (info == null || Instant.now().isAfter(info.primoTentativo.plusSeconds(FINESTRA_MINUTI * 60))) {
                return new TentativiInfo(Instant.now());
            }
            info.contatore.incrementAndGet();
            return info;
        });
    }

    public void registraLoginRiuscito(String email) {
        tentativiPerEmail.remove(email); // login riuscito: azzera i tentativi falliti precedenti
    }

    private static class TentativiInfo {
        final Instant primoTentativo;
        final AtomicInteger contatore = new AtomicInteger(1);

        TentativiInfo(Instant primoTentativo) {
            this.primoTentativo = primoTentativo;
        }
    }
}