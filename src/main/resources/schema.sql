-- Esquema H2 para Club Deportivo (Sesion 15)
DROP TABLE IF EXISTS reservas;
DROP TABLE IF EXISTS canchas;
DROP TABLE IF EXISTS deportistas;

CREATE TABLE deportistas (
    id BIGINT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    deporte_favorito VARCHAR(50) NOT NULL,
    activo BOOLEAN NOT NULL
);

CREATE TABLE canchas (
    id INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    deporte VARCHAR(50) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    tarifa_hora DOUBLE NOT NULL
);

CREATE TABLE reservas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_deportista BIGINT NOT NULL,
    id_cancha INT NOT NULL,
    fecha VARCHAR(20) NOT NULL,
    horas INT NOT NULL,
    estado VARCHAR(20) NOT NULL,
    CONSTRAINT fk_reserva_deportista FOREIGN KEY (id_deportista) REFERENCES deportistas(id),
    CONSTRAINT fk_reserva_cancha FOREIGN KEY (id_cancha) REFERENCES canchas(id)
);
