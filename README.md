# Foto Studio — Booking System (Java + PostgreSQL)

Console-based booking and management application for a photo studio, originally built for the Year 2 training internship (May 2026) at my college, CEITI. While the final version implements JavaFX GUI, this repository focuses solely on the console edition to highlight OOP architecture, JDBC persistence, validation, and reporting.

> Note: Domain names, enums, SQL identifiers, and console prompts are kept in Romanian to match the original coursework codebase.

## Project Structure

- `src/fotostudio/enumerari/` — Enums (`EvenimentDenumire`, `TipInregistrare`, `TipPersoana`, `TipSala`, `TipServiciu`)
- `src/fotostudio/interfete/` — Interface (`GenericRepository<T>`)
- `src/fotostudio/model/` — Domain models & composition/inheritance (`Adresa`, `Angajat`, `Client`, abstract `Inregistrare`, `TipEveniment`, `TipStudio`, `TipExterior`)
- `src/fotostudio/repository/` — JDBC DAOs (`AngajatDAO`, `ClientDAO`, `EvenimentDAO`, `ExteriorDAO`, `InregistrareDAO`, `StudioDAO`)
- `src/fotostudio/servicii/` — Pricing (`PretService`), input validation (`ValidationService`), and report export (`RaportService`)
- `src/fotostudio/meniu/` & `util/` — Console menus, DB connection helper (`Connect`), and utilities
- `database/FOTO_STUDIO.sql` — PostgreSQL database with sample seed data

## Database Setup (PostgreSQL)

1. Create a database named `FOTO_STUDIO` in PostgreSQL.
2. Execute `FOTO_STUDIO.sql` to create `Client`, `Angajat`, `Inregistrari`, `Detalii_eveniment`, `Detalii_studio`, and `Detalii_exterior` with foreign keys and sample records.
3. Change on your credentials in `Connect` class.

## Key Features

- **CRUD & Filtering:** Manage clients, employees, and bookings (studio, event, exterior), including date-range queries (`getByInterval`) and past-record guards (`esteInViitor`).
- **Pricing Engine:** Calculates final MDL totals based on booking type, duration, specialist experience, editing add-ons, and client type (`FIZICA` vs. `JURIDICA`).
- **Input Validation:** Checks IDs, `+373` phone numbers, Gmail addresses, working hours, and address fields.
- **Monthly Reports:** Aggregates revenue, unique clients, client segments, and service counts into `Raport_<Month>_<Year>.txt`.

## Running in IntelliJ IDEA

1. Open the console project folder (`Practica de instruire - Foto Studio`).
2. Assign **JDK 17** in **File > Project Structure > Project**.
3. Ensure the PostgreSQL JDBC driver JAR is on the module classpath.
4. Run `fotostudio.Main`.
