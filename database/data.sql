-- Datos de ejemplo. Ejecutar después de schema.sql en una base vacía.
-- El administrador se crea automáticamente al iniciar Spring Boot.

INSERT INTO categorias (id, nombre) VALUES
    (1, 'Running'),
    (2, 'Casual');

INSERT INTO bodegas (id, nombre, departamento, ciudad, capacidad) VALUES
    (1, 'Bodega Central Bogotá', 'Cundinamarca', 'Bogotá', 500),
    (2, 'Bodega Norte Medellín', 'Antioquia', 'Medellín', 300);

INSERT INTO productos (id, sku, nombre, talla, color, precio, categoria_id) VALUES
    (1, 'ZAP-RUN-001', 'Zapatilla Runner', '40', 'Negro', 249900.00, 1),
    (2, 'ZAP-CAS-001', 'Tenis Urbano', '38', 'Blanco', 189900.00, 2);

INSERT INTO inventario_bodega (bodega_id, producto_id, cantidad, version) VALUES
    (1, 1, 15, 0),
    (1, 2, 8, 0),
    (2, 1, 5, 0);
