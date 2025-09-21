# E-commerce Backend POC

This is a **proof-of-concept backend** for an e-commerce application designed to demonstrate a **migration from a legacy Java/Postgres app to a Python/MongoDB app using Event-Driven Architecture (EDA)**.

The project includes:
- Spring Boot 3 backend (Java 17)
- PostgreSQL database
- LocalStack for SQS emulation
- Product and User entities with **full CRUD**, where:
    - `GET` is exposed via REST endpoints
    - `CREATE` / `UPDATE` / `DELETE` are handled via **SQS messages**

---
**Notes:**
- `GET` requests query the backend REST endpoints.
- `UPSERT` and `DELETE` operations are sent as messages to SQS.
- The backend listens to the SQS queues (`product-events-queue`, `user-events-queue`) and updates the DB in real-time.

This design allows both the legacy and new backend to consume the same events, keeping data synchronized during migration.

---
## Requirements

- Docker & Docker Compose
- Maven
- JDK 17

---

## Getting Started

1. **Clone the repository**

```bash
git clone <repo-url>
cd <repo-folder>