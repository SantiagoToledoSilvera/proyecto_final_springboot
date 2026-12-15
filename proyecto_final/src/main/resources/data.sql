-- Datos de demostración de LogiTrack.
-- Usan INSERT IGNORE con ids fijos, así que se pueden ejecutar en cada arranque sin duplicar filas.
-- Usuarios: admin / Admin123*   y   empleado1 / Empleado123*   (contraseñas guardadas con BCrypt)
-- Regla de coherencia: productos.stock = suma de sus filas en inventario_bodega.

INSERT IGNORE INTO usuarios (id, username, password, rol) VALUES
(1, 'admin',     '$2a$10$5oQ0Yz.u2hgc1lkFwB.XLekbpO0ciSSpMJf7JRT0KxyGkhjlWEgLq', 'ADMIN'),
(2, 'empleado1', '$2a$10$GX6V5OePVHbRTNVDlbYWD.Gjr3HNgG9jI6u0VvilL/C3/6VlKzODC', 'EMPLEADO');

INSERT IGNORE INTO bodegas (id, nombre, ubicacion, capacidad, encargado) VALUES
(1, 'Bodega Central', 'Valledupar',   5000, 'Carlos Castillo'),
(2, 'Bodega Norte',   'Barranquilla', 3000, 'Laura Mejia'),
(3, 'Bodega Sur',     'Bogota',       4000, 'Andres Perez');

INSERT IGNORE INTO productos (id, nombre, categoria, stock, precio) VALUES
(1, 'Plato de ceramica',    'Utensilios',   130,  12500.00),
(2, 'Vaso de vidrio',       'Utensilios',   240,   4800.00),
(3, 'Silla plastica',       'Muebles',       70,  38000.00),
(4, 'Mesa plegable',        'Muebles',       30, 120000.00),
(5, 'Caja de herramientas', 'Herramientas',   8,  85000.00),
(6, 'Martillo',             'Herramientas',   5,  22000.00);

INSERT IGNORE INTO movimientos (id, fecha, tipo, usuario_id, bodega_origen_id, bodega_destino_id) VALUES
(1, '2026-12-01 09:00:00', 'ENTRADA',       1, NULL, 1),
(2, '2026-12-02 10:30:00', 'ENTRADA',       1, NULL, 2),
(3, '2026-12-03 11:15:00', 'ENTRADA',       2, NULL, 3),
(4, '2026-12-05 14:00:00', 'SALIDA',        2, 1,    NULL),
(5, '2026-12-08 16:45:00', 'TRANSFERENCIA', 1, 1,    2);

INSERT IGNORE INTO detalle_movimientos (id, movimiento_id, producto_id, cantidad) VALUES
(1, 1, 1, 100), (2, 1, 2, 200), (3, 1, 3, 50), (4, 1, 4, 20),
(5, 2, 1, 60),  (6, 2, 5, 8),   (7, 2, 6, 5),
(8, 3, 3, 30),  (9, 3, 4, 10),  (10, 3, 2, 40),
(11, 4, 1, 30), (12, 4, 3, 10),
(13, 5, 2, 50), (14, 5, 4, 5);

INSERT IGNORE INTO inventario_bodega (id, bodega_id, producto_id, cantidad) VALUES
(1, 1, 1, 70),  (2, 1, 2, 150), (3, 1, 3, 40), (4, 1, 4, 15),
(5, 2, 1, 60),  (6, 2, 2, 50),  (7, 2, 4, 5),  (8, 2, 5, 8), (9, 2, 6, 5),
(10, 3, 2, 40), (11, 3, 3, 30), (12, 3, 4, 10);
