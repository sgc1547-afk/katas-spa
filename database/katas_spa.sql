-- =====================================================================
-- Base de datos: katas_spa
-- Proyecto: Katas Spa - Sistema de agendamiento de citas
-- Autor: Juan Sebastian Garzon Martinez - Ficha 3186652
-- Motor: MySQL 8 / MariaDB 10 (XAMPP)
-- =====================================================================

DROP DATABASE IF EXISTS katas_spa;
CREATE DATABASE katas_spa CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE katas_spa;

-- Usuarios del sistema (inicio de sesion). Rol: ADMIN o CLIENTE
CREATE TABLE usuarios (
    id_usuario      INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario  VARCHAR(50)  NOT NULL UNIQUE,
    correo          VARCHAR(100) NOT NULL UNIQUE,
    contrasena      VARCHAR(100) NOT NULL,
    rol             VARCHAR(20)  NOT NULL DEFAULT 'CLIENTE',
    fecha_registro  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Clientes del spa
CREATE TABLE clientes (
    id_cliente      INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(80)  NOT NULL,
    apellido        VARCHAR(80)  NOT NULL,
    correo          VARCHAR(100) NOT NULL UNIQUE,
    telefono        VARCHAR(15)  NOT NULL,
    fecha_registro  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Personal (terapeutas / esteticistas)
CREATE TABLE personal (
    id_personal     INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(80)  NOT NULL,
    especialidad    VARCHAR(80)  NOT NULL,
    activo          BOOLEAN      NOT NULL DEFAULT TRUE
);

-- Servicios ofrecidos
CREATE TABLE servicios (
    id_servicio     INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(100)  NOT NULL,
    descripcion     VARCHAR(500)  NOT NULL,
    categoria       VARCHAR(50)   NOT NULL,
    precio          DECIMAL(10,2) NOT NULL,
    duracion_min    INT           NOT NULL
);

-- Citas agendadas
CREATE TABLE citas (
    id_cita         INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente      INT          NOT NULL,
    id_servicio     INT          NOT NULL,
    id_personal     INT          NULL,
    fecha           DATE         NOT NULL,
    hora            TIME         NOT NULL,
    estado          VARCHAR(20)  NOT NULL DEFAULT 'PENDIENTE',
    observaciones   VARCHAR(300) NULL,
    CONSTRAINT fk_cita_cliente  FOREIGN KEY (id_cliente)  REFERENCES clientes(id_cliente)  ON DELETE CASCADE,
    CONSTRAINT fk_cita_servicio FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio),
    CONSTRAINT fk_cita_personal FOREIGN KEY (id_personal) REFERENCES personal(id_personal)
);

-- ---------------------------------------------------------------------
-- Datos iniciales
-- ---------------------------------------------------------------------
INSERT INTO servicios (nombre, descripcion, categoria, precio, duracion_min) VALUES
('Masajes Terapeuticos Relajantes', 'Sesion adaptada a tus necesidades con tecnicas manuales y presion ajustada a tu comodidad.', 'Masajes', 120000, 60),
('Limpiezas Profundas', 'Tratamiento facial con limpieza, exfoliacion suave y eliminacion de impurezas.', 'Facial', 95000, 50),
('Hidratacion y Nutricion', 'Mascarillas y productos hidratantes y nutritivos segun las necesidades de tu piel.', 'Facial', 85000, 45),
('Masajes con Elementos Especiales', 'Masaje con piedras calientes, aromaterapia y aceites esenciales.', 'Masajes', 150000, 75);

INSERT INTO personal (nombre, especialidad) VALUES
('Laura Rojas', 'Masajes'),
('Camila Torres', 'Facial'),
('Andres Pardo', 'Masajes');

INSERT INTO clientes (nombre, apellido, correo, telefono) VALUES
('Maria', 'Lopez', 'maria.lopez@correo.com', '3001234567'),
('Carlos', 'Ramirez', 'carlos.ramirez@correo.com', '3109876543');

INSERT INTO citas (id_cliente, id_servicio, id_personal, fecha, hora, estado, observaciones) VALUES
(1, 1, 1, '2026-12-15', '10:00:00', 'PENDIENTE', 'Prefiere presion suave'),
(2, 2, 2, '2026-12-16', '15:30:00', 'CONFIRMADA', NULL);
