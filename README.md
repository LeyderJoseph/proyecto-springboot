# LogiTrack API

LogiTrack es una API REST para administrar inventario de calzado en varias bodegas. Permite registrar productos y categorías, asignar empleados a una bodega, controlar existencias, registrar entradas, salidas y traslados, consultar reportes y conservar una auditoría de las operaciones.

Está construida con Java 17, Spring Boot, Spring Security, JWT, JPA/Hibernate y MySQL. Incluye documentación interactiva con Swagger/OpenAPI.

## Características

- Autenticación JWT con roles `ADMIN` y `EMPLEADO`.
- Gestión de bodegas, categorías, productos y usuarios.
- Inventario por producto y bodega.
- Entradas, salidas y traslados con validación de stock.
- Auditoría, reportes y respuestas de error en español.

## Arquitectura

```text
Cliente web / Swagger / Postman
            |
            v
Controllers -> Services -> Repositories -> MySQL
                  |
                  +-> Seguridad JWT y auditoría
```

La aplicación separa HTTP, reglas de negocio y persistencia. El detalle se encuentra en [DOCUMENTACION.md](DOCUMENTACION.md).

## Requisitos

- JDK 17 o superior.
- MySQL 8 o superior.
- IntelliJ IDEA o una terminal de Windows.

## Instalación y ejecución local

1. Crea la base de datos:

   ```sql
   CREATE DATABASE logitrack_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. En IntelliJ, abre **Run > Edit Configurations > Environment variables** y agrega:

   ```text
   DB_HOST=localhost
   DB_PORT=3306
   DB_NAME=logitrack_db
   DB_USER=root
   DB_PASSWORD=TU_CONTRASENA_MYSQL
   JWT_SECRET=CLAVE_BASE64_SEGURA_DE_AL_MENOS_32_BYTES
   ```

3. Ejecuta `ProyectoSpringbootApplication`, o desde PowerShell:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

4. Abre Swagger: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html).

Hibernate crea o ajusta las tablas al iniciar. Nunca subas contraseñas, tokens ni archivos `.env` a GitHub.

## Ejemplos de endpoints

### Inicio de sesión

```http
POST /auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "Admin123*"
}
```

Las rutas protegidas usan el encabezado `Authorization: Bearer TU_TOKEN`.

### Crear una categoría (ADMIN)

```http
POST /api/categorias
Authorization: Bearer TU_TOKEN
Content-Type: application/json

{ "nombre": "Running" }
```

### Registrar una entrada

```http
POST /api/inventarios/movimientos
Authorization: Bearer TU_TOKEN
Content-Type: application/json

{
  "tipo": "ENTRADA",
  "productoId": 1,
  "bodegaDestinoId": 1,
  "cantidad": 10,
  "observacion": "Recepción de mercancía"
}
```

### Consultar reporte de stock bajo (ADMIN)

```http
GET /api/reportes/stock-bajo?limite=10
Authorization: Bearer TU_TOKEN
```

## Rutas principales

| Recurso | Rutas | Acceso |
| --- | --- | --- |
| Autenticación | `POST /auth/register`, `POST /auth/login` | Público |
| Usuarios | `/api/usuarios` | ADMIN |
| Catálogo | `/api/bodegas`, `/api/categorias`, `/api/productos` | Autenticado; cambios ADMIN |
| Inventario | `/api/inventarios`, `/api/inventarios/movimientos` | ADMIN y EMPLEADO según su bodega |
| Auditoría | `GET /api/auditorias` | ADMIN |
| Reportes | `/api/reportes/*` | ADMIN |

## Capturas de pruebas

Swagger documenta y permite probar los endpoints protegidos con **Authorize**.

![Prueba autenticada de la API](docs/images/swagger-prueba-autenticada.png)

También se validaron movimientos de inventario desde Postman.

![Consulta de movimientos en Postman](docs/images/postman-movimientos.png)

## Despliegue

Para Railway configura `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD` y `JWT_SECRET`. El puerto se toma automáticamente desde `PORT`.

Consulta [DOCUMENTACION.md](DOCUMENTACION.md) para el manual de usuario, la arquitectura y el uso del JWT.
