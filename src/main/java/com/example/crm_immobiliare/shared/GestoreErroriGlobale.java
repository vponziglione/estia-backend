package com.example.crm_immobiliare.shared;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.security.authorization.AuthorizationDeniedException;
import java.util.List;

@RestControllerAdvice
public class GestoreErroriGlobale {

    // Errori di validazione (@Valid fallito su un'entità)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroreResponse> gestisciValidazione(MethodArgumentNotValidException ex) {
        List<String> dettagli = ex.getBindingResult().getFieldErrors().stream()
                .map(errore -> errore.getField() + ": " + errore.getDefaultMessage())
                .toList();

        ErroreResponse errore = new ErroreResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Dati non validi",
                dettagli
        );
        return ResponseEntity.badRequest().body(errore);
    }

    // Entità non trovata (es. trovaPerId che lancia RuntimeException)
    @ExceptionHandler(RisorsaNonTrovataException.class)
    public ResponseEntity<ErroreResponse> gestisciNonTrovato(RisorsaNonTrovataException ex) {
        ErroreResponse errore = new ErroreResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errore);
    }

    // Fallback per qualunque altro errore imprevisto
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroreResponse> gestisciGenerico(Exception ex) {
        ErroreResponse errore = new ErroreResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Si è verificato un errore interno"
        );
        return ResponseEntity.internalServerError().body(errore);
    }

    @ExceptionHandler(CredenzialiNonValideException.class)
    public ResponseEntity<ErroreResponse> gestisciCredenzialiNonValide(CredenzialiNonValideException ex) {
        ErroreResponse errore = new ErroreResponse(HttpStatus.UNAUTHORIZED.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errore);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErroreResponse> gestisciAccessoNegato(AuthorizationDeniedException ex) {
        ErroreResponse errore = new ErroreResponse(
                HttpStatus.FORBIDDEN.value(),
                "Non hai i permessi necessari per eseguire questa operazione"
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errore);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroreResponse> gestisciVincoloIntegrita(DataIntegrityViolationException ex) {
        ErroreResponse errore = new ErroreResponse(
                HttpStatus.CONFLICT.value(),
                "Impossibile completare l'operazione: questo elemento è collegato ad altri dati (es. una trattativa esistente)"
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errore);
    }
}