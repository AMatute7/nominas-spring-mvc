CREATE DATABASE IF NOT EXISTS nominas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE nominas;

CREATE TABLE IF NOT EXISTS empleados (
    dni VARCHAR(9) NOT NULL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    sexo CHAR(1) NOT NULL,
    categoria INT NOT NULL,
    anyos INT NOT NULL,
    CONSTRAINT chk_empleados_sexo CHECK (sexo IN ('M', 'F')),
    CONSTRAINT chk_empleados_categoria CHECK (categoria BETWEEN 1 AND 10),
    CONSTRAINT chk_empleados_anyos CHECK (anyos >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS nominas (
    dni VARCHAR(9) NOT NULL PRIMARY KEY,
    sueldo INT NOT NULL,
    CONSTRAINT fk_nominas_empleados FOREIGN KEY (dni)
        REFERENCES empleados(dni) ON DELETE CASCADE
) ENGINE=InnoDB;
