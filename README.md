# TaskMaster Backend 🚀

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-green?style=for-the-badge&logo=spring-boot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?style=for-the-badge&logo=postgresql)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-Enabled-red?style=for-the-badge&logo=apachekafka)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue?style=for-the-badge&logo=docker)

A robust, production-ready **Task Management System** built with modern Java technologies. This application features enterprise-grade security, comprehensive task management capabilities, and a scalable architecture fully containerized with Docker.

---

## 📑 Table of Contents
- [✨ Features](#-features)
- [🏗️ Architecture](#-architecture)
- [📂 Directory Structure](#-directory-structure)
- [🚀 Getting Started](#-getting-started)
- [🔌 API Endpoints](#-api-endpoints)
- [🛠️ Tech Stack](#-tech-stack)

---

## ✨ Features

We have implemented a comprehensive set of features to ensure a seamless task management experience.

<details>
<summary><b>🔐 User Management & Security</b> (Click to expand)</summary>

- [x] **User Registration & Login:** Secure authentication flow.
- [x] **JWT Authentication:** Stateless security using JSON Web Tokens.
- [x] **Role-Based Access Control (RBAC):** Distinct `ADMIN` and `USER` roles.
- [x] **Input Validation:** Strict validation using Hibernate Validator.
</details>

<details>
<summary><b>📝 Core Task Management</b></summary>

- [x] **CRUD Operations:** Create, Read, Update, Delete tasks effortlessly.
- [x] **Pagination & Sorting:** Efficiently browse through large lists of tasks.
- [x] **Advanced Filtering:** Filter tasks by status, priority, and completion.
</details>

<details>
<summary><b>🚀 Advanced Capabilities</b></summary>

- [x] **Performance Caching:** Redis/Spring Cache integration for high-speed reads.
- [x] **Rate Limiting:** Bucket4j implementation to prevent API abuse.
- [x] **File Attachments:** Upload images/documents to tasks.
- [x] **Email Notifications:** Automated email alerts for task creation.
- [x] **Analytics Dashboard:** Productivity statistics and insights.
</details>

<details>
<summary><b>📡 Event-Driven Architecture</b></summary>

- [x] **Apache Kafka:** Asynchronous event streaming for high performance.
- [x] **Audit Logging:** Track all critical user actions via Kafka consumers.
- [x] **Decoupled Notifications:** Email delivery handled by independent consumer groups.
</details>

---

## 🏗️ Architecture

TaskMaster follows a clear **Layered Architecture** promoting separation of concerns and maintainability.

```mermaid
graph TD
    Client[Client / Frontend] -->|HTTP Request| API[API Gateway / Load Balancer]
    API -->|REST| Controller[Controller Layer]
    
    subgraph "Application Core"
    Controller -->|DTO| Service[Service Layer]
    Service -->|Entities| Repo[Repository Layer]
    end
    
    subgraph "Infrastructure"
    Repo -->|JPA| DB[(PostgreSQL Database)]
    Service -->|Events| Kafka[(Apache Kafka)]
    Kafka -.->|Async Consumer| Service
    Service -->|Email| SMTP[SMTP Server]
    Service -->|IO| FileSys[File System]
    end
```

### Key Components:
1.  **Controller Layer (`com.example.taskmaster_backend.controller`):** Handles incoming REST requests, implementation of OpenAPI documentation, and basic input validation.
2.  **Service Layer (`com.example.taskmaster_backend.service`):** Contains business logic, transaction management, and coordinates between repositories and external services (Email, File Storage).
3.  **Repository Layer (`com.example.taskmaster_backend.repository`):** Abstracts data access using Spring Data JPA.
4.  **Security Component:** Intercepts requests to validate JWT tokens before they reach the controllers.

---

## 📂 Directory Structure

A quick look at how the project is organized:

```graphql
taskmaster-backend/
├── src/main/java/com/example/taskmaster_backend/
│   ├── config/          # ⚙️ App configurations (Security, Swagger, Cache)
│   ├── controller/      # 🎮 REST Controllers (API Endpoints)
│   ├── dto/             # 📦 Data Transfer Objects (Req/Res models)
│   ├── entity/          # 🗄️ JPA Entities (Database Tables)
│   ├── exception/       # ⚠️ Global Exception Handling
│   ├── repository/      # 💾 Data Access Interfaces
│   ├── service/         # 🧠 Business Logic & Service Implementations
│   └── util/            # 🛠️ Utilities (JWT, Validators)
├── src/main/resources/
│   ├── application.yaml # 📝 Main Configuration File
│   └── static/          # 📄 Static resources
├── uploads/             # 📁 Storage for uploaded files
├── Dockerfile           # 🐳 Docker build instructions
├── docker-compose.yaml  # 🐙 Container orchestration config
└── pom.xml              # 🐘 Maven dependencies
```

---

## 🚀 Getting Started

### Prerequisites
- **Docker** & **Docker Compose** (Recommended)
- **Java 21** (If running locally without Docker)
- **Maven**

### 1️⃣ Clone & Configure
```bash
git clone https://github.com/your-username/taskmaster-backend.git
cd taskmaster-backend
# Optional: Update .env or application.yaml with your credentials
```

### 2️⃣ Run with Docker (Recommended)
Launch the full stack (App + Postgres) with a single command:
```bash
docker-compose up --build
```
> The API will be available at: `http://localhost:8080/api`

### 3️⃣ Run Locally (Manual)
If you prefer running without Docker:
```bash
# Start your local PostgreSQL instance first!
./mvnw spring-boot:run
```

---

## 🔌 API Endpoints

Explore the full interactive documentation via Swagger UI:
👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

### Quick Reference:

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| **Auth** | | |
| `POST` | `/api/auth/register` | Register new user |
| `POST` | `/api/auth/login` | Login & get JWT |
| **Tasks** | | |
| `GET` | `/api/tasks` | Get all tasks (paginated) |
| `POST` | `/api/tasks` | Create new task |
| `GET` | `/api/tasks/{id}` | Get task details |
| `PUT` | `/api/tasks/{id}` | Update task |
| `DELETE` | `/api/tasks/{id}` | Delete task |
| `POST` | `/api/tasks/upload/{id}` | Upload attachment |

---

## 🛠️ Tech Stack

- **Core:** Java 21, Spring Boot 3.5.10
- **Database:** PostgreSQL 15
- **Messaging:** Apache Kafka (Event-Driven Architecture)
- **Security:** Spring Security, JJWT (JWT)
- **Documentation:** SpringDoc OpenAPI (Swagger)
- **DevOps:** Docker, Docker Compose
- **Utilities:** Lombok, Hibernate Validator, Bucket4j

---

