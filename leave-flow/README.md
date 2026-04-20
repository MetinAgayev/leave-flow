# LeaveFlow

> A lightweight, self-hostable Leave & Absence Management system for small and medium-sized companies.
> Built with Java, Spring Boot, Camunda BPMN, Apache Kafka, and PostgreSQL.

---

## Why LeaveFlow?

Most small companies manage leave requests through WhatsApp messages or Excel sheets.
LeaveFlow brings a proper approval workflow, team calendar, and notification system —
without the complexity or cost of enterprise HR software.

---

## Architecture

LeaveFlow follows **Hexagonal Architecture** (Ports & Adapters):

```
┌─────────────────────────────────────────────────────────┐
│                        Domain                           │
│   LeaveRequest  │  Employee  │  LeaveBalance            │
│   (pure business logic, no framework dependencies)      │
└────────────┬────────────────────────┬───────────────────┘
             │ Port (in)              │ Port (out)
             │                        │
┌────────────▼──────────┐  ┌──────────▼───────────────────┐
│   Application Layer   │  │     Infrastructure Layer     │
│   SubmitLeaveUseCase  │  │   PostgreSQL (JPA)           │
│   ApproveLeaveUseCase │  │   Kafka (notifications)      │
│   RejectLeaveUseCase  │  │   Camunda (BPMN workflow)    │
│   GetBalanceUseCase   │  │   REST Controllers           │
└───────────────────────┘  └──────────────────────────────┘
```

### Workflow (Camunda BPMN)

```
Employee submits request
        │
        ▼
  [Kafka Event Published]
        │
        ▼
  Manager notified (email / Telegram)
        │
      ┌─┴─┐
   Approve  Reject
      │        │
      ▼        ▼
  Balance   Employee
  deducted  notified
      │
      ▼
  Employee notified
```

---

## Tech Stack

| Layer        | Technology                          |
|--------------|-------------------------------------|
| Language     | Java 17                             |
| Framework    | Spring Boot 3.x                     |
| Workflow     | Camunda 8 (Zeebe)                   |
| Messaging    | Apache Kafka                        |
| Database     | PostgreSQL                          |
| Migration    | Flyway                              |
| Auth         | Spring Security + JWT               |
| Docs         | OpenAPI / Swagger UI                |
| Container    | Docker + Docker Compose             |
| Build        | Maven                               |

---

## Project Structure

```
leave-flow/
├── src/main/java/com/leaveflow/
│   ├── domain/
│   │   ├── model/                  # Pure domain entities
│   │   │   ├── LeaveRequest.java
│   │   │   ├── Employee.java
│   │   │   ├── LeaveBalance.java
│   │   │   └── LeaveType.java
│   │   └── port/
│   │       ├── in/                 # Use case interfaces (driving ports)
│   │       │   ├── SubmitLeaveUseCase.java
│   │       │   ├── ApproveLeaveUseCase.java
│   │       │   ├── RejectLeaveUseCase.java
│   │       │   └── GetLeaveBalanceUseCase.java
│   │       └── out/                # Repository/messaging interfaces (driven ports)
│   │           ├── LeaveRequestRepository.java
│   │           ├── EmployeeRepository.java
│   │           ├── LeaveBalanceRepository.java
│   │           └── NotificationPort.java
│   ├── application/
│   │   └── usecase/                # Use case implementations
│   │       ├── SubmitLeaveService.java
│   │       ├── ApproveLeaveService.java
│   │       ├── RejectLeaveService.java
│   │       └── GetLeaveBalanceService.java
│   └── infrastructure/
│       ├── persistence/
│       │   ├── entity/             # JPA entities
│       │   ├── repository/         # Spring Data JPA repositories
│       │   └── adapter/            # Adapters implementing out-ports
│       ├── messaging/
│       │   ├── kafka/              # Kafka producers & consumers
│       │   └── camunda/            # Camunda job workers
│       └── web/
│           ├── controller/         # REST controllers
│           ├── dto/                # Request / Response DTOs
│           └── mapper/             # DTO <-> Domain mappers
├── src/main/resources/
│   ├── processes/
│   │   └── leave-approval.bpmn    # Camunda BPMN process definition
│   ├── db/migration/              # Flyway SQL migrations
│   │   ├── V1__create_employees.sql
│   │   ├── V2__create_leave_requests.sql
│   │   └── V3__create_leave_balances.sql
│   └── application.yml
├── docker/
│   ├── docker-compose.yml
│   └── docker-compose.dev.yml
├── pom.xml
└── README.md
```

---

## Getting Started

```bash
# 1. Clone the repo
git clone https://github.com/MetinAgayev/leave-flow.git
cd leave-flow

# 2. Start infrastructure (PostgreSQL, Kafka, Camunda)
docker-compose -f docker/docker-compose.dev.yml up -d

# 3. Run the application
./mvnw spring-boot:run

# 4. Open Swagger UI
open http://localhost:8080/swagger-ui.html
```

---

## API Endpoints

| Method | Endpoint                          | Description                  |
|--------|-----------------------------------|------------------------------|
| POST   | `/api/v1/leave-requests`          | Submit a leave request       |
| GET    | `/api/v1/leave-requests`          | List all requests (manager)  |
| GET    | `/api/v1/leave-requests/{id}`     | Get request by ID            |
| PUT    | `/api/v1/leave-requests/{id}/approve` | Approve a request        |
| PUT    | `/api/v1/leave-requests/{id}/reject`  | Reject a request         |
| GET    | `/api/v1/employees/{id}/balance`  | Get leave balance            |
| GET    | `/api/v1/employees/{id}/calendar` | Get team calendar            |

---

## Roadmap

- [x] Project structure & architecture
- [ ] Domain model & use cases
- [ ] Flyway DB migrations
- [ ] Camunda BPMN leave approval workflow
- [ ] Kafka notification events
- [ ] JWT authentication
- [ ] Swagger documentation
- [ ] Telegram bot notifications
- [ ] Frontend (React or Thymeleaf)
- [ ] Docker Compose full setup

---

## Author

**Metin Agayev** — Backend Software Developer  
[linkedin.com/in/metin-agayev-b8a80720a](https://linkedin.com/in/metin-agayev-b8a80720a) · [github.com/MetinAgayev](https://github.com/MetinAgayev)
