# LogiTrack API

Backend para la gestión de bodegas, calzado e inventario. Está construido con Java 21, Spring Boot, Spring Security, JWT, JPA y MySQL.

## Requisitos

- Java 21.
- MySQL 8 activo en `localhost:3306`.
- Base de datos `logitrack_db` creada.
- IntelliJ IDEA.

## Configuración local

En la configuración de ejecución de IntelliJ agrega estas variables de entorno:

```text
DB_PASSWORD=TU_CONTRASENA_MYSQL
JWT_SECRET=UNA_CLAVE_BASE64_DE_AL_MENOS_32_BYTES
```

No incluyas esas claves en GitHub. Las entidades y tablas se crean/actualizan al ejecutar la aplicación durante desarrollo.

## Ejecutar

Abre el proyecto en IntelliJ y ejecuta `ProyectoSpringbootApplication`.

Al primer inicio se crea el administrador de desarrollo configurado en `application.properties`. Antes de un despliegue real, reemplaza sus datos usando `ADMIN_USERNAME`, `ADMIN_PASSWORD` y `ADMIN_EMAIL` como variables de entorno.

## Documentación y pruebas manuales

Con la aplicación iniciada, abre:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

Primero usa `POST /auth/login`. Copia el token recibido y, en el botón **Authorize** de Swagger, escribe:

```text
Bearer TU_TOKEN
```

## Roles

| Acción | ADMIN | EMPLEADO activo |
| --- | --- | --- |
| Consultar catálogo, bodegas e inventario | Sí | Sí |
| Crear, modificar o eliminar categorías, productos y bodegas | Sí | No |
| Aprobar o cambiar estado de usuarios | Sí | No |
| Registrar entrada, salida o traslado | Sí | Sí |
| Consultar auditoría de movimientos | Sí | No |

## Rutas principales

- `POST /auth/register` — registro público; queda en estado `PENDIENTE`.
- `POST /auth/login` — login público; solo permite cuentas `ACTIVO`.
- `/api/usuarios` — aprobación y administración de usuarios, solo ADMIN.
- `/api/categorias`, `/api/productos`, `/api/bodegas` — catálogo y ubicaciones.
- `GET /api/inventarios` — existencias por bodega.
- `POST /api/inventarios/movimientos` — `ENTRADA`, `SALIDA` o `TRASLADO`.
- `GET /api/inventarios/movimientos` — auditoría ADMIN, con filtros `tipo`, `productoId`, `bodegaId`, `usuario`, `desde` y `hasta`.

## Ejemplo: traslado

```json
{
  "tipo": "TRASLADO",
  "productoId": 1,
  "bodegaOrigenId": 1,
  "bodegaDestinoId": 2,
  "cantidad": 3,
  "observacion": "Traslado entre bodegas"
}
```

El sistema no permite sacar o trasladar más unidades de las disponibles y registra quién realizó cada movimiento.
