Awesome Pizza - Gestione Ordini

Un'applicazione Spring Boot per la gestione degli ordini di una pizzeria, progettata con supporto per persistenza relazionale (SQL Server).

---

##Tecnologie Utilizzate

* **Java**: 17
* **Framework**: Spring Boot 3.4.x
* **Persistenza**:
  * **Spring Data JPA** (Hibernate) $\rightarrow$ Database Relazionale (SQL Server)
* **Database Relazionale**: Microsoft SQL Server (Docker / Windows Native)
* **Build Tool**: Maven

---

## Profili Applicativi & Database

L'applicazione supporta due configurazioni principali gestite tramite i profili Spring Boot:

| Profilo | Target SQL Server | Host / Porta | Credenziali |
| :--- | :--- | :--- | :--- |
| **`default`** | **Docker Container** | `localhost:14333` | `sa` / `YourStrong!Password123` |
| **`dev`** | **SQL Server Locale (Windows)** | `localhost:1433` | *Autenticazione Locale / Windows* |

---

## Avvio del Progetto

### 1. Avvio dell'ambiente Docker (`default`)

Per eseguire SQL Server all'interno di un container Docker con inizializzazione automatica del database e delle tabelle:

```bash
# Avvia i container (SQL Server + Script di Init)
docker compose up -d

# Verifica che i container siano attivi e healthy
docker ps
### 1. Avvio dell'applicazione
./mvnw spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=default"

