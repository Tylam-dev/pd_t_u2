-- V2: datos de ejemplo (antes los insertaba DataLoader)
INSERT INTO proyecto (nombre, ciudad) VALUES ('Ciudad Celeste', 'Samborondon'), ('Villa Real', 'Cuenca');
INSERT INTO tipo_villa (nombre, dormitorios, aream2) VALUES ('Mediterranea', 3, 180), ('Moderna', 4, 240);
INSERT INTO servicio (nombre) VALUES ('Piscina'), ('Seguridad 24h'), ('Club social');
INSERT INTO villa (codigo, precio, estado, proyecto_id, tipo_id) VALUES
 ('CC-01', 145000, 'DISPONIBLE', 1, 1), ('CC-02', 168000, 'DISPONIBLE', 1, 2),
 ('CC-03', 152000, 'RESERVADA', 1, 1),  ('VR-01', 132000, 'DISPONIBLE', 2, 1),
 ('VR-02', 189000, 'RESERVADA', 2, 2),  ('CC-04', 175000, 'DISPONIBLE', 1, 2),
 ('CC-05', 158000, 'DISPONIBLE', 1, 1), ('VR-03', 141000, 'DISPONIBLE', 2, 1),
 ('VR-04', 205000, 'RESERVADA', 2, 2);
INSERT INTO villa_servicio (villa_id, servicio_id) VALUES
 (1,1),(1,2),(2,2),(2,3),(3,2),(4,3),(5,1),(5,2),(5,3),(6,3),(7,1);
INSERT INTO cliente (nombre, email) VALUES ('Maria Torres', 'maria@correo.com'), ('Luis Andrade', 'luis@correo.com');
INSERT INTO vendedor (nombre) VALUES ('Carla Mena'), ('Jorge Salas');
INSERT INTO reserva (fecha, monto, villa_id, cliente_id, vendedor_id) VALUES
 ('2026-09-12 00:00:00.000', 5000, 3, 1, 1), ('2026-10-03 00:00:00.000', 8000, 5, 2, 1), ('2026-10-20 00:00:00.000', 4000, 3, 2, 2);
