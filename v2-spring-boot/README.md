# Automotora X v2: Spring Boot

[![v2 Spring Boot](https://github.com/Benjamin-Chain/automotora-x-java/actions/workflows/v2-spring-boot.yml/badge.svg)](https://github.com/Benjamin-Chain/automotora-x-java/actions/workflows/v2-spring-boot.yml)

La misma automotora de la [v1 de 2022](../README.md), hecha de nuevo en 2026 como API REST con Spring Boot, JPA/Hibernate y MySQL. La v1 era una app de escritorio en Swing con JDBC escrito a mano. Esta versión pone el foco en el backend: capas, transacciones, concurrencia, seguridad y pruebas.

## Stack

| Capa | Tecnologías |
|---|---|
| API | Java 21, Spring Boot 4.2, Spring MVC, Bean Validation |
| Datos | Spring Data JPA con Hibernate 7, MySQL 8.4, migraciones con Flyway |
| Seguridad | Spring Security con HTTP Basic y contraseñas en BCrypt |
| Documentación | OpenAPI con Swagger UI (springdoc) |
| Pruebas | JUnit 5, Testcontainers (MySQL real en Docker) y H2 |
| Entrega | Docker, Docker Compose y GitHub Actions |

## Probarlo

Con Docker:

```bash
cd v2-spring-boot
docker compose up --build
```

Abrí http://localhost:8080, que lleva a Swagger UI: ahí se prueban todas las rutas. Para las de administración, tocá **Authorize** y entrá con `admin` / `demo1234`.

Sin Docker, con Java 21 (base H2 en memoria con los mismos datos de ejemplo):

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

Pruebas (las de punta a punta necesitan Docker para el MySQL de Testcontainers):

```bash
./mvnw verify
```

## API

| Ruta | Acceso | Qué hace |
|---|---|---|
| `GET /api/autos?estado=` | Pública | Catálogo, filtrable por estado |
| `GET /api/autos/{id}` | Pública | Un auto |
| `POST /api/clientes` | Pública | Registro de cliente, con validación de la cédula uruguaya |
| `POST /api/alquileres` | Pública | Alquila un auto disponible por una cantidad de días |
| `POST`, `PUT`, `DELETE /api/autos` | Admin | Alta, modificación y baja de autos |
| `PATCH /api/autos/{id}/estado` | Admin | Mantenimiento y vuelta a disponible |
| `GET`, `PUT`, `DELETE /api/clientes/{cedula}` | Admin | Consulta y gestión de clientes |
| `GET /api/alquileres?estado=` | Admin | Alquileres activos o finalizados |
| `POST /api/alquileres/{id}/devolucion` | Admin | Registra la devolución y libera el auto |

Los errores salen en formato Problem Details (RFC 9457), con mensajes en español. Los de validación indican cada campo:

```json
{
  "status": 400,
  "title": "Datos inválidos",
  "detail": "Revisá los campos marcados.",
  "errores": { "cedula": "no es una cédula uruguaya válida", "email": "no es un email válido" }
}
```

## Decisiones

- **Alquileres simultáneos.** Alquilar bloquea la fila del auto (`SELECT … FOR UPDATE`) antes de mirar su estado. Si dos personas piden el mismo auto a la vez, la segunda espera, lo encuentra alquilado y recibe 409. `ConcurrenciaTest` lo comprueba con dos pedidos al mismo tiempo contra MySQL.
- **Ediciones simultáneas.** Autos y alquileres tienen `@Version` (bloqueo optimista): si dos administradores cambian lo mismo, el segundo recibe 409 en vez de pisar el cambio del primero.
- **Transacciones.** Alquilar y devolver cambian el auto y el alquiler en la misma transacción: si algo falla, no queda ninguno a medias.
- **Esquema versionado.** Flyway crea las tablas y carga los datos de ejemplo. Hibernate solo valida que las entidades coincidan con la base (`ddl-auto: validate`).
- **Paquetes por funcionalidad** (`auto`, `cliente`, `alquiler`): cada uno tiene su entidad, repositorio, servicio, controlador y DTOs como records.

## De la v1 a la v2

| | v1 (2022) | v2 (2026) |
|---|---|---|
| Interfaz | Ventanas Swing | API REST con Swagger UI |
| Acceso a datos | JDBC con SQL a mano | JPA/Hibernate con Spring Data |
| Esquema | Script manual | Migraciones con Flyway |
| Contraseñas | Escritas en el código | En la base, con hash BCrypt |
| Validaciones | Un `if` por pantalla | Bean Validation y dígito verificador de la cédula |
| Concurrencia | Sin control | Bloqueo pesimista y optimista |
| Pruebas | Ninguna | De punta a punta contra MySQL, en cada push |

Autor: [Benjamín Chaín](https://benjamin-chain.github.io/)
