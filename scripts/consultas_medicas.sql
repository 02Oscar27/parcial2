-- Crear y usar la base de datos
CREATE DATABASE IF NOT EXISTS consultas_medicas;
USE consultas_medicas;

DROP TABLE IF EXISTS registros_consulta;
DROP TABLE IF EXISTS usuarios_roles;
DROP TABLE IF EXISTS medicos;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS usuarios;
-- Tabla de usuario Ese campo sirve para indicar si el usuario está activo o inactivo

CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    enabled TINYINT NOT NULL DEFAULT 1
);

-- Tabla de roles

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

-- Tabla de usuario de roles usuario_id y rol_id son BIGINT porque se conectan con los id de las otras tablas

CREATE TABLE usuarios_roles (
    usuario_id BIGINT NOT NULL,
    rol_id BIGINT NOT NULL,
    PRIMARY KEY (usuario_id, rol_id),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    FOREIGN KEY (rol_id) REFERENCES roles(id)
);

-- Tabla de medico


CREATE TABLE medicos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);

-- Tabla de resgistros de parqueadero

CREATE TABLE registros_consulta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_paciente VARCHAR(40) NOT NULL,
    motivo_consulta VARCHAR(100) NOT NULL,
    hora_inicio INT NOT NULL,
    hora_finalizacion INT NOT NULL,
    numero_cosultorio VARCHAR(20) NOT NULL,
    medico_id BIGINT NOT NULL,
    FOREIGN KEY (medico_id) REFERENCES medicos(id)
);

-- Insert de los roles

INSERT INTO roles(nombre) VALUES
('ADMINISTRADOR'),
('MEDICO'),
('PACIENTE');


-- Insert de los tipos de usuario

INSERT INTO usuarios(username, password, enabled) VALUES
('admin', '{noop}admin123', 1),
('medico', '{noop}medico123', 1),
('paciente', '{noop}paciente123', 1);

-- Insert de los tipos de usuario roles

INSERT INTO usuarios_roles(usuario_id, rol_id)
SELECT u.id, r.id FROM usuarios u, roles r
WHERE u.username = 'admin' AND r.nombre = 'ADMINISTRADOR';

INSERT INTO usuarios_roles(usuario_id, rol_id)
SELECT u.id, r.id FROM usuarios u, roles r
WHERE u.username = 'medico' AND r.nombre = 'MEDICO';

INSERT INTO usuarios_roles(usuario_id, rol_id)
SELECT u.id, r.id FROM usuarios u, roles r
WHERE u.username = 'paciente' AND r.nombre = 'PACIENTE';

INSERT INTO medicos(nombre) VALUES
('Oscar Cerquera'),
('Antonio Solis'),
('Michael Jackson'),
('Gustavo Petro');

-- pruebas

USE consultas_medicas;

SELECT * FROM usuarios;
SELECT * FROM roles;
SELECT * FROM usuarios_roles;
SELECT * FROM tipos_vehiculo;
SELECT * FROM registros_parqueadero;

