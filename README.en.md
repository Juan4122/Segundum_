# Segundum

[Español](README.md) · Java 11 · Spring Boot · Jersey · RabbitMQ · Docker Compose

A second-hand marketplace backend. The purchase service looks up users and products over REST, records transactions in MongoDB and publishes purchase events. Subscribers can update their local records without additional calls from the client.

## Architecture

```mermaid
flowchart TD
    G[Zuul · JWT] --> U[Usuarios]
    G --> P[Productos]
    G --> C[Compraventas]
    C -->|REST| U
    C -->|REST| P
    U --> M[(MySQL)]
    P --> M
    C --> D[(MongoDB)]
    U -->|bus.usuarios.*| R[RabbitMQ]
    C -->|bus.compraventas.*| R
    R --> P
    R --> U
```

| Module | Responsibility |
| --- | --- |
| `pasarela` | Zuul routing, JWT authentication and GitHub OAuth2 |
| `micro-usuarios` | Registration, login and transaction counters with Jersey, Jetty and JPA |
| `productos-spring` | Catalog, XML category import and pickup locations with Spring Boot |
| `microservicio-compraventa` | Transactions, purchase history and Retrofit clients |

Users and Products use separate schemas on one MySQL instance. The RabbitMQ topic exchange `bus` routes user lifecycle events to Products and `bus.compraventas.compraventa-creada` to Users and Products.

## Local demo on Windows

Open PowerShell in the project root. Use Docker Desktop with Linux containers, Compose v2 and a free port 8080. Docker builds the services with Maven and Java 11.

```powershell
.\scripts\init.ps1
docker compose config --quiet
docker compose up -d --build
docker compose ps
```

Run `init.ps1` only once. Keep the generated `.env` private and preserve its values while reusing the database volumes. Only the gateway is published at `http://127.0.0.1:8080`. Wait for startup and check `docker compose logs --tail 40` if needed.

The smoke test creates a new fictional account, logs in and checks Users and Products. The last command stops the stack and keeps the volumes.

```powershell
.\scripts\smoke.ps1
docker compose down
```

## API

Register with `POST /usuarios/create`. Send JSON fields `email` and `clave` to `POST /auth/login`, then use `Authorization: Bearer <JWT>` for protected endpoints. See [smoke.ps1](scripts/smoke.ps1) for example requests.

- `GET /productos` lists products.
- `GET /compraventas/compras/{idComprador}` lists purchases.
- `GET /compraventas/ventas/{idVendedor}` lists sales.

Optional GitHub OAuth2 requires `GITHUB_CLIENT_ID` and `GITHUB_CLIENT_SECRET` in `.env`, the callback `http://127.0.0.1:8080/login/oauth2/code/github` and an account linked to the GitHub login. Recreate the gateway after changing credentials.

## Tests and limitations

Run `mvn -f micro-usuarios/pom.xml test` with Maven and JDK 11 for password handling and JSON response tests. The smoke test does not cover purchases or event delivery.

Academic project by Juan Anca. Use fictional data and fresh accounts. This version uses bcrypt and does not migrate legacy plaintext passwords. Before public deployment, review resource ownership checks, GitHub identity linking, database privileges and dependency updates.
