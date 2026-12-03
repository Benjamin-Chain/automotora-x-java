-- Datos de ejemplo (ficticios).
-- Administrador para probar: usuario admin, contraseña demo1234 (guardada con BCrypt).
INSERT INTO administradores (usuario, hash_contrasenia) VALUES
    ('admin', '$2a$10$Au3xF2DWYPmEbmX34jlX4.lv3X55Ic9MMFFKkXxt988VV6Q3zo0Be');

-- Las cédulas tienen dígito verificador válido.
INSERT INTO clientes (cedula, nombre, apellido, email, telefono) VALUES
    ('41000019', 'Lucía', 'Pereyra', 'lucia.pereyra@ejemplo.com', '099123456'),
    ('42000026', 'Martín', 'Sosa', 'martin.sosa@ejemplo.com', '098765432'),
    ('43000033', 'Camila', 'Rivero', 'camila.rivero@ejemplo.com', NULL);

INSERT INTO autos (matricula, modelo, color, anio, costo_diario, estado) VALUES
    ('SCA 1015', 'Fiat Uno', 'Rojo', 2015, 1200.00, 'DISPONIBLE'),
    ('SDB 2020', 'Chevrolet Onix', 'Gris', 2020, 1800.00, 'ALQUILADO'),
    ('SBF 1818', 'Volkswagen Gol', 'Blanco', 2018, 1500.00, 'DISPONIBLE'),
    ('SEC 2121', 'Toyota Corolla', 'Negro', 2021, 2500.00, 'EN_MANTENIMIENTO'),
    ('SDG 2222', 'Peugeot 208', 'Azul', 2022, 2100.00, 'DISPONIBLE'),
    ('SCK 1919', 'Renault Kwid', 'Blanco', 2019, 1300.00, 'DISPONIBLE');

-- Un alquiler terminado y uno en curso (el del Onix).
INSERT INTO alquileres (cliente_id, auto_id, desde, hasta, devuelto_el, costo_total, estado)
SELECT c.id, a.id, DATE '2026-10-10', DATE '2026-10-13', DATE '2026-10-13', 3600.00, 'FINALIZADO'
FROM clientes c, autos a
WHERE c.cedula = '41000019' AND a.matricula = 'SCA 1015';

INSERT INTO alquileres (cliente_id, auto_id, desde, hasta, devuelto_el, costo_total, estado)
SELECT c.id, a.id, DATE '2026-11-28', DATE '2026-12-05', NULL, 12600.00, 'ACTIVO'
FROM clientes c, autos a
WHERE c.cedula = '42000026' AND a.matricula = 'SDB 2020';
