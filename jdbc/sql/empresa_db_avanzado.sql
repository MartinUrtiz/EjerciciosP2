CREATE DATABASE IF NOT EXISTS empresa_db;
USE empresa_db;

DROP TABLE IF EXISTS empleados;
DROP TABLE IF EXISTS departamentos;

CREATE TABLE departamentos (
    id_depto INT AUTO_INCREMENT PRIMARY KEY,
    nombre_depto VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE empleados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    id_depto INT NOT NULL,
    foto VARCHAR(255),
    CONSTRAINT fk_empleados_departamentos
        FOREIGN KEY (id_depto) REFERENCES departamentos(id_depto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

INSERT INTO departamentos (nombre_depto) VALUES
('Recursos Humanos'),
('Finanzas'),
('Sistemas'),
('Ventas');
