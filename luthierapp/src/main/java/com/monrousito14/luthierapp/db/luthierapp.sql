DROP TABLE musico CASCADE CONSTRAINTS;
DROP TABLE instrumento CASCADE CONSTRAINTS;
DROP TABLE guitarra CASCADE CONSTRAINTS;
DROP TABLE teclado CASCADE CONSTRAINTS;
DROP TABLE percusion CASCADE CONSTRAINTS;

CREATE TABLE musico (
    id NUMBER(4) GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    rut VARCHAR2(12) NOT NULL UNIQUE,
    nombre VARCHAR2(20) NOT NULL,
    apellido VARCHAR2(20) NOT NULL,
    telefono VARCHAR2(9) NOT NULL,
    correo VARCHAR2(100) NOT NULL UNIQUE
);

CREATE TABLE instrumento (
    id NUMBER(4) GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigo VARCHAR2(7) NOT NULL UNIQUE,
    estado VARCHAR2(20) NOT NULL CHECK (estado IN ('RECIBIDO', 'EN_CALIBRACION', 'LISTO', 'ENTREGADO')),
    modelo VARCHAR2(15) NOT NULL,
    marca VARCHAR2(20) NOT NULL,
    anio_fabricacion NUMBER(4) NOT NULL CHECK (anio_fabricacion >= 1900),
    costo_base NUMBER(10) NOT NULL CHECK (costo_base BETWEEN 5000 AND 100000),
    tipo_instrumento VARCHAR2(20) NOT NULL CHECK (tipo_instrumento IN ('GUITARRA', 'TECLADO', 'PERCUSION')),
    id_musico NUMBER(4) NOT NULL,
    CONSTRAINT fk_instrumento_musico
    FOREIGN KEY(id_musico) REFERENCES musico(id)
);

CREATE TABLE guitarra (
    id NUMBER(4) PRIMARY KEY,
    cuerdas NUMBER(2) NOT NULL CHECK (cuerdas IN (6,7,12)),
    tipo_guitarra VARCHAR2(20) NOT NULL CHECK (tipo_guitarra IN ('Acústica', 'Eléctrica', 'Clásica')),
    CONSTRAINT fk_guitarra_instrumento
    FOREIGN KEY (id) REFERENCES instrumento(id)
);

CREATE TABLE teclado (
    id NUMBER(4) PRIMARY KEY,
    teclas NUMBER(2) NOT NULL CHECK (teclas IN (25,49,61,76,88)),
    tipo_accion VARCHAR2(15) NOT NULL CHECK (tipo_accion IN ('Sin peso', 'Semipesada', 'Pesada')),
    CONSTRAINT fk_teclado_instrumento
    FOREIGN KEY (id) REFERENCES instrumento(id)
);

CREATE TABLE percusion (
    id NUMBER(4) PRIMARY KEY,
    cantidad_piezas NUMBER(2) NOT NULL CHECK (cantidad_piezas BETWEEN 1 AND 12),
    tipo_parche VARCHAR2(10) NOT NULL CHECK (tipo_parche IN ('Sintético', 'Natural')),
    CONSTRAINT fk_percusion_instrumento
    FOREIGN KEY (id) REFERENCES instrumento(id)
);

INSERT INTO musico (rut, nombre, apellido, telefono, correo) VALUES ('11.111.111-1', 'Ana', 'Soto', '912345678', 'anasoto@ejemplo.com');
INSERT INTO musico (rut, nombre, apellido, telefono, correo) VALUES ('22.222.222-2', 'Luis', 'Vera', '908712345', 'luisvera@ejemplo.com');
INSERT INTO musico (rut, nombre, apellido, telefono, correo) VALUES ('33.333.333-3', 'Carla', 'Ruiz', '995135728', 'carlaruiz@ejemplo.com');

INSERT INTO instrumento (codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) VALUES ('INS-001', 'RECIBIDO', 'Stratocaster', 'Fender', 2020, 25000, 'GUITARRA', 1);
INSERT INTO instrumento (codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) VALUES ('INS-002', 'EN_CALIBRACION', 'P-125', 'Yamaha', 2021, 30000, 'TECLADO', 2);
INSERT INTO instrumento (codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) VALUES ('INS-003', 'LISTO', 'Export', 'Pearl', 2022, 12000, 'PERCUSION', 3);
INSERT INTO instrumento (codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) VALUES ('INS-004', 'ENTREGADO', 'C40', 'Yamaha', 2019, 15000, 'GUITARRA', 1);

INSERT INTO guitarra (id, cuerdas, tipo_guitarra) VALUES (1, 6, 'Acústica');
INSERT INTO guitarra (id, cuerdas, tipo_guitarra) VALUES (4, 6, 'Clásica');

INSERT INTO teclado (id, teclas, tipo_accion) VALUES (2, 88, 'Pesada');

INSERT INTO percusion (id, cantidad_piezas, tipo_parche) VALUES (3, 8, 'Natural');

COMMIT;