# Scripts de base de datos

Estos archivos sirven para crear una instalación limpia de `logitrack_db` de forma manual en MySQL Workbench.

1. Crea la base de datos: `CREATE DATABASE logitrack_db CHARACTER SET utf8mb4;`
2. Selecciona esa base de datos con `USE logitrack_db;`.
3. Ejecuta `schema.sql`.
4. Ejecuta `data.sql` si quieres cargar los datos de ejemplo.
5. Inicia Spring Boot. La aplicación creará el usuario administrador inicial si aún no existe.

No ejecutes `schema.sql` ni `data.sql` sobre la base de datos que ya usas para tus pruebas: están preparados para una base vacía.
