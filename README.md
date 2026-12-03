# Automotora X

Aplicación de escritorio para una empresa de alquiler de autos: pantalla de carga, registro de clientes con validaciones, acceso de administración y pantallas de catálogo, mantenimiento y respaldo. Hecha en Java con Swing y MySQL.

Es mi primer proyecto grande: lo hice en julio de 2022, en 2.º de bachillerato, con 16 años.

> El proyecto se hizo para una automotora real. En esta versión pública el nombre y el logo del cliente se reemplazaron por "Automotora X".

| Pantalla de carga | Registro de clientes |
|---|---|
| ![Pantalla de carga](docs/captura-carga.png) | ![Registro de clientes](docs/captura-registro.png) |

## Versión 2 con Spring Boot

En [`v2-spring-boot/`](v2-spring-boot/) está la misma idea rehecha en 2026 como API REST con Spring Boot 4, JPA/Hibernate, Flyway, Spring Security y pruebas contra MySQL con Testcontainers. Se levanta con `docker compose up --build` y se prueba desde Swagger UI.

## Stack (v1)

| Capa | Tecnologías |
|---|---|
| Interfaz | Java Swing |
| Datos | JDBC con MySQL Connector/J 8 |
| Base de datos | MySQL 8 |
| Estructura | Paquetes Modelo, Vista y Controlador |

## Probarlo

Requisitos: Java 11 o superior y Docker (o un MySQL propio).

```bash
docker compose up -d     # MySQL con la base automotora, sus tablas y datos de ejemplo
./run.sh                 # compila y abre la aplicación (en Windows: run.bat)
```

También se puede importar en Eclipse como proyecto existente: el `.classpath` ya apunta al conector en `lib/`. La clase principal es `Vista.PantallaCarga`.

- **Registrar un cliente:** cédula de 8 dígitos, nombre, apellido, email y teléfono opcional, y después "Registrar". Queda guardado en la tabla `Cliente`.
- **Entrar como administrador:** usuario `admin`, "Confirmar" y contraseña `1234`. Para respaldo, `backup` con `5678`. Estas credenciales están escritas en el código, como en el proyecto original.

### Sin Docker

Creá la base con `db/schema.sql` en tu MySQL y, si tus datos de conexión son otros, configuralos con variables de entorno:

```bash
export AUTOMOTORA_DB_URL="jdbc:mysql://localhost:3306/automotora"
export AUTOMOTORA_DB_USER="root"
export AUTOMOTORA_DB_PASSWORD="tu-contraseña"
./run.sh
```

## Base de datos

El proyecto original no incluía el script de la base. `db/schema.sql` la reconstruye a partir de las consultas del código:

| Tabla | Columnas | Uso |
|---|---|---|
| `Cliente` | CI, Nombre, Apellido, Email, Telefono | Registro desde la pantalla de login |
| `Admin` | NombrePredeterminado, Contrasenia | Usuarios privilegiados |
| `autos` | matricula, modelo, color, año, costo, estado | Vehículos (alta, modificación, baja y búsqueda en `AutosC`) |

## Qué se ajustó en 2026 para que corra

El primer commit del repositorio es el código tal como estaba en 2022; solo se quitaron la contraseña local de MySQL y el nombre y el logo del cliente. El segundo commit agrega lo necesario para correrlo hoy y corrige los errores que impedían usarlo:

- La conexión toma los datos de variables de entorno en vez de tenerlos fijos en el código, y usa el driver actual (`com.mysql.cj.jdbc.Driver`).
- Al registrar un cliente se llamaba a `Integer.parseInt(null)`, que siempre fallaba antes de llegar a la base; además el mensaje de éxito se mostraba antes de guardar. Ahora el teléfono es opcional y el mensaje depende del resultado.
- El alta de autos tenía el `INSERT` sin `VALUES`, y la búsqueda consultaba una tabla `Vehiculo` que no existe.
- Las búsquedas armaban el SQL concatenando texto; ahora usan parámetros (`PreparedStatement`), lo que además evita inyección de SQL.
- Script de la base con datos de ejemplo, Docker Compose, scripts para compilar y correr, y capturas.

Autor: [Benjamín Chaín](https://benjamin-chain.github.io/)
