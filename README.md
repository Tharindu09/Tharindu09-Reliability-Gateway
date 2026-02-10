# Resilient API Gateway and Traffic Control System

Spring Cloud Gateway with Resilience4j, Prometheus, Grafana, and k6 to improve reliability under variable traffic loads. This gateway routes to two local services running at `localhost:5000` and `localhost:5001`.

## Features

- Centralized routing with authentication and rate limiting
- Circuit breakers, timeouts, and retry policies for downstream isolation
- Prometheus metrics for request rate, latency, and error ratios
- Grafana dashboard for system health and traffic behavior
- k6 load testing for high-traffic and failure scenarios

## Prerequisites

- Java 17
- Maven 3.9+
- Docker + Docker Compose

## Project Structure

- `src/main/resources/application.yml`: gateway routes and resiliency config
- `src/main/java/com/example/apigateway/filter`: auth + rate limiting filters
- `src/main/java/com/example/apigateway/web/FallbackController.java`: fallback endpoints
- `docker-compose.yml`: Prometheus, Grafana, k6
- `prometheus/prometheus.yml`: scrape config
- `grafana/`: provisioning + dashboard
- `k6/traffic-test.js`: load script

## Run the Gateway

```bash
mvn spring-boot:run
```

Gateway listens on `http://localhost:8080`.

## Authentication

Requests require an `Authorization` header.

- Default token: `Bearer dev-token`
- Configure in `src/main/resources/application.yml` under `gateway.auth.token`

Example:

```bash
curl -H "Authorization: Bearer dev-token" http://localhost:8080/service-a/
```

## Routes

- `http://localhost:8080/service-a/**` -> `http://localhost:5000/**`
- `http://localhost:8080/service-b/**` -> `http://localhost:5001/**`

## Metrics

Prometheus scrapes the gateway at:

- `http://localhost:8080/actuator/prometheus`

Start observability stack:

```bash
docker compose up -d prometheus grafana
```

Grafana:

- URL: `http://localhost:3000`
- User/Pass: `admin` / `admin`

Dashboard is provisioned automatically as **API Gateway Overview**.

## Load Testing (k6)

Run the k6 test against the gateway:

```bash
docker compose up k6
```

Optional overrides:

```bash
docker compose run --rm -e K6_TARGET=http://host.docker.internal:8080 -e K6_AUTH_TOKEN="Bearer dev-token" k6
```

## Configuration Notes

- Rate limiting defaults to 50 req/sec (configurable in `application.yml`).
- Circuit breakers and timeouts are configured per route.
- Fallback endpoints:
  - `GET /fallback/service-a`
  - `GET /fallback/service-b`

## Troubleshooting

- If Prometheus or Grafana cannot reach the gateway, ensure the gateway is running on port 8080.
- If auth is failing, verify the exact `Authorization` header value.

## License

MIT (or update as needed).