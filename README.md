# Estia backend

CRM verticale per agenzie immobiliari indipendenti: gestione contatti,
immobili, trattative con pipeline a stati, matching automatico
cliente-immobile e calendario appuntamenti.

## Stack
Java 21 · Spring Boot 4 · Spring Data JPA · Spring Security (JWT) ·
PostgreSQL · Lombok

## Funzionalità
- Autenticazione JWT con ruoli (agente / admin agenzia) e rate limiting sul login
- CRUD contatti e immobili con soft delete e avvisi sui possibili doppioni
- Matching immobili compatibili con i criteri di un contatto (JPQL)
- Trattative con stati (lead, visita, offerta, chiusa)
- Appuntamenti e note privati per agente
- Validazione input e gestione centralizzata degli errori

## Avvio in locale
1. Installa Java 21 e PostgreSQL, poi crea il database `crm_immobiliare`
2. Imposta le variabili d'ambiente `DB_PASSWORD` e `JWT_SECRET`
   (vedi `application.properties.example`)
3. Avvia `CrmImmobiliareApplication`: il server parte su `http://localhost:8080`

<p align="center">
  <img src="docs/logo.png" alt="Estia" width="280">
</p>

# Estia: CRM immobiliare

## Anteprima

![Dashboard](docs/Dashboard 2.png)

<p>
  <img src="docs/Calendario 7.png" alt="Calendario" width="49%">
  <img src="docs/matching.png" alt="Matching" width="49%">
</p>


Il frontend è nel repository `estia-frontend`.
