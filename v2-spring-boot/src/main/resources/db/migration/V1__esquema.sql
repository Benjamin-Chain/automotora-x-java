-- Automotora X v2: esquema inicial.
-- Corre en MySQL 8 y también en H2 en modo MySQL (perfil "h2").

CREATE TABLE administradores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(30) NOT NULL,
    hash_contrasenia VARCHAR(100) NOT NULL,
    CONSTRAINT uk_administradores_usuario UNIQUE (usuario)
);

CREATE TABLE clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cedula VARCHAR(8) NOT NULL,
    nombre VARCHAR(60) NOT NULL,
    apellido VARCHAR(60) NOT NULL,
    email VARCHAR(120) NOT NULL,
    telefono VARCHAR(9),
    CONSTRAINT uk_clientes_cedula UNIQUE (cedula),
    CONSTRAINT uk_clientes_email UNIQUE (email)
);

CREATE TABLE autos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    matricula VARCHAR(8) NOT NULL,
    modelo VARCHAR(60) NOT NULL,
    color VARCHAR(30) NOT NULL,
    anio INT NOT NULL,
    costo_diario DECIMAL(10, 2) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    version BIGINT DEFAULT 0 NOT NULL,
    CONSTRAINT uk_autos_matricula UNIQUE (matricula),
    CONSTRAINT ck_autos_estado CHECK (estado IN ('DISPONIBLE', 'ALQUILADO', 'EN_MANTENIMIENTO'))
);

CREATE TABLE alquileres (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    auto_id BIGINT NOT NULL,
    desde DATE NOT NULL,
    hasta DATE NOT NULL,
    devuelto_el DATE,
    costo_total DECIMAL(10, 2) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    version BIGINT DEFAULT 0 NOT NULL,
    CONSTRAINT fk_alquileres_cliente FOREIGN KEY (cliente_id) REFERENCES clientes (id),
    CONSTRAINT fk_alquileres_auto FOREIGN KEY (auto_id) REFERENCES autos (id),
    CONSTRAINT ck_alquileres_estado CHECK (estado IN ('ACTIVO', 'FINALIZADO')),
    CONSTRAINT ck_alquileres_fechas CHECK (hasta > desde)
);

CREATE INDEX ix_alquileres_estado ON alquileres (estado);
