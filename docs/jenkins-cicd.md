# Jenkins CI/CD — product-catalog-api

Pipeline and deployment guide for [product-catalog-api](https://github.com/Hrushikesh-2101/product-catalog-api).

## Overview

| Component | Location | Purpose |
|-----------|----------|---------|
| Pipeline | `Jenkinsfile` (repo root) | Checkout, build, test, package, archive JAR, optional Docker deploy |
| Jenkins (local) | `jenkins/docker-compose.yml` | Jenkins LTS on **http://localhost:8080** |
| Deploy stack | `docker-compose.deploy.yml` | PostgreSQL + API on **http://localhost:8082** |
| CI tests | `src/test/resources/application.properties` | H2 in-memory (no PostgreSQL for `mvn test`) |

### Pipeline stages

```mermaid
flowchart LR
    A[Checkout] --> B[Build and Test]
    B --> C[Package]
    C --> D[Archive JAR]
    D --> E{DEPLOY=true?}
    E -->|Yes| F[Docker Deploy]
    E -->|No| G[Done]
    F --> G
```

Artifact: `target/product-catalog-api-0.0.1-SNAPSHOT.jar`

---

## GitHub repository

| Item | Value |
|------|--------|
| Owner | [Hrushikesh-2101](https://github.com/Hrushikesh-2101) |
| Repository | `product-catalog-api` |
| Clone URL | `https://github.com/Hrushikesh-2101/product-catalog-api.git` |
| Default branch | `main` |

### Publish to GitHub (one-time)

Local git is ready (`main` branch, commit `780e48b`). The remote repo does not exist yet.

**Option A — script (recommended)**

```powershell
# 1. Install CLI (approve UAC if prompted)
winget install GitHub.cli

# 2. Sign in (browser opens)
gh auth login

# 3. Create repo + push
cd c:\Development-Workspace\POC\Backend\17
.\scripts\publish-to-github.ps1
```

**Option B — Cursor / VS Code**

1. **Source Control** → **Publish Branch** (sign in to GitHub when prompted).
2. Repository name: `product-catalog-api`
3. Owner: `Hrushikesh-2101`

**Option C — manual**

[Create repository](https://github.com/new) (name: `product-catalog-api`, no README), then:

```powershell
cd c:\Development-Workspace\POC\Backend\17
git push -u origin main
```

---

## Jenkins setup

### 1. Start Jenkins

```powershell
cd jenkins
docker compose up -d
```

Initial password:

```powershell
docker exec jenkins-local cat /var/jenkins_home/secrets/initialAdminPassword
```

### 2. Create pipeline job

| Setting | Value |
|---------|--------|
| Job name | `product-catalog-api-pipeline` |
| Type | Pipeline |
| SCM | Git |
| Repository URL | `https://github.com/Hrushikesh-2101/product-catalog-api.git` |
| Credentials | GitHub PAT (private) or none (public) |
| Branch | `*/main` |
| Script Path | `Jenkinsfile` |

Enable **DEPLOY** build parameter when running to start Docker deploy.

### 3. GitHub webhook (optional)

In the repo: **Settings → Webhooks → Add webhook**

- Payload URL: `http://<jenkins-host>:8080/github-webhook/`
- Events: Push

Requires Jenkins **GitHub plugin** and a reachable Jenkins URL.

---

## Local commands

```powershell
# From repository root
.\mvnw.cmd clean verify
.\mvnw.cmd -DskipTests package
docker compose -f docker-compose.deploy.yml up -d --build
```

---

## Troubleshooting

| Issue | Solution |
|-------|----------|
| `No compiler` / JRE only | Install **JDK 17**; set `JAVA_HOME` |
| Tests need PostgreSQL | Use H2 config under `src/test/resources/` |
| Jenkins cannot clone | Add Git credentials or make repo public |
| `pom.xml` not found | **Script Path** must be `Jenkinsfile` at repo root |

---

## File reference

```
product-catalog-api/
├── Jenkinsfile
├── Dockerfile
├── docker-compose.deploy.yml
├── pom.xml
├── README.md
├── docs/jenkins-cicd.md
├── jenkins/docker-compose.yml
└── src/
```
