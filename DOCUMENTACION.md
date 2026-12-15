# Manual de usuario y arquitectura de LogiTrack

## Propósito

LogiTrack centraliza el inventario de calzado en una o varias bodegas. El administrador configura el catálogo y los usuarios; los empleados autorizados registran y consultan la operación de la bodega que tienen asignada.

## Manual de usuario

### Administrador

1. Inicia sesión mediante `POST /auth/login` o Swagger.
2. Usa el token recibido en **Authorize** de Swagger.
3. Crea categorías, bodegas y productos.
4. Registra o aprueba usuarios, asígnales una bodega y activa su cuenta.
5. Consulta inventario, movimientos, auditoría y reportes.

El administrador puede operar todas las bodegas y acceder a consultas avanzadas.

### Empleado

1. Se registra con `POST /auth/register`.
2. Espera que un administrador active su cuenta y asigne una bodega.
3. Inicia sesión y envía su token Bearer en las solicitudes protegidas.
4. Consulta y registra movimientos únicamente en su bodega asignada.

Una operación sobre otra bodega devuelve `403 Forbidden` con un mensaje explicativo.

### Flujo de inventario

| Operación | Datos necesarios | Efecto |
| --- | --- | --- |
| Entrada | Producto, bodega destino y cantidad | Aumenta el stock |
| Salida | Producto, bodega origen y cantidad | Reduce el stock si existen unidades suficientes |
| Traslado | Producto, origen, destino y cantidad | Reduce el origen y aumenta el destino |

Cada movimiento genera trazabilidad con usuario, fecha, entidad y valores anteriores/nuevos cuando corresponda.

## Arquitectura técnica

```text
HTTP Client
  |-- Swagger UI
  |-- Postman
  `-- Cliente HTTP (Swagger, Postman o frontend externo)
          |
          v
Spring MVC Controllers
          |
          v
Services: reglas de negocio, permisos y movimientos
          |
          v
Spring Data JPA Repositories -> MySQL
```

Componentes transversales:

- **Spring Security** valida el JWT y restringe rutas por rol.
- **DTOs y Bean Validation** validan las entradas.
- **Manejo global de errores** devuelve JSON para errores 400, 401, 403, 404 y 500.
- **Auditoría** registra cambios y movimientos de inventario.
- **Springdoc OpenAPI** genera Swagger UI desde `@Tag` y `@Schema`.

## JWT y autorización

El JWT es una credencial firmada que se obtiene en el login. Incluye la identidad y el rol del usuario; no debe alterarse ni compartirse. En este proyecto vence en **30 minutos**.

Ejemplo de respuesta:

```json
{
  "token": "eyJhbGciOiJIUzM4NCJ9...",
  "tipo": "Bearer",
  "username": "admin",
  "rol": "ADMIN"
}
```

Uso en una solicitud:

```http
GET /api/reportes/productos-mas-movidos
Authorization: Bearer eyJhbGciOiJIUzM4NCJ9...
```

Cuando vence, la API devuelve `401 Unauthorized`; se debe iniciar sesión de nuevo. Un token válido no permite actuar fuera del rol ni de la bodega asignada al empleado.

## Prueba recomendada

1. Inicia sesión como administrador.
2. Crea categoría, bodega y producto.
3. Registra una entrada de inventario.
4. Consulta `GET /api/inventarios` para confirmar existencias.
5. Consulta movimientos y auditoría para comprobar trazabilidad.
6. Consulta los reportes de stock bajo y productos más movidos.

## Seguridad y buenas prácticas

- Configura credenciales y `JWT_SECRET` como variables de entorno.
- No publiques tokens, contraseñas ni capturas que los muestren.
- En producción utiliza credenciales de administrador distintas a las de desarrollo.
- Haz copias de seguridad antes de limpiar o migrar una base de datos.
