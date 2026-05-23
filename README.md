# product-catalog-api

Spring Boot 3 REST API for managing a product catalog (CRUD, filtering, PostgreSQL, sample seed data).

**Repository:** [github.com/Hrushikesh-2101/product-catalog-api](https://github.com/Hrushikesh-2101/product-catalog-api)

## Tech stack

- Java 17 · Spring Boot 3.5 · Spring Data JPA
- PostgreSQL (runtime) · H2 (tests)
- Jenkins CI/CD · Docker

## Project layout

```
product-catalog-api/
├── Jenkinsfile                 # Jenkins pipeline (CI/CD)
├── Dockerfile
├── docker-compose.deploy.yml   # API + PostgreSQL for deploy
├── jenkins/docker-compose.yml  # Local Jenkins on :8080
├── docs/jenkins-cicd.md        # Pipeline setup guide
├── pom.xml
└── src/
    ├── main/java/com/example/demo/
    └── test/
```

## Quick start (local)

**Prerequisites:** JDK 17, PostgreSQL on `localhost:5432` (user/password `postgres`).

```powershell
.\mvnw.cmd spring-boot:run
```

API: **http://localhost:8082**

## CI/CD

See [docs/jenkins-cicd.md](docs/jenkins-cicd.md).

| Step | Command |
|------|---------|
| Run tests | `.\mvnw.cmd clean verify` |
| Start Jenkins | `cd jenkins` → `docker compose up -d` |
| Deploy stack | `docker compose -f docker-compose.deploy.yml up -d --build` |

**Jenkins job:** Pipeline from SCM → `Jenkinsfile` at repository root.

## Author

[Hrushikesh-2101](https://github.com/Hrushikesh-2101)
