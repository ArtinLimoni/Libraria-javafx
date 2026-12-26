# Libraria

Aplikacion desktop për menaxhimin e librave, i ndërtuar me JavaFX dhe MySQL.

Projekti mundëson ruajtjen, kërkimin dhe fshirjen e librave përmes një ndërfaqeje të thjeshtë me tri tabe. Kodi është i ndarë në shtresa, që pamja, logjika dhe qasja në databazë të mos përzihen.

## Pamja

![Ilustrim i tri tabeve të aplikacionit](docs/pamja.svg)

*Ilustrim i ndërfaqes.*

## Funksionalitetet

- Shtimi i një libri (titulli, autori, viti, çmimi)
- Shfaqja e të gjithë librave
- Kërkimi sipas titullit ose autorit
- Fshirja e një libri sipas ID-së
- Validimi i të dhënave dhe mesazhet e gabimit

## Si funksionon

```mermaid
flowchart LR
    A[libraria-view.fxml] --> B[LibriController]
    B --> C[LibriService]
    C --> D[LibriRepository]
    D --> E[(MySQL: libraria)]
```

| Shtresa | Detyra |
|---|---|
| Controller | Lexon fushat, reagon te butonat, shfaq gabimet |
| Service | Validon të dhënat |
| Repository | Ekzekuton query-t SQL |
| Model | Përfaqëson një libër |

## Teknologjitë

- Java (JDK 17 ose më i ri)
- JavaFX 21 (FXML)
- MySQL 8 me JDBC
- Maven

## Struktura

```
src/main/java
├── org/example/libraria   # LibrariaApplication (pika e nisjes)
├── controller             # LibriController
├── service                # LibriService (validimi)
├── Repository             # LibriRepository, DatabaseConnection
├── model                  # Libri
└── exceptions             # LibriValidationException
src/main/resources/org/example/libraria
└── libraria-view.fxml     # pamja
```

## Instalimi

1. Klono projektin:

   ```bash
   git clone <URL-ja-e-repository-t>
   cd Libraria
   ```

2. Krijo databazën në MySQL:

   ```sql
   CREATE DATABASE IF NOT EXISTS libraria;
   USE libraria;

   CREATE TABLE IF NOT EXISTS librat (
       id      INT AUTO_INCREMENT PRIMARY KEY,
       titulli VARCHAR(255) NOT NULL,
       autori  VARCHAR(255) NOT NULL,
       viti    INT NOT NULL,
       cmimi   DOUBLE NOT NULL
   );
   ```

3. Shkruaj passwordin tënd të MySQL-it te `src/main/java/Repository/DatabaseConnection.java`.

4. Nise aplikacionin:

   ```bash
   ./mvnw clean javafx:run
   ```

   Në Windows: `mvnw.cmd clean javafx:run`

## Përdorimi

| Veprimi | Hapat |
|---|---|
| Shto libër | Tabi **Shto libër** → plotëso fushat → **Ruaj** |
| Shfaq librat | Tabi **Librat** → **Shfaq të gjithë** |
| Kërko | Tabi **Librat** → shkruaj titullin ose autorin → **Kërko** |
| Fshij | Tabi **Fshij** → shkruaj ID-në → **Fshij librin** |

## Rregullat e validimit

- Titulli dhe autori nuk mund të jenë bosh.
- Viti duhet të jetë numër i plotë më i madh se 0.
- Çmimi duhet të jetë numër jonegativ (p.sh. `5.50`).

## Problemet e shpeshta

| Gabimi | Zgjidhja |
|---|---|
| `Access denied for user 'root'` | Kontrollo passwordin te `DatabaseConnection.java` |
| `Unknown database 'libraria'` | Ekzekuto skriptën SQL më lart |
| `Communications link failure` | Ndize MySQL-in (porti 3306) |
