# Architecture Lab

> Exploring, implementing, and validating software architecture
> patterns through hands-on engineering experiments.

## Table of Contents

- [Overview](#overview)
- [Objectives](#objectives)
- [Architecture Principles](#architecture-principles)
- [Hands-on Projects](#hands-on-projects)
- [Architecture Overview](#architecture-overview)
- [Architecture Patterns](#architecture-patterns)
- [Technology Stack](#technology-stack)
- [Architecture Decision Records](#architecture-decision-records-adrs)
- [Roadmap](#roadmap)
- [Getting Started](#getting-started)
- [Engineering Challenges & Lessons Learned](#engineering-challenges--lessons-learned)

## Overview

Architecture Lab is a hands-on engineering initiative dedicated
to exploring software architecture, distributed systems, and
modern enterprise application design.

The repository provides a practical environment for evaluating
architectural patterns, understanding technical trade-offs,
and addressing real-world engineering challenges through
incremental implementations and controlled experiments.

Rather than focusing solely on technology adoption, this lab
emphasizes architectural reasoning, system reliability,
maintainability, scalability, and technical decision-making.

The repository is continuously evolving as new architectural
patterns are implemented, evaluated, and documented.

## Objectives

- Explore and evaluate software architecture patterns through
  practical implementations.
- Design loosely coupled, resilient, and maintainable systems.
- Investigate synchronous and asynchronous communication
  strategies in distributed environments.
- Address distributed data consistency, failure handling,
  and reliability challenges.
- Evaluate architectural trade-offs and document technical
  decisions.
- Validate architectural approaches through testing and
  controlled failure scenarios.
- Establish reusable engineering practices applicable to
  enterprise software development.

## Architecture Principles

The architectural experiments in this repository are guided
by the following principles:

- **Separation of Concerns** — Establish clear boundaries
  between business domains and technical responsibilities.

- **Loose Coupling and High Cohesion** — Minimize dependencies
  while keeping related responsibilities together.

- **Explicit Service Contracts** — Define clear and consistent
  interfaces for synchronous and asynchronous communication.

- **Data Ownership** — Establish clear ownership of data
  within each service or business domain.

- **Resilience by Design** — Anticipate failures and design
  appropriate recovery mechanisms.

- **Consistency by Design** — Select consistency models
  according to business requirements and system constraints.

- **Observability** — Design systems with operational
  visibility and diagnosability in mind.

- **Evolutionary Architecture** — Enable incremental
  architectural improvements as requirements evolve.

- **Pragmatic Decision-Making** — Balance complexity, cost,
  performance, reliability, and business value.

- **Security by Design** — Consider security throughout
  the architectural and development lifecycle.

## Hands-on Projects

### Shopflow — Distributed Order Processing System

Shopflow is a microservices-based e-commerce backend designed
to explore distributed business workflows, service interactions,
event-driven communication, and data consistency challenges.

The system is organized around three business services:

| Service | Responsibility |
| --- | --- |
| Orders Service | Order lifecycle management |
| Inventory Service | Stock management and reservation |
| Payments Service | Payment processing and payment events |

#### Architectural Focus

- Microservices architecture and service boundaries.
- Synchronous communication through REST APIs.
- Asynchronous communication through Apache Kafka.
- Database-per-service pattern.
- Event-driven business workflows.
- Distributed transaction management using the Saga pattern.
- Failure handling and compensating transactions.
- Message processing reliability and idempotency.

#### Project Status

**Active development**

The project evolves incrementally, with each iteration focusing
on specific architectural patterns, engineering challenges,
and system reliability improvements.

Saga compensation is currently under development.

[Explore Shopflow](./shopflow/shopflow-parent/)

## Architecture Overview

### Shopflow — High-Level Architecture

Shopflow combines synchronous REST communication with
asynchronous event-driven interactions to coordinate
distributed business operations across independent services.

The diagram illustrates the evolving Shopflow architecture,
including implemented and in-progress service interactions.

```mermaid
flowchart TB
    Client[API Client]

    subgraph Services["Business Services"]
        Orders[Orders Service]
        Inventory[Inventory Service]
        Payments[Payments Service]
    end

    subgraph Persistence["Data Persistence"]
        OrdersDB[(Orders DB)]
        InventoryDB[(Inventory DB)]
        PaymentsDB[(Payments DB)]
    end

    Kafka{{Apache Kafka}}

    Client -->|REST| Orders
    Orders -->|REST| Inventory

    Orders --> OrdersDB
    Inventory --> InventoryDB
    Payments --> PaymentsDB

    Orders -.->|Publish events| Kafka
    Inventory -.->|Publish events| Kafka
    Kafka -.->|Consume events| Payments
    Payments -.->|Publish events| Kafka
    Kafka -.->|Consume events| Orders
```

### Architectural Characteristics

- Independent business services with dedicated data ownership.
- REST APIs for synchronous service interactions.
- Apache Kafka for asynchronous event-driven communication.
- PostgreSQL for service-level data persistence.
- Docker Compose for local infrastructure provisioning.
- Incremental implementation of distributed reliability patterns.

## Architecture Patterns

The following patterns are explored through practical
implementations and distributed business scenarios.

| Architecture Pattern | Application | Status |
| --- | --- | --- |
| Microservices Architecture | Independent business services | Implemented |
| Database per Service | Dedicated PostgreSQL databases | Implemented |
| Synchronous Communication | REST-based service interactions | Implemented |
| Event-Driven Architecture | Kafka-based asynchronous messaging | Implemented |
| Producer-Consumer Pattern | Event publication and consumption | Implemented |
| Retry Pattern | Recovery from transient processing failures | Implemented |
| Dead Letter Topic | Isolation of failed messages | Implemented |
| Idempotent Consumer | Duplicate event processing prevention in Payments | Implemented |
| Saga Choreography | Distributed order processing workflow | In Progress |
| Compensating Transactions | Payment failure and inventory recovery | In Progress |
| Transactional Outbox | Reliable database and event consistency | Planned |
| Circuit Breaker | Failure isolation between services | Planned |

### Implementation Status

- **Implemented:** Available in the current implementation.
- **In Progress:** Under active development or validation.
- **Planned:** Identified for future architectural experiments.

Ongoing Saga compensation experiments are available on the
[development branch](../../tree/feature/shopflow-saga-compensation).

## Technology Stack

The current technology stack supports the exploration of
enterprise application architecture, distributed systems,
and reliable service communication.

| Category | Technologies |
| --- | --- |
| Programming Language | Java 21 |
| Application Framework | Spring Boot |
| Data Access | Spring Data JPA, Hibernate |
| Object Mapping | MapStruct |
| Developer Productivity | Lombok |
| Relational Database | PostgreSQL |
| Event Streaming | Apache Kafka, Spring Kafka |
| Synchronous Communication | REST APIs |
| Application Monitoring | Spring Boot Actuator |
| Containerization | Docker |
| Local Infrastructure | Docker Compose |
| Build and Dependency Management | Apache Maven |
| Testing | JUnit 5, Mockito, Spring Kafka Test |
| Version Control | Git, GitHub |
| Architecture Documentation | Markdown, Mermaid |

Technology choices are driven by architectural requirements,
engineering trade-offs, and the objectives of each experiment.

The stack evolves incrementally as new architectural
patterns and engineering challenges are introduced.

## Architecture Decision Records (ADRs)

Architectural decisions are an essential part of the
engineering process within this laboratory.

Architecture Decision Records (ADRs) provide a structured
approach to documenting significant technical decisions,
their rationale, and their architectural implications.

Each ADR is intended to capture:

- Context and architectural problem.
- Requirements and constraints.
- Considered alternatives.
- Selected architectural approach.
- Decision rationale.
- Trade-offs and consequences.
- Decision status.

This approach promotes architectural transparency,
knowledge sharing, traceability, and informed
technical decision-making.

### Current Status

Architectural decisions are currently documented within
the project's technical documentation.

Formal Architecture Decision Records will be introduced
incrementally to improve decision traceability, capture
architectural trade-offs, and support long-term
architecture evolution.

## Roadmap

The laboratory follows an incremental, architecture-driven
roadmap focused on solving practical engineering challenges.

### Phase 1 — Distributed Architecture Foundations

- [x] Microservices architecture.
- [x] Service boundaries and data ownership.
- [x] Synchronous REST communication.
- [x] Asynchronous Kafka communication.
- [x] Database-per-service pattern.
- [x] Local containerized infrastructure.

### Phase 2 — Distributed Reliability and Consistency

- [x] Retry mechanisms.
- [x] Dead Letter Topic.
- [x] Idempotent message processing.
- [ ] Saga choreography and compensating transactions.
- [ ] Distributed failure scenario validation.
- [ ] Transactional Outbox pattern.
- [ ] Circuit Breaker pattern.

### Phase 3 — Operational Excellence

- [ ] Centralized logging.
- [ ] Distributed tracing.
- [ ] Metrics and monitoring.
- [ ] Automated integration and end-to-end testing.
- [ ] Performance and scalability evaluation.

### Phase 4 — Cloud-Native Architecture

- [ ] Container orchestration.
- [ ] Automated delivery pipelines.
- [ ] Cloud deployment strategies.
- [ ] Infrastructure as Code.
- [ ] Security and operational hardening.

The roadmap evolves according to architectural findings,
engineering priorities, and lessons learned from each
implementation.

## Getting Started

### Prerequisites

- Java 21
- Apache Maven 3.6.3+
- Git
- Docker
- Docker Compose

### Clone the Repository

```bash
git clone https://github.com/wilkom2009/architecture-lab.git
cd architecture-lab/shopflow/shopflow-parent
```

### Start the Local Infrastructure

```bash
docker compose up -d
docker compose ps
```

The local infrastructure provides:

| Component | Version | Port |
| --- | --- | --- |
| PostgreSQL | 16 | 5432 |
| Apache Kafka | 3.8.0 | 9092 |

### Initialize Service Databases

Each microservice owns a dedicated PostgreSQL database.

For the current main branch, create the service databases
if they do not already exist:

```bash
docker exec shopflow-postgres psql -U postgres -c "CREATE DATABASE orders_db;"
docker exec shopflow-postgres psql -U postgres -c "CREATE DATABASE inventory_db;"
docker exec shopflow-postgres psql -U postgres -c "CREATE DATABASE payments_db;"
```

### Build the Project

```bash
mvn clean compile
```

### Start the Microservices

Run each service in a separate terminal from the
`shopflow/shopflow-parent` directory.

**Inventory Service**

```bash
mvn -pl inventory-service spring-boot:run
```

**Payments Service**

```bash
mvn -pl payments-service spring-boot:run
```

**Orders Service**

```bash
mvn -pl orders-service spring-boot:run
```

### Service Endpoints

| Service | Local Address | Database |
| --- | --- | --- |
| Orders Service | http://localhost:8081 | orders_db |
| Inventory Service | http://localhost:8082 | inventory_db |
| Payments Service | http://localhost:8083 | payments_db |

### Technical Documentation

Additional technical documentation is available in the
[docs directory](./docs/).

- [Development Environment](./docs/01-development-environment.md)
- [Project Architecture](./docs/02-project-architecture.md)
- [Orders Service](./docs/03-orders-service.md)
- [Inventory Service](./docs/04-inventory-service.md)
- [Payments Service](./docs/05-payments-service.md)

## Engineering Challenges & Lessons Learned

The laboratory provides a practical environment for
investigating engineering challenges commonly encountered
in distributed enterprise systems.

| Engineering Challenge | Architectural Consideration |
| --- | --- |
| Service coupling | Balance synchronous and asynchronous communication |
| Data ownership | Maintain clear service boundaries and independent persistence |
| Distributed consistency | Coordinate business operations without relying on a global transaction |
| Transient failures | Apply retry mechanisms and appropriate recovery strategies |
| Duplicate event delivery | Design idempotent message consumers |
| Failed message processing | Isolate unsuccessful messages using Dead Letter Topics |
| Partial business failures | Explore compensating transactions through Saga choreography |
| Concurrent state transitions | Prevent inconsistent business state updates |
| Database and event consistency | Investigate reliable event publication strategies |

### Key Lessons Learned

- Microservices introduce distributed system complexity
  that must be explicitly addressed.

- Asynchronous communication reduces temporal coupling
  but introduces additional consistency and reliability
  challenges.

- Message delivery guarantees must be complemented by
  application-level idempotency.

- Technical failure recovery and business compensation
  address different types of failures.

- Independent data ownership requires explicit coordination
  of distributed business workflows.

- Architectural decisions should be evaluated against
  business requirements, failure scenarios, operational
  constraints, and long-term maintainability.

The laboratory continuously incorporates lessons learned
from implementation, testing, architectural reviews,
and failure scenario analysis.