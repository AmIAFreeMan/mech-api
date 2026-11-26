# mech-api

A RESTful backend API built with **Java 21** and **Spring Boot** that provides validated mechanical engineering calculations, material property lookups, and persistent project storage.

**Live Interactive API Docs (Swagger UI):** [https://mech-api.onrender.com](https://mech-api.onrender.com)  
*(Note: Hosted on Render's free tier; the first request after inactivity may take ~45 seconds to cold-start.)*

---

## Background & Architecture

[MechCalc](https://github.com/AmIAFreeMan/MechCalc) was originally designed as a standalone, offline JavaFX desktop tool with formulas embedded directly inside the client. **`mech-api`** extracts and expands that calculation and material-lookup engine into a centralized, stateless REST service—allowing engineering formulas, standardized material catalogs, and saved user assemblies to be persisted in PostgreSQL and consumed by desktop, web, or automated clients over HTTP.

---

## Features

- **Engineering Calculation Engine:** Exposes REST endpoints for standard mechanical formulas derived from the *Manuale di Meccanica* (e.g., allowable gear stress $\sigma = \frac{R_m}{g_r} \cdot \frac{A}{A + V}$) with strict domain and unit validation.
- **Material & Component Catalog:** Persistent CRUD endpoints for mechanical materials ($R_m$, yield strength, density) and saved calculation assemblies stored in **PostgreSQL**.
- **Authentication & Security:** Stateless user authentication and endpoint protection using **Spring Security + JWT**.
- **Interactive OpenAPI Documentation:** Built-in **Swagger UI** allowing direct browser testing of all endpoints and request/response schemas.
- **Containerized & Tested:** Reproducible local stack with **Docker Compose** and automated unit/integration tests using **JUnit 5** and **Testcontainers**.

---

## Tech Stack

- **Language & Framework:** Java 21, Spring Boot 3 (Web, Data JPA, Security, Validation)
- **Database & Migrations:** PostgreSQL, Flyway
- **Documentation:** Springdoc OpenAPI (Swagger UI)
- **Infrastructure & CI:** Docker, Docker Compose, GitHub Actions

---

## API Overview

| Method | Endpoint | Description | Auth |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/auth/register` | Register a new engineer account | Public |
| `POST` | `/api/v1/auth/login` | Authenticate and receive a JWT token | Public |
| `GET` | `/api/v1/materials` | List or filter standard mechanical materials | Public |
| `POST` | `/api/v1/calculations/gear-stress` | Compute allowable gear stress ($\sigma$) from input parameters | Public |
| `POST` | `/api/v1/projects` | Save a calculation assembly to a user workspace | Bearer JWT |
| `GET` | `/api/v1/projects` | Retrieve saved user calculation projects | Bearer JWT |

---

## Running Locally

### Option 1: Docker Compose (Recommended)
```bash
git clone [https://github.com/AmIAFreeMan/mech-api.git](https://github.com/AmIAFreeMan/mech-api.git)
cd mech-api
docker compose up --build
