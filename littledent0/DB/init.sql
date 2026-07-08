-- Este script se ejecuta automáticamente la PRIMERA vez que se crea el
-- contenedor de MySQL (Docker solo lo corre si el volumen de datos está vacío).

USE littledent;

CREATE TABLE IF NOT EXISTS paciente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dni VARCHAR(15) NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    direccion VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS boleta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(20) NOT NULL,
    cliente_nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    fecha DATE NOT NULL,
    monto DECIMAL(10,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS cita (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dni VARCHAR(15) NOT NULL,
    paciente VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(120) NOT NULL,
    tratamiento VARCHAR(200) NOT NULL,
    costo DECIMAL(10,2) NOT NULL,
    fecha DATE NOT NULL,
    hora TIME NOT NULL
);

CREATE TABLE IF NOT EXISTS historia_clinica (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dni VARCHAR(20) NOT NULL,
    nombres VARCHAR(150) NOT NULL,
    apellidos VARCHAR(150) NOT NULL,
    edad INT,
    sexo VARCHAR(10),
    telefono VARCHAR(20),
    direccion TEXT,
    fecha_consulta TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    motivo_consulta TEXT NOT NULL,
    antecedentes_personales TEXT,
    alergias TEXT,
    presion_arterial VARCHAR(20),
    frecuencia_cardiaca INT,
    temperatura DECIMAL(4,1),
    estado_gingival TEXT,
    caries TEXT,
    movilidad_dental TEXT,
    observaciones_odontologicas TEXT,
    diagnostico_principal TEXT NOT NULL,
    plan_tratamiento TEXT,
    nombre_medico VARCHAR(150) NOT NULL
);

CREATE TABLE IF NOT EXISTS receta (
    id_receta INT AUTO_INCREMENT PRIMARY KEY,
    fecha_emision DATE NOT NULL,
    nombre_paciente VARCHAR(150) NOT NULL,
    dni_paciente VARCHAR(15) NOT NULL,
    medicamento VARCHAR(200) NOT NULL,
    dosis VARCHAR(100) NOT NULL,
    frecuencia VARCHAR(100) NOT NULL,
    duracion VARCHAR(100) NOT NULL,
    indicaciones_adicionales TEXT,
    nombre_medico VARCHAR(150) NOT NULL,
    cmp VARCHAR(50) NOT NULL
);

-- insertar datos de ejemplo en las tablas

INSERT INTO paciente (dni, nombres, telefono, direccion) VALUES
('10000001', 'Mateo Ramírez (TEA leve)', '987654321', 'Av. Los Pinos 123'),
('10000002', 'Valentina Gómez (TDAH)', '912345678', 'Jr. Las Flores 456'),
('10000003', 'Diego Fernández (Síndrome de Down)', '934567890', 'Calle Sol 789'),
('10000004', 'Camila Torres (TEA moderado)', '945678901', 'Av. Luna 321'),
('10000005', 'Gabriel Sánchez (TDAH)', '956789012', 'Jr. Estrella 654'),
('10000006', 'Isabella Ramírez (Síndrome de Down)', '967890123', 'Av. Mar 987'),
('10000007', 'Sebastián Castillo (TEA leve)', '978901234', 'Calle Río 741'),
('10000008', 'Sofía Sánchez (TDAH)', '989012345', 'Av. Bosque 852'),
('10000009', 'Tomás Díaz (Síndrome de Down)', '990123456', 'Jr. Campo 963'),
('10000010', 'Emma Vega (TEA moderado)', '901234567', 'Av. Jardín 147');

INSERT INTO boleta (numero, cliente_nombre, descripcion, fecha, monto) VALUES
('B001', 'Mateo Ramírez', 'Obturación dental adaptada', '2026-07-01', 150.00),
('B002', 'Valentina Gómez', 'Aplicación de flúor', '2026-07-02', 80.00),
('B003', 'Diego Fernández', 'Profilaxis encías', '2026-07-03', 120.00),
('B004', 'Camila Torres', 'Tratamiento restaurador', '2026-07-04', 200.00),
('B005', 'Gabriel Sánchez', 'Sellantes preventivos', '2026-07-05', 90.00),
('B006', 'Isabella Ramírez', 'Evaluación inicial', '2026-07-06', 70.00),
('B007', 'Sebastián Castillo', 'Obturación dental', '2026-07-07', 150.00),
('B008', 'Sofía Sánchez', 'Aplicación de sellantes', '2026-07-08', 100.00),
('B009', 'Tomás Díaz', 'Profilaxis encías', '2026-07-09', 120.00),
('B010', 'Emma Vega', 'Aplicación de flúor', '2026-07-10', 80.00);

INSERT INTO cita (dni, paciente, telefono, correo, tratamiento, costo, fecha, hora) VALUES
('10000001', 'Mateo Ramírez', '987654321', 'mateo@mail.com', 'Obturación dental', 150.00, '2026-07-01', '09:00:00'),
('10000002', 'Valentina Gómez', '912345678', 'valentina@mail.com', 'Aplicación de flúor', 80.00, '2026-07-02', '10:00:00'),
('10000003', 'Diego Fernández', '934567890', 'diego@mail.com', 'Profilaxis encías', 120.00, '2026-07-03', '11:00:00'),
('10000004', 'Camila Torres', '945678901', 'camila@mail.com', 'Tratamiento restaurador', 200.00, '2026-07-04', '12:00:00'),
('10000005', 'Gabriel Sánchez', '956789012', 'gabriel@mail.com', 'Sellantes preventivos', 90.00, '2026-07-05', '13:00:00'),
('10000006', 'Isabella Ramírez', '967890123', 'isabella@mail.com', 'Evaluación inicial', 70.00, '2026-07-06', '14:00:00'),
('10000007', 'Sebastián Castillo', '978901234', 'sebastian@mail.com', 'Obturación dental', 150.00, '2026-07-07', '15:00:00'),
('10000008', 'Sofía Sánchez', '989012345', 'sofia@mail.com', 'Aplicación de sellantes', 100.00, '2026-07-08', '16:00:00'),
('10000009', 'Tomás Díaz', '990123456', 'tomas@mail.com', 'Profilaxis encías', 120.00, '2026-07-09', '17:00:00'),
('10000010', 'Emma Vega', '901234567', 'emma@mail.com', 'Aplicación de flúor', 80.00, '2026-07-10', '18:00:00');

INSERT INTO historia_clinica 
(dni, nombres, apellidos, edad, sexo, telefono, direccion, motivo_consulta, antecedentes_personales, alergias, presion_arterial, frecuencia_cardiaca, temperatura, estado_gingival, caries, movilidad_dental, observaciones_odontologicas, diagnostico_principal, plan_tratamiento, nombre_medico)
VALUES
('10000001','Mateo','Ramírez',8,'M','987654321','Av. Los Pinos 123','Dolor en muela','TEA leve','Ninguna','100/65',90,36.8,'Encías inflamadas','Caries en molar','Leve','Ansiedad durante consulta','Caries dental','Obturación adaptada','Dra. Valeria Torres'),
('10000002','Valentina','Gómez',7,'F','912345678','Jr. Las Flores 456','Revisión anual','TDAH','Penicilina','95/60',85,37.0,'Encías sanas','Sin caries','Normal','Distracción durante examen','Control preventivo','Aplicación de flúor','Dr. José Pérez'),
('10000003','Diego','Fernández',9,'M','934567890','Calle Sol 789','Sangrado encías','Síndrome de Down','Ninguna','105/70',88,36.5,'Encías sangrantes','Caries incipiente','Leve','Cooperación limitada','Gingivitis','Profilaxis y educación','Dra. Carla Ruiz'),
('10000004','Camila','Torres',6,'F','945678901','Av. Luna 321','Dolor al masticar','TEA moderado','Ninguna','98/65',92,37.2,'Encías inflamadas','Caries profunda','Moderada','Uso de pictogramas','Caries avanzada','Tratamiento restaurador','Dr. Luis Herrera'),
('10000005','Gabriel','Sánchez',10,'M','956789012','Jr. Estrella 654','Revisión ortodoncia','TDAH','Ninguna','100/68',89,36.9,'Encías sanas','Sin caries','Normal','Inquietud en sillón','Maloclusión leve','Seguimiento ortodóntico','Dra. Andrea López'),
('10000006','Isabella','Ramírez',5,'F','967890123','Av. Mar 987','Primera consulta','Síndrome de Down','Ninguna','95/60',95,37.1,'Encías sanas','Sin caries','Normal','Necesita acompañamiento constante','Evaluación inicial','Aplicación de flúor','Dr. Martín Díaz'),
('10000007','Sebastián','Castillo',7,'M','978901234','Calle Río 741','Dolor dental','TEA leve','Ninguna','102/66',90,36.7,'Encías inflamadas','Caries en incisivo','Leve','Uso de reforzadores positivos','Caries dental','Obturación','Dra. Valeria Torres'),
('10000008','Sofía','Sánchez',8,'F','989012345','Av. Bosque 852','Revisión preventiva','TDAH','Ninguna','97/62',87,36.8,'Encías sanas','Sin caries','Normal','Distracción frecuente','Control preventivo','Aplicación de sellantes','Dr. José Pérez'),
('10000009','Tomás','Díaz',9,'M','990123456','Jr. Campo 963','Dolor en encía','Síndrome de Down','Ninguna','104/70',85,37.0,'Encías inflamadas','Caries leve','Leve','Lenguaje sencillo','Gingivitis','Profilaxis y educación','Dra. Carla Ruiz');