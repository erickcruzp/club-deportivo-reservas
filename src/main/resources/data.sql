-- Datos de ejemplo (Futbol, Basquet, Voley)
INSERT INTO deportistas (id, nombre, deporte_favorito, activo) VALUES (1, 'Luis Quispe', 'Futbol', TRUE);
INSERT INTO deportistas (id, nombre, deporte_favorito, activo) VALUES (2, 'Ana Mamani', 'Basquet', FALSE);
INSERT INTO deportistas (id, nombre, deporte_favorito, activo) VALUES (3, 'Carlos Huanca', 'Voley', TRUE);

INSERT INTO canchas (id, nombre, deporte, tipo, tarifa_hora) VALUES (1, 'Cancha Municipal 1', 'Futbol', 'Grass sintetico', 60.0);
INSERT INTO canchas (id, nombre, deporte, tipo, tarifa_hora) VALUES (2, 'Coliseo Central', 'Basquet', 'Loza', 45.0);
INSERT INTO canchas (id, nombre, deporte, tipo, tarifa_hora) VALUES (3, 'Arena Juliaca', 'Voley', 'Arena', 35.0);

INSERT INTO reservas (id_deportista, id_cancha, fecha, horas, estado) VALUES (1, 1, '2026-04-20', 2, 'CONFIRMADA');
INSERT INTO reservas (id_deportista, id_cancha, fecha, horas, estado) VALUES (3, 3, '2026-04-21', 1, 'CONFIRMADA');
