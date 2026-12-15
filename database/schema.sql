-- LogiTrack: estructura para una instalación MySQL limpia.
-- Ejecutar primero este archivo dentro de la base de datos logitrack_db.

CREATE TABLE categorias (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(80) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_categorias_nombre UNIQUE (nombre)
);

CREATE TABLE bodegas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    departamento VARCHAR(80) NOT NULL,
    ciudad VARCHAR(80) NOT NULL,
    capacidad INT NOT NULL,
    encargado_id BIGINT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_bodegas_nombre UNIQUE (nombre)
);

CREATE TABLE usuarios (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    username VARCHAR(60) NOT NULL,
    email VARCHAR(120) NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(15) NOT NULL,
    estado VARCHAR(15) NOT NULL,
    bodega_id BIGINT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_usuarios_username UNIQUE (username),
    CONSTRAINT uk_usuarios_email UNIQUE (email),
    CONSTRAINT fk_usuarios_bodega FOREIGN KEY (bodega_id) REFERENCES bodegas(id)
);

ALTER TABLE bodegas
    ADD CONSTRAINT fk_bodegas_encargado FOREIGN KEY (encargado_id) REFERENCES usuarios(id);

CREATE TABLE productos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    sku VARCHAR(50) NOT NULL,
    nombre VARCHAR(120) NOT NULL,
    talla VARCHAR(50) NOT NULL,
    color VARCHAR(50) NOT NULL,
    precio DECIMAL(12,2) NOT NULL,
    categoria_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_productos_sku UNIQUE (sku),
    CONSTRAINT fk_productos_categoria FOREIGN KEY (categoria_id) REFERENCES categorias(id)
);

CREATE TABLE inventario_bodega (
    id BIGINT NOT NULL AUTO_INCREMENT,
    bodega_id BIGINT NOT NULL,
    producto_id BIGINT NOT NULL,
    cantidad INT NOT NULL,
    version BIGINT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_inventario_bodega_producto UNIQUE (bodega_id, producto_id),
    CONSTRAINT fk_inventario_bodega FOREIGN KEY (bodega_id) REFERENCES bodegas(id),
    CONSTRAINT fk_inventario_producto FOREIGN KEY (producto_id) REFERENCES productos(id)
);

CREATE TABLE movimientos_inventario (
    id BIGINT NOT NULL AUTO_INCREMENT,
    tipo VARCHAR(20) NOT NULL,
    producto_id BIGINT NOT NULL,
    bodega_origen_id BIGINT NULL,
    bodega_destino_id BIGINT NULL,
    cantidad INT NOT NULL,
    observacion VARCHAR(300) NULL,
    fecha DATETIME NOT NULL,
    usuario_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_movimientos_producto FOREIGN KEY (producto_id) REFERENCES productos(id),
    CONSTRAINT fk_movimientos_origen FOREIGN KEY (bodega_origen_id) REFERENCES bodegas(id),
    CONSTRAINT fk_movimientos_destino FOREIGN KEY (bodega_destino_id) REFERENCES bodegas(id),
    CONSTRAINT fk_movimientos_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE auditorias (
    id BIGINT NOT NULL AUTO_INCREMENT,
    operacion VARCHAR(10) NOT NULL,
    entidad VARCHAR(80) NOT NULL,
    entidad_id BIGINT NOT NULL,
    fecha DATETIME NOT NULL,
    usuario_id BIGINT NULL,
    usuario_nombre VARCHAR(60) NOT NULL,
    valor_anterior TEXT NULL,
    valor_nuevo TEXT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_auditorias_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);
