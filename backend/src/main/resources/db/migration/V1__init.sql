CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) UNIQUE,
    password VARCHAR(255),
    role VARCHAR(255),
    enabled BOOLEAN
);

CREATE TABLE producto (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255),
    descripcion VARCHAR(255),
    precio NUMERIC(12,2),
    stock INT,
    categoria_id BIGINT,
    proveedor_id BIGINT,
    sku VARCHAR(255),
    imei_serial VARCHAR(255)
);

CREATE TABLE subasta (
    id BIGSERIAL PRIMARY KEY,
    producto_id BIGINT,
    fecha_inicio TIMESTAMP,
    fecha_fin TIMESTAMP,
    precio_inicial NUMERIC(12,2),
    estado VARCHAR(255)
);

CREATE TABLE oferta (
    id BIGSERIAL PRIMARY KEY,
    subasta_id BIGINT,
    usuario_id BIGINT,
    monto NUMERIC(12,2),
    fecha TIMESTAMP
);

CREATE TABLE ganador (
    id BIGSERIAL PRIMARY KEY,
    subasta_id BIGINT,
    usuario_id BIGINT,
    monto_final NUMERIC(12,2),
    fecha TIMESTAMP
);

CREATE TABLE pago (
    id BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT,
    referencia_id BIGINT,
    monto NUMERIC(12,2),
    metodo VARCHAR(255),
    fecha TIMESTAMP,
    estado VARCHAR(255),
    referencia VARCHAR(255)
);
