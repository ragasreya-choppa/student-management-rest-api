# Student Management REST API

A secure, cloud-deployed RESTful backend application built using Java 21, Spring Boot, and PostgreSQL for managing student records.

The application demonstrates layered architecture, REST API development, database integration, JWT-based authentication, role-based authorization, input validation, exception handling, and automated testing.

The application is containerized using Docker and Docker Compose and deployed to Microsoft Azure Container Apps with Azure Database for PostgreSQL. An automated CI/CD pipeline using GitHub Actions handles application builds, testing, Docker image publishing, cloud deployment, and post-deployment health verification.

> This README documents the `feature/cloud-deployment` branch.

## Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Application Architecture](#application-architecture)
- [Project Structure](#project-structure)
- [REST API Endpoints](#rest-api-endpoints)
- [Authentication & Authorization](#authentication--authorization)
- [Database Integration](#database-integration)
- [Environment Configuration & Spring Profiles](#environment-configuration--spring-profiles)
- [Getting Started — Local Development](#getting-started--local-development)
- [Docker & Docker Compose](#docker--docker-compose)
- [Automated Testing](#automated-testing)
- [Continuous Integration & Continuous Deployment (CI/CD)](#continuous-integration--continuous-deployment-cicd)
- [Azure Cloud Deployment](#azure-cloud-deployment)
- [Monitoring & Health Checks](#monitoring--health-checks)
- [Key Concepts Practiced](#key-concepts-practiced)
- [Future Improvements](#future-improvements)
- [Development History](#development-history)
- [Author](#author)

## Features

- **RESTful API:** Create, retrieve, update, and delete student records through REST endpoints.
- **Layered Architecture:** Separation of responsibilities across controller, service, and repository layers.
- **Database Integration:** PostgreSQL persistence using Spring Data JPA and Hibernate.
- **Authentication & Authorization:** Stateless JWT authentication, BCrypt password hashing, and role-based access control.
- **Input Validation:** Request validation using Jakarta Bean Validation.
- **Exception Handling:** Centralized exception handling and appropriate HTTP status codes.
- **Automated Testing:** Unit, controller, security, and PostgreSQL integration tests using JUnit, Mockito, and MockMvc.
- **Environment Configuration:** Separate local, production, and test profiles with externalized configuration and secrets.
- **Containerization:** Docker images and multi-container application setup using Docker Compose.
- **Continuous Integration & Deployment:** Automated builds, tests, image publishing, and cloud deployment using GitHub Actions.
- **Cloud Deployment:** Azure Container Apps and Azure Database for PostgreSQL.
- **Secure Deployment Authentication:** OIDC-based Azure authentication and resource-scoped role-based access control.
- **Health Monitoring:** Spring Boot Actuator, startup, liveness, and readiness probes, and automated post-deployment health verification.
- **Application Monitoring:** Azure Monitor metrics, application console logs, and system logs.
- **Automatic Scaling:** Scale-to-zero configuration for efficient resource utilization during idle periods.

## Technology Stack

| Category | Technologies |
| --- | --- |
| Programming Language | Java 21 |
| Backend Framework | Spring Boot 4.1.2, Spring Web MVC |
| Database | PostgreSQL 18 |
| ORM & Persistence | Spring Data JPA, Hibernate, JDBC |
| Security | Spring Security, JWT (JJWT 0.12.6), BCrypt |
| Validation | Jakarta Bean Validation |
| Testing | JUnit, Mockito, MockMvc, Spring Security Test |
| Build Tool | Maven, Maven Wrapper |
| Version Control | Git, GitHub |
| Containerization | Docker, Docker Compose, Docker Buildx |
| Container Registry | GitHub Container Registry (GHCR) |
| CI/CD | GitHub Actions |
| Cloud Platform | Microsoft Azure |
| Cloud Services | Azure Container Apps, Azure Database for PostgreSQL Flexible Server |
| Cloud Authentication | Microsoft Entra ID, OIDC, Azure RBAC |
| Monitoring | Spring Boot Actuator, SLF4J, Logback, Azure Monitor |
| Development Tools | IntelliJ IDEA, Postman, Azure CLI |

## Application Architecture

The application follows a layered architecture to separate HTTP request handling, business logic, security, and database operations.

```mermaid
flowchart TD
    A["API Client / Postman"] <-->|HTTP Request / Response| B["Spring Security"]

    subgraph APP["Spring Boot Application"]
        B["Spring Security<br/>JWT Authentication and Authorization"]
        B <--> C["Controller Layer"]
        C <--> D["Service Layer"]
        D <--> E["Repository Layer"]

        C --- F["Request Validation"]
        C --- G["Global Exception Handling"]
        B --- H["JWT Service and Authentication Filter"]
    end

    E <-->|Spring Data JPA / Hibernate| I[("PostgreSQL")]
```

### Layer Responsibilities

| Layer | Responsibilities |
| --- | --- |
| Controller Layer | Handles HTTP requests, exposes REST endpoints, validates incoming requests, and returns appropriate HTTP responses. |
| Service Layer | Implements business logic and coordinates student management operations. |
| Repository Layer | Performs database operations using Spring Data JPA and Hibernate. |
| Security Layer | Handles JWT authentication, token validation, BCrypt password verification, and role-based authorization. |
| Entity Layer | Maps Java entities to PostgreSQL database tables. |
| DTO Layer | Defines request and response structures for authentication operations. |
| Exception Handling | Handles application exceptions and returns appropriate HTTP error responses. |
| Database Layer | Stores student records and application user accounts in PostgreSQL. |

## Project Structure

```text
student-management-rest-api/
├── .github/
│   └── workflows/
│       └── ci.yaml
├── .mvn/
│   └── wrapper/
├── database/
│   └── init.sql
├── src/
│   ├── docs/
│   │   ├── ddl/
│   │   └── dml/
│   ├── main/
│   │   ├── java/com/example/springdemo/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   ├── service/
│   │   │   ├── practice/
│   │   │   ├── setup/
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   ├── SpringdemoApplication.java
│   │   │   ├── Student.java
│   │   │   └── StudentNotFoundException.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-local.properties
│   │       └── application-prod.properties
│   └── test/
│       ├── java/com/example/springdemo/
│       └── resources/
│           └── application-test.properties
├── .dockerignore
├── .env.example
├── .gitignore
├── Dockerfile
├── compose.yaml
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

### Package Responsibilities

| Package | Responsibility |
| --- | --- |
| config | Spring Security and application security configuration |
| controller | Student REST endpoints and authentication endpoints |
| dto | Authentication request and response objects |
| entity | Application user entity |
| repository | Database access using Spring Data JPA |
| security | JWT authentication filter and security exception handling |
| service | Business logic, JWT operations, and user authentication services |
| practice | Standalone examples for exploring security concepts |
| setup | Development user initialization code, currently inactive |

The base application package contains the Spring Boot entry point, Student entity, custom exception, and global exception handler.

### Configuration and Deployment Files

| File or Directory | Purpose |
| --- | --- |
| pom.xml | Maven dependencies and build configuration |
| mvnw / mvnw.cmd | Maven Wrapper scripts |
| database/init.sql | Shared database schema initialization |
| src/docs/ | Earlier database DDL and DML reference scripts |
| src/main/resources/ | Shared and environment-specific application configuration |
| src/test/ | Automated tests and test-specific configuration |
| Dockerfile | Spring Boot container image definition |
| compose.yaml | Multi-container application and PostgreSQL configuration |
| .dockerignore | Excludes unnecessary files from the Docker build context |
| .env.example | Environment variable configuration template |
| .gitignore | Excludes local configuration and generated files from version control |
| .github/workflows/ci.yaml | Automated CI/CD workflow |

## REST API Endpoints

| Method | Path | Access | Success |
| --- | --- | --- | --- |
| GET | `/students` | Public | `200 OK` with a list of students |
| GET | `/students/{id}` | Public | `200 OK` with one student |
| POST | `/students` | Admin bearer token | `201 Created` with the saved student |
| PUT | `/students/{id}` | Admin bearer token | `200 OK` with the updated student |
| DELETE | `/students/{id}` | Admin bearer token | `204 No Content` |
| POST | `/auth/login` | Public | `200 OK` with `accessToken`, `tokenType`, and `expiresIn` in seconds |
| GET | `/auth/me` | Authenticated bearer token | `200 OK` with `username`, `authenticated`, and `authorities` |

The create and update requests require nonblank `studentName` and `studentCourse` values of up to 100 characters each. Omit `studentId` when creating a student. Use the path ID for updates. Login requires a nonblank `username` and `password`. Failed authentication returns `401 Unauthorized`. An authenticated user without the admin role receives `403 Forbidden` on student writes.

## Authentication & Authorization

1. Send a username and password to `POST /auth/login`. Spring Security looks up the account in PostgreSQL and checks its BCrypt password hash.
2. Send the returned token in the `Authorization: Bearer <accessToken>` header on protected requests. Tokens expire after 15 minutes with the default configuration.
3. The filter checks the HS256 signature, issuer, audience, subject, and expiration, then reloads the account and its authorities from the database. The database role `ADMIN` becomes the Spring Security authority `ROLE_ADMIN`.

## Database Integration

The application uses PostgreSQL as its relational database, with Spring Data JPA and Hibernate for object-relational mapping and persistence operations.

### Database Schema

| Table | Purpose |
| --- | --- |
| `spring_students` | Stores student IDs, names, and course information. |
| `app_users` | Stores user IDs, unique usernames, BCrypt password hashes, roles, and account status. |

The application uses separate entities for student records and user accounts.

### Database Initialization

The database schema is defined in [`database/init.sql`](database/init.sql).

The schema includes:

- Primary keys with automatically generated identity values.
- Unique constraints for application usernames.
- Role constraints for USER and ADMIN accounts.
- Account status configuration.
- Required constraints for application user information.

Hibernate automatic schema generation is disabled using:

```properties
spring.jpa.hibernate.ddl-auto=none
```

Database schema initialization is managed separately from application startup.

### Database Environments

| Environment | Database | Initialization |
| --- | --- | --- |
| Local Development | `student_management_deployment` | Manual initialization using the SQL script |
| Docker Compose | `student_management_deployment` | Automatic initialization on an empty PostgreSQL data volume |
| Automated Testing | `student_management_test` | Schema initialization before integration testing |
| Azure Cloud | `student_management_deployment` | Manual initialization in Azure PostgreSQL |

### Database Security and Persistence

- Database credentials are supplied through external configuration.
- Application user passwords are stored as BCrypt hashes.
- Docker Compose uses a named volume for persistent database storage.
- Azure Database for PostgreSQL provides managed persistent storage.
- Cloud database communication uses TLS encryption.
- Application user accounts are provisioned separately from schema initialization.

## Environment Configuration & Spring Profiles

The application uses Spring profiles and externalized configuration to support different runtime environments without modifying application source code.

### Spring Profiles

| Profile | Purpose |
| --- | --- |
| local | Local development using PostgreSQL installed on the development machine |
| prod | Containerized execution and Azure cloud deployment |
| test | Isolated environment for automated integration testing |

### Configuration Files

| File | Purpose |
| --- | --- |
| application.properties | Shared application configuration |
| application-local.properties | Local development configuration |
| application-prod.properties | Production runtime configuration |
| application-test.properties | Automated test configuration under src/test/resources |
| .env.example | Environment variable configuration template |

### Environment Variables

| Variable | Purpose |
| --- | --- |
| SPRING_PROFILES_ACTIVE | Selects the active Spring profile |
| SERVER_PORT | Configures the application HTTP port |
| DB_URL | PostgreSQL JDBC connection URL |
| DB_USERNAME | Database username |
| DB_PASSWORD | Database password |
| JWT_SECRET | Base64-encoded JWT signing key |
| APP_CORS_ALLOWED_ORIGIN | Allowed browser client origin |
| COMPOSE_DB_PASSWORD | PostgreSQL password for Docker Compose |

Environment-specific configuration is supplied externally at runtime.

### Secrets Management

Real runtime credentials and signing keys are supplied externally. Disposable test credentials and test signing keys are used only for isolated testing and must not be reused in deployed environments.

- Local development uses externally supplied environment variables.
- Docker Compose supports configuration through a local `.env` file.
- GitHub Actions uses isolated test database credentials.
- Azure Container Apps stores database passwords and JWT signing keys as application secrets.
- GitHub Actions authenticates with Azure using OIDC rather than long-lived Azure client secrets.

Actual credentials and signing keys must never be committed to version control.

## Getting Started — Local Development

Follow the instructions below to run the Spring Boot application locally without Docker.

### Prerequisites

- JDK 21
- PostgreSQL 18
- Git
- OpenSSL
- Postman or another HTTP client (optional)

The repository includes a Maven Wrapper, so a separate Maven installation is not required.

### 1. Clone the Repository

```bash
git clone --branch feature/cloud-deployment https://github.com/ragasreya-choppa/student-management-rest-api.git

cd student-management-rest-api
```

### 2. Create and Initialize the Database

Ensure that the local PostgreSQL server is running and that the `postgres` role exists with permission to create databases and initialize the schema. The local and test profiles expect this role.

Create the application database:

```bash
createdb -h localhost -U postgres student_management_deployment
```

Initialize the database schema:

```bash
psql -h localhost -U postgres \
  -d student_management_deployment \
  -v ON_ERROR_STOP=1 \
  -f database/init.sql
```

This script creates the tables required for student records and application user accounts.

### 3. Provision a Local Administrator Account

Public read endpoints work without an application user account.

To test authentication and protected write operations, create a local administrator account with a BCrypt-hashed password.

Connect to PostgreSQL:

```bash
psql -h localhost -U postgres -d student_management_deployment
```

Run the following commands inside the PostgreSQL session:

```sql
CREATE EXTENSION IF NOT EXISTS pgcrypto;

\prompt 'Choose a local demo admin password: ' demo_password

INSERT INTO app_users (username, password_hash, role, enabled)
VALUES (
    'demo-admin',
    crypt(:'demo_password', gen_salt('bf', 10)),
    'ADMIN',
    true
);

\unset demo_password
\q
```

Run the account creation command only once for a given username. Use a disposable local development password, not a production credential. The `psql` `\prompt` command does not mask input. This example requires the `pgcrypto` extension and sufficient database permissions.

The application does not automatically provision administrator accounts.

### 4. Configure Environment Variables

The local Spring profile uses the following database configuration:

| Configuration | Value |
| --- | --- |
| Database Host | localhost |
| Database Port | 5432 |
| Database Name | student_management_deployment |
| Database Username | postgres |
| Application Port | 9090 |
| Spring Profile | local |

Set the required environment variables:

```bash
export SPRING_PROFILES_ACTIVE=local
export DB_PASSWORD='your_local_postgresql_password'
export JWT_SECRET="$(openssl rand -base64 32)"
```

The JWT signing key must remain consistent while existing tokens are in use. Generating a new key invalidates previously issued tokens.

Refer to `.env.example` for the environment configuration template.

Spring Boot does not automatically load `.env` files when running directly through Maven. Required environment variables must be supplied to the application process.

Never commit actual credentials or signing keys to version control.

### 5. Run the Application

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd` and the appropriate environment variable syntax for your shell.

The application runs at:

`http://localhost:9090`

### 6. Verify Application Health

```bash
curl http://localhost:9090/actuator/health/readiness
```

A healthy application returns HTTP 200 with an overall status of `UP`.

The local profile also exposes detailed health information for development and troubleshooting.

### 7. Test the REST API

Retrieve all student records:

```bash
curl http://localhost:9090/students
```

Authenticate using the local administrator account:

```http
POST http://localhost:9090/auth/login
Content-Type: application/json

{
    "username": "demo-admin",
    "password": "<your-local-demo-password>"
}
```

Copy the returned access token and use it to create a student record:

```http
POST http://localhost:9090/students
Content-Type: application/json
Authorization: Bearer <accessToken>

{
    "studentName": "Alex Morgan",
    "studentCourse": "Computer Science"
}
```

A successful creation request returns HTTP 201 Created.

Use the returned student ID to retrieve the newly created record.

To verify the authenticated user's identity and authorities, send a GET request to `/auth/me` with the same bearer token.

### 8. Stop the Application

Press `Ctrl+C` in the terminal running the Spring Boot application.

## Docker & Docker Compose

The application is containerized using Docker and Docker Compose, enabling a consistent and reproducible runtime environment for the Spring Boot backend and PostgreSQL database.

### Docker Compose Architecture

```mermaid
flowchart TD
    A["API Client / Postman"] -->|"localhost:8080"| B

    subgraph DC["Docker Compose Network"]
        B["Backend Container<br/>Spring Boot - Java 21"]
        C["Database Container<br/>PostgreSQL 18"]
        B <-->|"JDBC - database:5432"| C
    end

    C --- D[("Named Volume<br/>postgres-data")]
    E["database/init.sql"] -.->|Initial schema setup| C
```

### Containerization Features

- Lightweight Java 21 runtime image using Eclipse Temurin.
- Executable Spring Boot JAR packaged into a Docker image.
- Non-root application container for improved security.
- Multi-container orchestration using Docker Compose.
- Internal service-to-service communication through Docker networking.
- Persistent PostgreSQL storage using a Docker named volume.
- Automatic database schema initialization.
- Database health checks and health-based startup dependency.
- Externalized application configuration and credentials.
- Production Spring profile for containerized execution.

### Prerequisites

- Java 21
- Docker
- Docker Compose
- OpenSSL for generating a JWT signing key

### 1. Configure Environment Variables

Create a local `.env` file using the provided configuration template:

```bash
cp .env.example .env
```

Configure the following required variables in `.env`:

| Variable | Description |
| --- | --- |
| `COMPOSE_DB_PASSWORD` | PostgreSQL container password |
| `JWT_SECRET` | Base64-encoded JWT signing key |

Generate a signing key using:

```bash
openssl rand -base64 32
```

Use the generated value for `JWT_SECRET`.

Never commit actual passwords, signing keys, or `.env` files to version control.

### 2. Build the Application and Docker Image

```bash
./mvnw clean package -DskipTests

docker build -t student-management-api:1.0 .
```

This builds a local image for your machine’s architecture. The CI pipeline separately publishes a Linux AMD64 image to GHCR.

Tests are skipped during this local packaging step because integration tests require a separately configured test database. The CI/CD pipeline runs automated tests before publishing Docker images.

### 3. Start the Application

```bash
docker compose up -d
```

Docker Compose starts PostgreSQL, waits for its database health check to pass, and then starts the Spring Boot backend.

### 4. Access the Application

| Endpoint | URL |
| --- | --- |
| REST API | http://localhost:8080/students |
| Authentication | http://localhost:8080/auth/login |
| Application Health | http://localhost:8080/actuator/health |
| Liveness | http://localhost:8080/actuator/health/liveness |
| Readiness | http://localhost:8080/actuator/health/readiness |

Verify application readiness:

```bash
curl http://localhost:8080/actuator/health/readiness
```

Expected response:

```json
{"status":"UP"}
```

### 5. Database Initialization and Persistence

- Required database tables are automatically created using `database/init.sql` when PostgreSQL initializes an empty data volume.
- PostgreSQL data is stored in the `postgres-data` named volume.
- Database records are preserved when containers are removed and recreated without deleting the volume.
- The backend connects to PostgreSQL using the Compose service name `database`.
- PostgreSQL is not exposed directly to the host.
- Application user accounts must be provisioned separately with BCrypt-hashed passwords before using JWT authentication.

### 6. Provision a Docker Administrator (Optional)

Public read endpoints work without an account. To use protected write operations, connect to the Compose database:

```bash
docker compose exec database psql -U postgres -d student_management_deployment
```

Run the SQL and `psql` commands from [Provision a Local Administrator Account](#3-provision-a-local-administrator-account) inside this session. Use a disposable development password; the account is stored in the Compose database, not the host database. Authenticate at `http://localhost:8080/auth/login`.

### 7. Useful Docker Compose Commands

```bash
# View running services
docker compose ps

# View backend logs
docker compose logs -f backend

# View database logs
docker compose logs -f database

# Stop and remove containers while retaining database data
docker compose down
```

**Warning:** Running `docker compose down -v` removes the associated named volume and its database data.

## Automated Testing

The application includes automated tests covering controller behavior, business logic, security components, and PostgreSQL integration.

### Testing Strategy

| Test Category | Technologies | Coverage |
| --- | --- | --- |
| Unit Tests | JUnit, Mockito | Student service operations, repository interactions, and exception scenarios |
| Controller Tests | MockMvc, Mockito | REST endpoints, request validation, HTTP responses, and missing records |
| Security Tests | JUnit, Mockito, Spring Security Test | BCrypt password verification, user authentication, JWT generation and validation, and authentication filter behavior |
| Integration Tests | Spring Boot Test, MockMvc, PostgreSQL | Database persistence, application integration, request validation, and student CRUD operations |

### Test Environment

The integration tests use a dedicated Spring `test` profile configured in:

`src/test/resources/application-test.properties`

The test environment uses a separate PostgreSQL database named `student_management_test`.

This isolates automated testing from local development and cloud application data.

### 1. Run Tests Without a Database

The following unit, controller, and security tests can run without a PostgreSQL database:

```bash
./mvnw -Dtest=StudentControllerTest,StudentServiceTest,BCryptPasswordEncoderTest,CustomUserDetailsServiceTest,JwtServiceTest,JwtAuthenticationFilterTest test
```

### 2. Configure the Integration Test Database

Ensure that the local PostgreSQL server is running.

Create the dedicated test database:

```bash
createdb -h localhost -U postgres student_management_test
```

Initialize the database schema:

```bash
psql -h localhost -U postgres \
  -d student_management_test \
  -v ON_ERROR_STOP=1 \
  -f database/init.sql
```

Configure the database password:

```bash
export DB_PASSWORD='your_local_postgresql_password'
```

The integration tests use Spring Security Test to provide an authenticated administrator identity for protected student write operations. A manually provisioned administrator account is not required in the test database.

### 3. Run the Complete Test Suite

```bash
./mvnw clean test
```

To build the application and execute Maven verification:

```bash
./mvnw -B clean verify
```

### Test Results

The application successfully passed 50 automated tests during development and deployment verification.

### Automated Testing in CI/CD

The GitHub Actions workflow automatically:

1. Starts an isolated PostgreSQL 18 service container.
2. Initializes the test database schema using `database/init.sql`.
3. Builds the application and executes automated tests using Maven.
4. Builds and publishes the Docker image only after successful testing.
5. Triggers cloud deployment only after the build-and-test job succeeds.

The CI environment does not require production database credentials or production JWT signing keys.

### Deployment Verification

After cloud deployment, the CI/CD pipeline verifies the expected Azure Container Apps revision, the commit-specific Docker image, and the Spring Boot Actuator readiness endpoint.

Deployment health verification complements automated application testing but does not replace comprehensive end-to-end testing.

## Continuous Integration & Continuous Deployment (CI/CD)

The project implements an automated CI/CD pipeline using GitHub Actions to build, test, containerize, publish, and deploy the Spring Boot application to Microsoft Azure.

The workflow is defined in [`.github/workflows/ci.yaml`](.github/workflows/ci.yaml) and is triggered by pushes to the `feature/cloud-deployment` branch.

### CI/CD Architecture

```mermaid
flowchart TD
    A["Developer - Git Push"] --> B["GitHub Repository"]
    B --> C["GitHub Actions"]

    subgraph CI["Job 1 - Build and Test"]
        C --> D["Configure Java 21 and PostgreSQL"]
        D --> E["Maven Build and Automated Tests"]
        E --> F{"Tests Passed?"}
        F -->|No| G["Workflow Failed"]
        F -->|Yes| H["Build Docker Image"]
        H --> I["Publish Image to GHCR"]
    end

    subgraph CD["Job 2 - Deploy"]
        I --> J["Authenticate with Azure using OIDC"]
        J --> K["Deploy Commit-Specific Image"]
        K --> L["Verify Deployment Health"]
        L --> M{"Health Verification Passed?"}
        M -->|Yes| N["Deployment Successful"]
        M -->|No| O["Workflow Failed"]
    end
```

### Continuous Integration (CI)

The `build-and-test` job performs the following operations:

1. Checks out the application source code.
2. Configures Java 21 and Maven dependency caching.
3. Uses an isolated PostgreSQL 18 service container provisioned by GitHub Actions before job steps run.
4. Initializes the test database schema using `database/init.sql`.
5. Builds the application and executes automated tests using `./mvnw -B clean verify`.
6. Authenticates with GitHub Container Registry using the GitHub-provided `GITHUB_TOKEN`.
7. Configures Docker Buildx.
8. Builds a Linux AMD64 Docker image using the successfully tested executable JAR.
9. Publishes the Docker image to GitHub Container Registry.

Docker images are published only after the application build and automated tests succeed.

### Continuous Deployment (CD)

The `deploy` job executes only after the `build-and-test` job completes successfully.

The deployment process includes:

1. Authenticates with Microsoft Azure using OpenID Connect (OIDC).
2. Identifies the Docker image associated with the current Git commit.
3. Updates Azure Container Apps with the commit-specific Docker image.
4. Waits for the new application revision to become ready.
5. Verifies that the ready revision references the expected Docker image.
6. Checks the Spring Boot Actuator readiness endpoint.
7. Reports deployment success or failure based on health verification.

### Container Registry

Docker images are published to GitHub Container Registry (GHCR).

**Image repository:**

`ghcr.io/ragasreya-choppa/student-management-api`

Pull the latest published image:

```bash
docker pull ghcr.io/ragasreya-choppa/student-management-api:latest
```

### Image Tagging Strategy

| Tag | Purpose |
| --- | --- |
| `latest` | References the most recently published image. |
| `sha-<commit-sha>` | Identifies the source commit associated with the image build. |

Commit-specific image tags provide deployment traceability and support manual rollback to previously published application versions if those images are retained. Tags can be overwritten; image digests, rather than tags, are immutable identifiers.

The deployment job uses the commit-specific image tag rather than the `latest` tag.

### Secure Azure Authentication

The CI/CD pipeline uses OpenID Connect (OIDC) for authentication between GitHub Actions and Microsoft Azure.

The authentication configuration includes:

- Microsoft Entra ID application registration.
- Federated identity credentials associated with the deployment branch.
- Short-lived authentication tokens.
- Azure role-based access control (RBAC).
- Container Apps Contributor permissions scoped to the individual Azure Container App.
- No long-lived Azure client secrets stored in GitHub.

### GitHub Actions Configuration

The following repository variables are used for Azure authentication:

| Variable | Purpose |
| --- | --- |
| `AZURE_CLIENT_ID` | Microsoft Entra application client identifier |
| `AZURE_TENANT_ID` | Microsoft Entra tenant identifier |
| `AZURE_SUBSCRIPTION_ID` | Azure subscription identifier |

Production database credentials and JWT signing keys are managed separately through Azure Container Apps secrets.

### Deployment Reliability

The pipeline incorporates the following reliability practices:

- Automated testing before image publishing and deployment.
- Isolated PostgreSQL database for integration testing.
- Job dependencies to prevent deployment after CI failures.
- Workflow concurrency control to prevent overlapping deployment workflows.
- Commit-specific Docker image tagging.
- Automated application revision verification.
- Post-deployment readiness verification.
- Workflow failure reporting when deployment verification fails.

The workflow reports deployment verification failures but does not automatically roll back.

### CI/CD Workflow

View the workflow configuration and execution history:

- [GitHub Actions Workflow](.github/workflows/ci.yaml)
- [GitHub Actions Execution History](https://github.com/ragasreya-choppa/student-management-rest-api/actions)

## Azure Cloud Deployment

The Spring Boot application is deployed as a containerized backend service using Microsoft Azure Container Apps and Azure Database for PostgreSQL Flexible Server.

The cloud deployment integrates automated CI/CD, externalized configuration, secure deployment authentication, persistent database storage, health monitoring, and automatic scaling.

### Cloud Deployment Architecture

```mermaid
flowchart TD
    A["API Client / Postman"] <-->|HTTPS| B
    H["GitHub Actions"] -->|OIDC federation| J["Microsoft Entra ID"]
    H -->|Azure CLI with RBAC| K["Azure Resource Manager API"]
    I["GitHub Container Registry"] -->|Container image| C
    subgraph AZURE["Azure resources - Central US"]
        K -->|Update Container App revision| C["Spring Boot Container"]
        B["Azure Container Apps Ingress"] <-->|Port 8080| C
        D["Container Apps Secrets"] -.->|Runtime secrets| C
        E["Startup, Liveness and Readiness Probes"] -.-> C
        C <-->|JDBC over TLS| F[("Azure PostgreSQL Flexible Server")]
        C --> L["Container Apps console and system logs"]
        B --> G["Azure Monitor metrics"]
        C --> G
    end
```

### Azure Services

| Service | Purpose |
| --- | --- |
| Azure Resource Group | Logical organization of cloud resources |
| Azure Container Apps Environment | Managed environment for containerized applications |
| Azure Container Apps | Hosting and running the Spring Boot container |
| Azure Database for PostgreSQL Flexible Server | Managed relational database |
| Microsoft Entra ID | Identity management and federated deployment authentication |
| Azure RBAC | Resource-scoped deployment permissions |
| Azure Monitor | Infrastructure metrics and operational monitoring |
| Azure Cost Management | Cloud spending monitoring and budget notifications |

### Container App Configuration

| Configuration | Value |
| --- | --- |
| Cloud Region | Central US |
| Workload Profile | Consumption |
| Container CPU | 0.5 vCPU |
| Container Memory | 1 GiB |
| Minimum Replicas | 0 |
| Maximum Replicas | 1 |
| Scaling | HTTP-based scaling |
| Revision Mode | Single |
| Ingress | External HTTPS |
| Target Port | 8080 |
| Container Registry | GitHub Container Registry |
| Spring Profile | prod |

The application uses a scale-to-zero configuration to reduce compute resource consumption during idle periods. Incoming requests can trigger replica activation, which may introduce cold-start latency.

### Database Configuration

- Azure Database for PostgreSQL Flexible Server.
- PostgreSQL 18.
- Persistent relational storage for student records and application user accounts.
- Dedicated application database and database user.
- Encrypted JDBC connections using TLS.
- Database credentials managed through Azure Container Apps secrets.
- Database schema initialized separately from application startup.

### Deployment and Revision Management

Each successful CI/CD deployment updates Azure Container Apps with the Docker image associated with the corresponding Git commit.

Azure Container Apps manages application revisions and replica lifecycle. The deployment pipeline verifies that the expected revision is ready and that the application readiness endpoint responds successfully.

Previous revisions and retained commit-specific images support deployment traceability and manual recovery. Older revisions referencing mutable tags may not reproduce the original image.

### Cloud Security Practices

- HTTPS communication between API clients and the deployed application.
- JWT-based authentication and role-based authorization.
- Non-root application container.
- Externalized database credentials and JWT signing keys.
- Azure Container Apps secret references for sensitive environment variables.
- OIDC-based authentication between GitHub Actions and Azure.
- Resource-scoped Azure RBAC permissions.
- TLS-encrypted database communication.
- Restricted access to sensitive Spring Boot Actuator endpoints.

The deployment is designed as a learning and portfolio environment. The database currently permits connections from Azure services through its public firewall configuration. JDBC uses `sslmode=require` for encryption, not full server identity verification. Additional network isolation, certificate identity verification, and production hardening would be required for sensitive workloads. The cloud environment is a time-limited portfolio deployment; continuous availability is not guaranteed.

## Monitoring & Health Checks

The application integrates Spring Boot Actuator and Azure monitoring capabilities to support application health verification, infrastructure monitoring, and operational troubleshooting.

### Spring Boot Actuator

| Endpoint | Purpose | Access |
| --- | --- | --- |
| /actuator/health | Overall application health | Public |
| /actuator/health/liveness | Application liveness status | Public |
| /actuator/health/readiness | Application and database readiness | Public |
| /actuator/info | Application information | ADMIN |
| /actuator/metrics | Available application metrics | ADMIN |
| /actuator/metrics/{name} | Individual application metric | ADMIN |

Detailed health information is available in the local development environment and hidden in the production environment.

### Azure Container Apps Health Probes

| Probe | Configuration | Purpose |
| --- | --- | --- |
| Startup | TCP on port 8080 | Verifies that the application has started listening |
| Liveness | HTTP /actuator/health/liveness | Detects an unhealthy application that may require restarting |
| Readiness | HTTP /actuator/health/readiness | Determines whether the application is ready to receive traffic |

The readiness health group includes database connectivity. This allows database availability issues to affect application readiness without unnecessarily marking the application as non-live.

### Application Logging

The application uses Spring Boot's logging infrastructure with SLF4J and Logback.

- DEBUG-level application logging for local development.
- INFO-level application logging for production.
- Container console output accessible through Azure Container Apps.
- System logs available for infrastructure and container lifecycle troubleshooting.

### Azure Monitor Metrics

The following infrastructure metrics were explored through the Azure Portal:

| Metric | Purpose |
| --- | --- |
| CPU Usage | Monitor compute resource consumption |
| Memory Working Set Bytes | Monitor container memory consumption |
| Requests | Monitor incoming HTTP traffic |
| Replica Count | Observe application scaling behavior |
| Total Replica Restart Count | Identify unexpected container restarts |

Scale-to-zero behavior and replica activation were also observed through Azure Monitor.

### Viewing Cloud Logs

Application console logs:

```bash
az containerapp logs show \
  --name student-management-api \
  --resource-group student-management-rg \
  --type console \
  --tail 30
```

Infrastructure system logs:

```bash
az containerapp logs show \
  --name student-management-api \
  --resource-group student-management-rg \
  --type system \
  --tail 30
```

### Automated Deployment Health Verification

The GitHub Actions deployment job verifies:

1. The latest ready Azure Container Apps revision.
2. The expected commit-specific Docker image.
3. A successful HTTP response from the application readiness endpoint.

The workflow reports a failure if deployment health verification does not succeed within the configured retry process.

## Key Concepts Practiced

| Area | Hands-on concepts |
| --- | --- |
| Backend | OOP, dependency injection, REST CRUD, layered architecture, validation, DTOs, exception handling |
| Persistence | PostgreSQL, JPA, Hibernate, repository abstraction, schema initialization and constraints |
| Security | Spring Security, JWT, BCrypt, role-based authorization, CORS and externalized secrets |
| Testing | JUnit, Mockito, MockMvc, security and database integration tests, isolated test profile |
| Build and version control | Maven lifecycle, executable JARs, Git feature branches and GitHub |
| Containers | Dockerfile, non-root runtime, networking, Compose, persistent volumes and health checks |
| CI/CD | GitHub Actions, Buildx, GHCR, commit-specific tags, job dependencies and concurrency |
| Cloud | Azure Container Apps, managed PostgreSQL, Entra ID, OIDC, scoped RBAC, revisions, scaling and budgets |
| Operations | Actuator, health probes, console and system logs, Azure Monitor metrics and deployment troubleshooting |

## Future Improvements

- **Backend and API:** Student DTOs, pagination, sorting, filtering, search, JPA relationships, custom JPQL, consistent error responses and OpenAPI/Swagger UI.
- **Database:** Versioned migrations with Flyway or Liquibase, query optimization and indexing.
- **Testing and maintainability:** End-to-end JWT workflow tests, Testcontainers, JaCoCo, package organization and removal of unused development code.
- **Frontend:** React UI with authentication, protected API operations and role-based behavior.
- **AI:** Explore Spring AI and an LLM assistant for application questions and API errors.
- **Cloud:** Improve network isolation and TLS identity verification; explore alerts, staging, automated rollback and load testing.

These are proposed enhancements, not implemented features of this deployment branch.

## Development History

The application was developed incrementally using feature branches, automated tests and application verification.

| Phase | Development milestone |
| --- | --- |
| 1 | Spring Boot CRUD, PostgreSQL, JPA and Hibernate |
| 2 | Layered architecture, validation, exception handling and automated tests |
| 3 | Spring Security, BCrypt, database-backed authentication, JWT, role-based authorization and security tests |
| 4 | Java 21, executable JAR, Spring profiles, externalized configuration and Actuator |
| 5 | Docker, Docker Compose, persistent volumes and database health checks |
| 6 | GitHub Actions builds and tests, isolated PostgreSQL, Buildx and GHCR image publishing |
| 7 | Azure Container Apps and PostgreSQL deployment, secrets, HTTPS, probes and scale-to-zero |
| 8 | Automated deployment with OIDC, scoped RBAC and revision/readiness verification |
| 9 | Revision management, logs, infrastructure metrics and architecture documentation |

The `feature/cloud-deployment` branch represents the containerized and cloud-deployed version of the application.

## Author

**Raga Sreya** · Computer Science graduate and aspiring Java backend developer. [GitHub profile](https://github.com/ragasreya-choppa)
