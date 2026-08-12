# Elearning API

## Video endpoints

The video feature is available directly on port `8282` and through the BFF
gateway on port `8181`:

- `GET /api/v1/videos?page=0&size=10` lists non-deleted videos.
- `GET /api/v1/videos/{slug}` returns a non-deleted video by slug.

The existing BFF `/api/**` route forwards both endpoints to this service.

## Docker and GHCR

The application listens on port `8282`. It requires PostgreSQL and Keycloak; the supplied Compose files connect these services over the Docker network using their service names.

There is no Docker `HEALTHCHECK` for the API because this project does not currently expose a public Spring Boot Actuator health endpoint.

### Local build

```bash
docker build -t elearning-api:local .
```

### Local run

```bash
docker run --rm -p 8282:8282 --env-file .env elearning-api:local
```

For a complete local environment, create `.env` from `.env.example` and run:

```bash
cp .env.example .env
docker compose up --build -d
```

### Published images

Pull the latest image:

```bash
docker pull ghcr.io/stefen-ly/elearning-api:latest
```

Pull a specific version:

```bash
docker pull ghcr.io/stefen-ly/elearning-api:1.0.0
```

Run a published image:

```bash
docker run --rm \
  -p 8282:8282 \
  --env-file .env \
  ghcr.io/stefen-ly/elearning-api:1.0.0
```

Run the production-oriented Compose stack:

```bash
docker compose --env-file .env -f docker-compose.prod.yaml up -d
```

Set `GITHUB_OWNER`, `ELEARNING_API_VERSION`, `KEYCLOAK_PUBLIC_URL`, and all credential placeholders in `.env` before starting the production stack. Terminate HTTPS in a reverse proxy in front of Keycloak and the API on an internet-facing server.

For a private GHCR package, authenticate without placing the token in a file or command history:

```bash
echo "$GHCR_TOKEN" | docker login ghcr.io \
  -u "<github-username>" \
  --password-stdin
```

A token used only to pull a private package should have the minimum `read:packages` permission. GitHub Actions publishing uses its automatically provided `GITHUB_TOKEN`; no personal access token is required by the workflow.

### Release a version

```bash
git checkout main
git pull origin main
git tag v1.0.0
git push origin v1.0.0
```

Pushing `v1.0.0` generates:

- `ghcr.io/stefen-ly/elearning-api:1.0.0`
- `ghcr.io/stefen-ly/elearning-api:1.0`
- `ghcr.io/stefen-ly/elearning-api:latest`

The workflow publishes the image as `ghcr.io/stefen-ly/elearning-api`, independently of the GitHub repository name.
The published image targets `linux/amd64` hosts.
GitHub Actions builds the application JAR natively and packages it with `Dockerfile.ghcr`.
