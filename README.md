<div align="center">

# ◈ PRODWATCH X
### Enterprise Production Operations & Database Reliability Platform

**Observe. Investigate. Resolve. Learn.**

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://postgresql.org/)
[![Next.js](https://img.shields.io/badge/Next.js-15-000000?style=for-the-badge&logo=nextdotjs&logoColor=white)](https://nextjs.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://docker.com/)

*A portfolio-grade operations engineering system built around realistic, synthetic financial-service incidents.*

</div>

---

## ✦ Product vision

ProdWatch X is an operations command centre for engineering and support teams. It brings incident lifecycle management, database diagnostics, service health, operational audit trails and remediation runbooks into one interface.

It is designed to demonstrate the engineering practices behind production support and reliability work: structured evidence, controlled state transitions, safe diagnostics, traceable actions, measurable service-level objectives and repeatable deployment.

> **Scope note:** This repository is a runnable portfolio implementation, not a certified banking platform or a production-ready replacement for an enterprise ITSM/observability suite. It uses synthetic data and safe, read-only diagnostic queries. Do not connect it to real customer or payment data.

## ◈ Experience preview

| Operations command centre | Incident investigation | SQL diagnostics |
|---|---|---|
| Service health, open incidents, severity distribution and operational KPIs | Timeline, ownership, severity, evidence and resolution notes | Safe checks for duplicate payments, orphan transactions and failed payments |

## ✦ Core capabilities

| Domain | Capability | Implementation |
|---|---|---|
| Incident operations | Create, assign, prioritize, acknowledge and resolve incidents | Spring REST API + PostgreSQL |
| SLA tracking | Severity-based response and resolution targets | Calculated from incident timestamps |
| Database support | Duplicate payment, orphan transaction and failed-payment checks | Parameterized, read-only SQL |
| Service health | Liveness/readiness and operational summary | Spring Actuator + API |
| Auditability | Record incident state changes and diagnostic executions | Append-only audit records |
| Runbooks | Review controlled remediation instructions | Human-approved, non-executing runbook catalogue |
| Dashboard | Dark-mode operations console | Next.js + TypeScript |
| Delivery | Containerized local environment | Docker Compose |

## 🧭 Architecture

```mermaid
flowchart LR
    U[Operations Engineer] --> UI[Next.js Operations Console]
    UI --> API[Spring Boot REST API]
    API --> INC[Incident Management]
    API --> DIAG[SQL Diagnostics]
    API --> RUN[Runbook Catalogue]
    API --> AUD[Audit Trail]
    INC --> DB[(PostgreSQL)]
    DIAG --> DB
    RUN --> DB
    AUD --> DB
    API --> ACT[Spring Actuator / Health]
```

### Technology decisions

| Layer | Technology | Why it is used |
|---|---|---|
| Backend | Java 21, Spring Boot 3.4 | Typed domain model, REST APIs, validation and maintainable service boundaries |
| Persistence | PostgreSQL 16, Spring Data JPA | Relational integrity, indexed queries and durable incident history |
| Frontend | Next.js 15, React, TypeScript | Component-driven operations UI |
| Styling | CSS variables, responsive CSS | Consistent design tokens and accessible contrast |
| API contract | OpenAPI / Swagger UI | Discoverable and testable endpoints |
| Observability | Spring Actuator, structured application logs | Health and runtime diagnostics |
| Local delivery | Docker Compose | Reproducible local environment |

## 🚀 Quick start

### Prerequisites

- Docker Desktop or Docker Engine with Compose
- Git
- Optional for local development: Java 21, Maven 3.9+, Node.js 20+

### Run the complete stack

```bash
git clone https://github.com/<your-github-username>/prodwatch-x.git
cd prodwatch-x
docker compose up --build
```

Open:

| Service | URL |
|---|---|
| Operations dashboard | http://localhost:3000 |
| Backend API | http://localhost:8080/api |
| Swagger UI | http://localhost:8080/swagger-ui/index.html |
| Health endpoint | http://localhost:8080/actuator/health |
| PostgreSQL | localhost:5432 |

The database is initialized with synthetic sample data on first startup.

### Stop the stack

```bash
docker compose down
```

Remove local database data as well:

```bash
docker compose down -v
```

## 🧪 API reference

Base URL: `http://localhost:8080/api`

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/dashboard/summary` | Operational KPIs and incident counts |
| `GET` | `/incidents` | List incidents |
| `GET` | `/incidents/{id}` | Incident detail and audit timeline |
| `POST` | `/incidents` | Create an incident |
| `PATCH` | `/incidents/{id}/status` | Controlled status transition |
| `GET` | `/diagnostics` | List available diagnostic checks |
| `POST` | `/diagnostics/{key}/run` | Execute a predefined read-only SQL check |
| `GET` | `/runbooks` | List support runbooks |
| `GET` | `/audit` | View recent audit events |

### Example: create an incident

```bash
curl -X POST http://localhost:8080/api/incidents \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Payment API elevated failure rate",
    "service": "payment-api",
    "severity": "P1",
    "description": "Synthetic scenario: payment failures exceeded the alert threshold.",
    "owner": "operations"
  }'
```

### Example: run a safe diagnostic

```bash
curl -X POST http://localhost:8080/api/diagnostics/failed-payments/run
```

Only predefined diagnostic keys are accepted. The API does not accept arbitrary SQL from clients.

## 🗃️ Data model

```mermaid
erDiagram
    INCIDENT ||--o{ AUDIT_EVENT : generates
    INCIDENT {
      uuid id PK
      varchar title
      varchar service
      varchar severity
      varchar status
      varchar owner
      timestamptz created_at
      timestamptz updated_at
    }
    AUDIT_EVENT {
      uuid id PK
      uuid incident_id FK
      varchar event_type
      text details
      timestamptz created_at
    }
```

## 🛡️ Reliability and security principles

- **Safe-by-default diagnostics:** only allowlisted, read-only SQL checks are exposed.
- **Input validation:** request payloads are validated at the API boundary.
- **Controlled transitions:** incident status changes are validated by the domain service.
- **Audit trail:** state changes and diagnostic executions create audit events.
- **Synthetic data only:** seeded payment records are fictional.
- **No secrets in source:** configure connection details through environment variables.
- **Operational health:** Actuator health endpoints are exposed for local monitoring.

## 🧰 Repository structure

```text
prodwatch-x/
├── backend/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/prodwatch/
│       │   ├── ProdWatchApplication.java
│       │   ├── config/
│       │   ├── controller/
│       │   ├── domain/
│       │   ├── dto/
│       │   ├── repository/
│       │   └── service/
│       └── resources/
│           └── application.yml
├── frontend/
│   ├── Dockerfile
│   ├── app/
│   │   ├── globals.css
│   │   ├── layout.tsx
│   │   └── page.tsx
│   ├── package.json
│   └── tsconfig.json
├── database/
│   └── init/
│       └──  V1__sample_data.sql
├── docker-compose.yml
├── .env.example
└── .gitignore
```

## 🧑‍💻 Local development

### Backend

```bash
cd backend
mvn spring-boot:run
```

Set `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` if you are not using the Compose defaults.

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Set `NEXT_PUBLIC_API_URL=http://localhost:8080/api` if the API is running elsewhere.

## 🧭 Engineering roadmap

| Priority | Planned capability | Engineering value |
|---|---|---|
| P1 | Authentication, RBAC and team-level permissions | Secure operational access |
| P1 | Integration tests with Testcontainers | Real database-backed verification |
| P1 | Prometheus metrics and Grafana dashboards | Service-level observability |
| P2 | OpenTelemetry traces and correlation IDs | Cross-service investigation |
| P2 | Kafka-based incident event ingestion | Asynchronous event processing |
| P2 | SLA policy configuration and breach notifications | Operational governance |
| P2 | Approval workflow for remediation execution | Controlled change management |
| P3 | Change calendar and deployment correlation | Incident/change relationship |
| P3 | MTTR, MTBF and SLO reporting | Reliability analytics |

## 📈 Suggested engineering metrics

Do not publish invented performance claims. Once you load test the application, record measured values here:

| Metric | Measurement method | Result |
|---|---|---|
| API p95 latency | k6 or Gatling | To be measured |
| Throughput | k6 or Gatling | To be measured |
| Test coverage | JaCoCo | To be measured |
| Database query plans | `EXPLAIN (ANALYZE, BUFFERS)` on synthetic data | To be measured |
| Container resource usage | Docker stats | To be measured |

## 🤝 Contributing

1. Create a feature branch.
2. Add or update tests.
3. Run backend and frontend checks.
4. Open a pull request with context, screenshots and test evidence.

## 📄 License

MIT. See [LICENSE](LICENSE).

---

<div align="center">

**Built as an engineering portfolio project focused on Production Support, SQL Operations and Reliability Engineering.**

</div>
