-- Base de datos de Automotora X (MySQL 8).
-- Reconstruida a partir de las consultas del código (Controlador/*.java).
-- Docker la ejecuta sola al crear el contenedor (ver docker-compose.yml);
-- a mano: mysql -u root -p < db/schema.sql

CREATE DATABASE IF NOT EXISTS automotora CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE automotora;

-- Usuarios privilegiados (la pantalla de login valida "admin" y "backup").
CREATE TABLE IF NOT EXISTS Admin (
  NombrePredeterminado VARCHAR(30) NOT NULL PRIMARY KEY,
  Contrasenia VARCHAR(60) NOT NULL
);

-- Clientes registrados desde la pantalla de login.
-- El orden de las columnas importa: ClienteC hace INSERT INTO Cliente VALUES (?,?,?,?,?).
CREATE TABLE IF NOT EXISTS Cliente (
  CI INT NOT NULL PRIMARY KEY,
  Nombre VARCHAR(60) NOT NULL,
  Apellido VARCHAR(60) NOT NULL,
  Email VARCHAR(120) NOT NULL,
  Telefono INT NULL
);

-- Vehículos para alquiler.
CREATE TABLE IF NOT EXISTS autos (
  matricula INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  modelo VARCHAR(60) NOT NULL,
  color VARCHAR(30) NOT NULL,
  año INT NOT NULL,
  costo INT NOT NULL,
  estado VARCHAR(30) NOT NULL DEFAULT 'Disponible'
);

-- Datos de ejemplo (ficticios).
INSERT IGNORE INTO Admin (NombrePredeterminado, Contrasenia) VALUES
  ('admin', '1234'),
  ('backup', '5678');

INSERT IGNORE INTO Cliente (CI, Nombre, Apellido, Email, Telefono) VALUES
  (41000017, 'Lucía', 'Pereyra', 'lucia.pereyra@ejemplo.com', 99123456),
  (42000025, 'Martín', 'Sosa', 'martin.sosa@ejemplo.com', 98765432),
  (43000033, 'Camila', 'Rivero', 'camila.rivero@ejemplo.com', NULL);

INSERT IGNORE INTO autos (matricula, modelo, color, año, costo, estado) VALUES
  (1, 'Fiat Uno', 'Rojo', 2015, 1200, 'Disponible'),
  (2, 'Chevrolet Onix', 'Gris', 2020, 1800, 'Alquilado'),
  (3, 'Volkswagen Gol', 'Blanco', 2018, 1500, 'Disponible'),
  (4, 'Toyota Corolla', 'Negro', 2021, 2500, 'En mantenimiento');
