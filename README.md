# Segundum

[English](README.en.md) · Java 11 · Spring Boot · Jersey · RabbitMQ · Docker Compose

Backend de compraventa de segunda mano. Cada servicio gestiona sus propios datos. Cuando se registra una compraventa, el servicio consulta usuarios y productos por REST y publica un evento en RabbitMQ. Los consumidores pueden actualizar sus datos sin que el cliente tenga que llamar a cada servicio.

## Arquitectura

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

| Módulo | Responsabilidad |
| --- | --- |
| `pasarela` | Enruta las peticiones con Zuul y gestiona el acceso mediante JWT y OAuth2 de GitHub. |
| `micro-usuarios` | Registro, autenticación y contadores de compras y ventas con Jersey, Jetty y JPA. |
| `productos-spring` | Catálogo, categorías importadas desde XML y lugares de recogida con Spring Boot y MySQL. |
| `microservicio-compraventa` | Operaciones e historial en MongoDB. Consulta los otros servicios con Retrofit. |

Usuarios y Productos comparten una instancia de MySQL con esquemas separados. El intercambio de tipo topic `bus` distribuye eventos de alta, cambio y baja de usuarios a Productos. Compraventas publica `bus.compraventas.compraventa-creada` para Usuarios y Productos.

## Demo local en Windows

Abre PowerShell en la raíz del proyecto con Docker Desktop en modo de contenedores Linux y Compose v2. Deja libre el puerto 8080. Docker compila los módulos con Maven y Java 11.

```powershell
.\scripts\init.ps1
docker compose config --quiet
docker compose up -d --build
docker compose ps
```

Ejecuta `init.ps1` solo la primera vez. Genera un archivo local `.env` y evita sobrescribirlo. Conserva sus valores mientras uses los mismos volúmenes. La pasarela escucha en `http://127.0.0.1:8080`. Los demás servicios quedan dentro de la red de Compose.

Espera a que arranquen las aplicaciones. Consulta `docker compose logs --tail 40` si hay errores. La prueba crea un usuario ficticio distinto en cada ejecución, inicia sesión y comprueba Usuarios y Productos. La última orden detiene la demo y conserva los datos.

```powershell
.\scripts\smoke.ps1
docker compose down
```

## API

| Método | Ruta | Función |
| --- | --- | --- |
| POST | `/usuarios/create` | Crear una cuenta de prueba |
| POST | `/auth/login` | Enviar `email` y `clave` en JSON y recibir un JWT |
| GET | `/productos` | Consultar el catálogo |
| GET | `/compraventas/compras/{idComprador}` | Consultar compras |
| GET | `/compraventas/ventas/{idVendedor}` | Consultar ventas |

Para las rutas protegidas envía `Authorization: Bearer <JWT>`. El script [smoke.ps1](scripts/smoke.ps1) incluye ejemplos. El flujo de correo y contraseña funciona independientemente de las credenciales de GitHub. Para probar OAuth2, configura tu aplicación con la URL de retorno `http://127.0.0.1:8080/login/oauth2/code/github`, rellena `GITHUB_CLIENT_ID` y `GITHUB_CLIENT_SECRET` en `.env` y recrea la pasarela. El usuario debe tener asociado su identificador de GitHub.

## Pruebas y alcance

Con Maven y JDK 11, ejecuta `mvn -f micro-usuarios/pom.xml test` para comprobar el tratamiento de claves y la respuesta JSON. El script de demostración no cubre el ciclo de compraventa ni la entrega de eventos.

Proyecto académico de Juan Anca. Esta versión usa bcrypt y requiere cuentas nuevas para la demo. Las contraseñas antiguas en texto claro no se migran. Usa solo datos ficticios. Antes de un despliegue público quedan pendientes la autorización por propietario, la verificación del vínculo con GitHub, la separación de permisos en MySQL y la actualización de dependencias.
