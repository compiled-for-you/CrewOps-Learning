# CrewOps Learning Lab

A deliberately small Java 17 modernization exercise:

- `crew-backend`: Spring Boot REST service; calls a simulated NS downstream API.
- `crew-bff`: Spring Boot REST service; calls `crew-backend`.
- `wiremock`: stubs the downstream NS API.
- `openshift/source`: illustrative OpenShift source manifests.
- `kubernetes/target`: starter Kubernetes manifests for the later Quarkus target.

This is a learning application, not a production template. It contains no real NS code, data, credentials, or endpoints.

## Architecture

Client -> Crew BFF (:8080) -> Crew Backend (:8081) -> WireMock (:8089)

Endpoints:

- `GET /api/crew/12345` on the BFF
- `GET /api/crew/12345` on the backend
- `GET /ns/crew/12345` on WireMock

## Prerequisites

- JDK 17
- Git
- Docker Desktop or another Docker-compatible runtime
- Maven (optional; Maven is used directly in the local instructions; Docker builds use Maven in a build stage)
- Later: `kubectl` and `kind`

## Run without containers

Terminal 1:
```bash
cd crew-backend
mvn spring-boot:run
```

Terminal 2:
```bash
docker run --rm -p 8089:8080 \
  -v "$PWD/wiremock/mappings:/home/wiremock/mappings" \
  wiremock/wiremock:3.9.1
```
Run the Docker command from the project root. On Windows PowerShell, use `${PWD}` for the volume path.

Terminal 3:
```bash
cd crew-bff
mvn spring-boot:run
```

The backend defaults to `http://localhost:8089`; the BFF defaults to `http://localhost:8081`.

Try:
```bash
curl http://localhost:8080/api/crew/12345
curl http://localhost:8081/api/crew/12345
curl http://localhost:8089/ns/crew/12345
```

## Run the Spring Boot source stack with Docker Compose

From the project root:
```bash
docker compose up --build
```
Then:
```bash
curl http://localhost:8080/api/crew/12345
```

Stop:
```bash
docker compose down
```

## Suggested Git exercise

1. Create a new empty GitHub repository named `CrewOps-Learning`.
2. From this folder:
   ```bash
   git init
   git add .
   git commit -m "Add Spring Boot source application"
   git branch -M main
   git remote add origin <your-new-repository-url>
   git push -u origin main
   ```
3. Fork that repository using GitHub's Fork action (if you want to practise the fork workflow). For a real enterprise repository, follow the organisation's prescribed workflow; forks may be disabled.
4. Clone your fork into a separate directory.
5. Add the original repository as `upstream`, create a migration branch, and work there.

Do not put company code, secrets, production payloads, or internal URLs in this public learning repository.

## Modernization exercise

The intended exercise is to migrate both services from Spring Boot to Quarkus while preserving these HTTP contracts:

- BFF: `GET /api/crew/{crewId}`
- Backend: `GET /api/crew/{crewId}`
- Downstream: `GET /ns/crew/{crewId}`

Suggested sequence:
1. Establish baseline responses and run tests.
2. Migrate `crew-backend` first.
3. Point it to WireMock and validate success/error handling.
4. Migrate `crew-bff`.
5. Build new container images.
6. Deploy the Quarkus images to a local Kubernetes cluster using `kubernetes/target`.
7. Compare behaviour with the Spring Boot baseline.

The target Kubernetes files are a starting point, not a finished production deployment. Update image names after building your images and review probes, resource requests, security context, ingress and secrets before use.

## OpenShift note

`openshift/source` contains illustrative Deployment, Service and Route resources for the Spring Boot source state. They help you read the source platform configuration. They do not create an OpenShift cluster. To actually apply Route resources you need an OpenShift cluster and `oc` CLI.

## Environment configuration

The services use environment variables for URLs:
- Backend: `DOWNSTREAM_BASE_URL`
- BFF: `CREW_BACKEND_BASE_URL`

Local defaults are provided in `application.properties`. For Kubernetes, supply these values through ConfigMaps or another approved configuration mechanism. Do not store real credentials in ConfigMaps or Git.


Project status: Baseline Spring Boot implementation.

Modernization in progress: Migrating Spring Boot services to Quarkus. Migration is currently in progress.