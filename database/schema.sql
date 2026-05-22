CREATE DATABASE IF NOT EXISTS box_manager;
USE box_manager;

CREATE TABLE atletas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    nivel VARCHAR(50) NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO atletas (nombre, nivel) VALUES 
('Carlos Gómez', 'RX'), 
('Laura Pérez', 'Principiante'),
('Miguel Ángel', 'Intermedio');
