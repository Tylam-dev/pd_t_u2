-- V1: esquema inicial de Ambiensa S.A. (7 entidades + tabla intermedia villa_servicio)
CREATE TABLE proyecto (
  id integer PRIMARY KEY AUTOINCREMENT,
  ciudad varchar(255),
  nombre varchar(255) NOT NULL
);
CREATE TABLE tipo_villa (
  id integer PRIMARY KEY AUTOINCREMENT,
  aream2 float NOT NULL,
  dormitorios integer NOT NULL,
  nombre varchar(255) NOT NULL
);
CREATE TABLE servicio (
  id integer PRIMARY KEY AUTOINCREMENT,
  nombre varchar(255) NOT NULL
);
CREATE TABLE cliente (
  id integer PRIMARY KEY AUTOINCREMENT,
  email varchar(255),
  nombre varchar(255) NOT NULL
);
CREATE TABLE vendedor (
  id integer PRIMARY KEY AUTOINCREMENT,
  nombre varchar(255) NOT NULL
);
CREATE TABLE villa (
  id integer PRIMARY KEY AUTOINCREMENT,
  codigo varchar(255) NOT NULL UNIQUE,
  estado varchar(255),
  precio float NOT NULL,
  proyecto_id bigint REFERENCES proyecto(id),
  tipo_id bigint REFERENCES tipo_villa(id)
);
CREATE TABLE villa_servicio (
  servicio_id bigint NOT NULL REFERENCES servicio(id),
  villa_id bigint NOT NULL REFERENCES villa(id),
  PRIMARY KEY (servicio_id, villa_id)
);
CREATE TABLE reserva (
  id integer PRIMARY KEY AUTOINCREMENT,
  fecha date,
  monto float NOT NULL,
  cliente_id bigint NOT NULL REFERENCES cliente(id),
  vendedor_id bigint NOT NULL REFERENCES vendedor(id),
  villa_id bigint NOT NULL REFERENCES villa(id)
);
