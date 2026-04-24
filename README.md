# Relational Database Design & Application Development — MS SQL + JDBC

A university database project developed for the **Database Systems (SAB)** course at ETF Belgrade. The project involves the complete design and implementation of a relational **Movies (FILMOVI)** database in **Microsoft SQL Server**, paired with a Java application that interacts with it through **JDBC**.

***

## Overview

The project covers the full lifecycle of database application development:
- Relational schema design with entity-relationship modeling (`DijagramBaze.png`)
- Database creation and population via T-SQL scripts
- Stored procedures and triggers for business logic enforcement
- A Java JDBC application implementing a structured interface for database operations, tested via an automated test runner

***

## Repository Structure

```
Relational-Database-Design-Application-Development-MS-SQL-JDBC-/
├── student/rs/ac/bg/etf/sab/        # Java source — student implementation
│   ├── va220569_GeneralOperations.java
│   ├── va220569_GenresOperations.java
│   ├── va220569_MoviesOperations.java
│   ├── va220569_RatingsOperations.java
│   ├── va220569_TagsOperations.java
│   ├── va220569_UsersOperations.java
│   └── va220569_WatchlistsOperations.java
├── StudentMain.java                 # Entry point — wires implementations to test runner
├── va220569.sql                     # Full database schema + seed data (290 lines)
├── va220569-procedure.sql           # Stored procedure: SP_REWARD_USER
├── va220569-trigger.sql             # Database trigger
├── DijagramBaze.png                 # Entity-Relationship diagram
├── FILMOVI.bak                      # MS SQL Server database backup
└── README.md
```

***

## Database — FILMOVI

The database models a movie platform with the following core entities:

| Table | Description |
|-------|-------------|
| `FILM` | Movies — title, year, duration, etc. |
| `KORISNIK` | Users — includes `broj_nagrada` (reward count) |
| `ZANR` | Genres |
| `OCENA` | Ratings — user scores per film |
| `PRIPADANJE` | Film–Genre relationship |
| `TAG` | Tags for films |
| `WATCHLIST` | User watchlists |

### Stored Procedure — `SP_REWARD_USER`

Rewards a user (`IDKor`) for rating a film (`IDFilm`) if all of the following conditions hold:
1. The user has rated **at least 10 distinct films**
2. The film belongs to a genre in which the user's **average rating ≥ 8**
3. The film's **average rating from other users < 6** (hidden gem discovery)

If conditions are met, `broj_nagrada` on the `KORISNIK` record is incremented and `1` is returned; otherwise `0`.

### Trigger — `va220569-trigger.sql`

An MS SQL Server trigger that enforces business rule constraints automatically on relevant table operations.

***

## Java Application

The Java application connects to the local MS SQL Server instance via JDBC and implements 7 operation interfaces defined by the course framework:

| Implementation Class | Interface | Responsibility |
|----------------------|-----------|----------------|
| `va220569_GeneralOperations` | `GeneralOperations` | Database-wide / utility operations |
| `va220569_GenresOperations` | `GenresOperations` | Genre CRUD and queries |
| `va220569_MoviesOperations` | `MoviesOperations` | Movie CRUD and queries |
| `va220569_RatingsOperations` | `RatingsOperations` | Rating management |
| `va220569_TagsOperations` | `TagsOperations` | Tag management |
| `va220569_UsersOperations` | `UsersOperations` | User management |
| `va220569_WatchlistsOperations` | `WatchlistsOperations` | Watchlist management |

`StudentMain.java` wires all implementations together and passes them to the course-provided `TestHandler` + `TestRunner` for automated grading.

### JDBC Connection

```java
DriverManager.getConnection(
    "jdbc:sqlserver://localhost:1433;encrypt=false;database=FILMOVI",
    "va", "123"
);
```

> Update the username and password to match your local MS SQL Server configuration before running.

***

## Prerequisites

- **Java JDK 8+**
- **Microsoft SQL Server** (local instance on port 1433) or **SQL Server Express**
- **MSSQL JDBC Driver** — `mssql-jdbc-*.jar` on the classpath
- **IntelliJ IDEA** or **Eclipse** (recommended)

***

## Setup

### 1. Restore the Database

Open SQL Server Management Studio (SSMS) and restore the database from the backup:

```
Right-click Databases → Restore Database → Device → FILMOVI.bak
```

Or run the schema manually:
```sql
-- In SSMS or Azure Data Studio
USE master;
-- Then execute va220569.sql to create schema and seed data
```

### 2. Create stored procedure and trigger

```sql
-- Run in SSMS against the FILMOVI database
-- Execute va220569-procedure.sql
-- Execute va220569-trigger.sql
```

### 3. Run the Java Application

Import the project into IntelliJ IDEA or Eclipse, add the MSSQL JDBC driver to the classpath, then run `StudentMain.java`.

***

## ER Diagram

The full entity-relationship diagram is available in `DijagramBaze.png` at the repository root.

***

## Author

**Andrej Veličkov**  
ETF Belgrade — Database Systems (SAB) course project
