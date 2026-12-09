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
    contacto VARCHAR2(9) NOT NULL,
    correo VARCHAR2(100) NOT NULL UNIQUE
);

CREATE TABLE instrumento (
    id NUMBER(4) GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigo VARCHAR2(7) NOT NULL UNIQUE,
    estado VARCHAR2(20) NOT NULL CHECK (estado IN ('RECIBIDO', 'EN CALIBRACION', 'LISTO', 'ENTREGADO')),
    modelo VARCHAR2(15) NOT NULL,
    marca VARCHAR2(20) NOT NULL,
    anio_fabricacion NUMBER(4) NOT NULL CHECK (anio_fabricacion BETWEEN 1920 AND 2026),
    costo_base NUMBER(10) NOT NULL CHECK (costo_base > 0),
    tipo_instrumento VARCHAR2(20) NOT NULL CHECK (tipo_instrumento IN ('GUITARRA', 'TECLADO', 'PERCUSION')),
    id_musico NUMBER(4) NOT NULL,
    CONSTRAINT fk_instrumento_musico
    FOREIGN KEY(id_musico) REFERENCES musico(id)
);

CREATE TABLE guitarra (
    id NUMBER(4) PRIMARY KEY,
    cuerdas NUMBER(2) NOT NULL,
    tipo_guitarra VARCHAR2(20) NOT NULL,
    CONSTRAINT fk_guitarra_instrumento
    FOREIGN KEY (id) REFERENCES instrumento(id)
);

CREATE TABLE teclado (
    id NUMBER(4) PRIMARY KEY,
    teclas NUMBER(2) NOT NULL,
    tipo_accion VARCHAR2(15) NOT NULL,
    CONSTRAINT fk_teclado_instrumento
    FOREIGN KEY (id) REFERENCES instrumento(id)
);

CREATE TABLE percusion (
    id NUMBER(4) PRIMARY KEY,
    cantidad_piezas NUMBER(2) NOT NULL CHECK (cantidad_piezas BETWEEN 1 AND 12),
    tipo_parche VARCHAR2(10) NOT NULL,
    CONSTRAINT fk_percusion_instrumento
    FOREIGN KEY (id) REFERENCES instrumento(id)
);

INSERT INTO musico (rut, nombre, apellido, contacto, correo) VALUES ('11.111.111-1', 'Juan', 'Mosquera', '912345678', 'mosquerajuan@ejemplo.com');
INSERT INTO musico (rut, nombre, apellido, contacto, correo) VALUES ('22.222.222-2', 'Anita', 'Gonzales', '908712345', 'anigonzales@ejemplo.com');
INSERT INTO musico (rut, nombre, apellido, contacto, correo) VALUES ('33.333.333-3', 'Maxi', 'Rojas', '995135728', 'maxitorjs@ejemplo.com');

INSERT INTO instrumento (codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) VALUES ('INS-001', 'ENTREGADO', 'tg520', 'Tagima', 2017, 260000, 'GUITARRA', 1);
INSERT INTO instrumento (codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) VALUES ('INS-002', 'EN CALIBRACION', 'Stage Custom', 'Yamaha', 2020, 960000, 'PERCUSION', 3);
INSERT INTO instrumento (codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) VALUES ('INS-003', 'RECIBIDO', 'CTK-3500', 'Casio', 2016, 190000, 'TECLADO', 2);

INSERT INTO guitarra (id, cuerdas, tipo_guitarra) VALUES (1, 6, 'Electrica');
INSERT INTO teclado (id, teclas, tipo_accion) VALUES (2, 61, 'Semipesada');
INSERT INTO percusion (id, cantidad_piezas, tipo_parche) VALUES (3  , 7, 'Remo');

COMMIT;