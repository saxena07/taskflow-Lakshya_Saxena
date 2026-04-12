<h1>TaskFlow Application</h1>

<h2>1. Overview</h2>
TaskFlow is a backend-driven task management system that allows users to manage projects and collaborate through task assignments. Users can register, authenticate securely, create projects, and manage tasks with priorities, statuses, and deadlines.
<h4>Tech Stack</h4>
Backend: Java 21, Spring Boot <br>
Frameworks & Libraries: Spring Web, Spring Data JPA, Spring Security <br>
Authentication: JWT (JSON Web Tokens) <br>
Database: PostgreSQL <br>
Database Migrations: Flyway <br>
Build Tool: Maven <br>
Containerization: Docker & Docker Compose <br>
Utilities: Lombok, Validation API <br>

<h4>Key Features</h4>
User registration & login with JWT-based authentication <br>
Project creation and ownership management <br>
Filter tasks by status and assignee <br>
Secure REST APIs with stateless authentication <br>
Automated database setup using Flyway migrations <br>
One-command setup using Docker <br>

<h2>2. Architecture Decisions</h2>

<img width="1238" height="808" alt="image" src="https://github.com/user-attachments/assets/1bbd324d-fb4f-4e13-93f7-cac5af1530fd" />


* Used **Flyway** for database migrations in Spring Boot, which is conceptually equivalent to tools like `golang-migrate`, `goose`, or `dbmate` in Go—ensuring version-controlled and repeatable schema changes.
* Chose **Log4j2** for logging, aligning with structured logging approaches similar to `slog`, `zap`, or `logrus` in Go, enabling better observability and debugging.
* Introduced **utility classes** for common reusable logic (e.g., password handling, date-time utilities) to reduce duplication and improve code maintainability, at the cost of careful static usage management.
* Stored `created_at` and `updated_at` as **epoch seconds (BIGINT)** for consistency and timezone-agnostic handling, trading off direct SQL readability compared to timestamp types.
* Layered architecture (Controller → Service → RepoService -> Repository). Separated Service and RepoService layers to decouple business logic from data access abstraction, improving maintainability and testability at the cost of slight additional complexity.

<h2>3. Running Locally</h2>

```bash
git clone https://github.com/saxena07/taskflow-Lakshya_Saxena.git
cd taskflow-Lakshya_Saxena
cp .env.example .env
docker compose up --build
```

<h2>4. Running Migrations</h2>

I started working on springboot 4.0.5 version due to which flyway migrations aren't starting on their own. We have to run a command to run it.
Right now, schema creation part is handled by Hibernate. And Flyway cannot work when Hibernate schema creation is active.
```bash
cd taskflow-Lakshya_Saxena
docker exec -i taskflow-postgres psql -U postgres -d taskflowDB < db-init/seed_data.sql
```

<h2>5. Test Credentials</h2>

```bash
email : testuser2@example.com
password : password
```
<h2>6. API Reference</h2>

https://github.com/saxena07/taskflow-Lakshya_Saxena/blob/main/TaskFlow.postman_collection.json <hr>

<h2>7. What You'd Do With More Time</h2>

1. Considered implementing a more detailed LLD using design patterns like **Factory Pattern** for task creation and **State Pattern** for task status transitions. Currently, tasks can move between any states, but in a real-world system, transitions should be controlled.

2. With more time, I would have aligned the Spring Boot version for seamless **Flyway integration**, ensuring schema migrations run reliably alongside application startup.

3. The system can be evolved into a **microservices architecture**, separating concerns such as authentication (user-service), API gateway, and task management service. JWT-based authentication can be extended across services for stateless and secure communication with role-based access control.

4. As the application scales, **asynchronous processing** can be introduced to offload heavy operations to worker threads, freeing up servlet threads to handle incoming requests efficiently.

5. For performance optimization under high load, **parallel processing and multithreading** can be leveraged to utilize multi-core CPUs and reduce response times for compute-intensive tasks.

6. Given more time, I would explore implementing the same system in **Go**, leveraging its concurrency model and ecosystem, as it aligns well with the problem space and preferred stack.


