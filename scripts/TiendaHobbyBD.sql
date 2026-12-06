DROP DATABASE IF EXISTS TiendaHobbyBD;
CREATE DATABASE TiendaHobbyBD CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE TiendaHobbyBD;

-- Catálogo de tipos
CREATE TABLE tipo_producto (
                               id_tipo      INT          NOT NULL,
                               descripcion  VARCHAR(30)  NOT NULL,
                               CONSTRAINT pk_tipo_producto PRIMARY KEY (id_tipo),
                               CONSTRAINT uq_tipo_producto_descripcion UNIQUE (descripcion)
);

-- plataforma, clasificacion se usan solo para Videojuego;
-- almacenamiento se usa solo para Consola.
-- tipo se usa solo para Accesorio
-- condicion se usa para Consola y Accesorio

CREATE TABLE proveedor (
                           rut           VARCHAR(12)  NOT NULL,
                           razon_social  VARCHAR(100) NOT NULL,
                           telefono      VARCHAR(9)   NOT NULL,
                           ciudad        VARCHAR(50)  NOT NULL,

                           CONSTRAINT pk_proveedor PRIMARY KEY (rut)
);

CREATE TABLE producto (
                          codigo                VARCHAR(10)   NOT NULL,
                          id_tipo               INT           NOT NULL,
                          nombre_producto       VARCHAR(80)   NOT NULL,
                          marca                 VARCHAR(50)   NOT NULL,
                          anno_lanzamiento      INT           NOT NULL,
                          stock                 INT           NULL,
                          precio                DECIMAL(10,2) NOT NULL,
                          estado                VARCHAR(20)   NOT NULL DEFAULT 'En bodega',
                          rut_proveedor         VARCHAR(12)   NOT NULL,
                          plataforma            VARCHAR(80)   NULL,
                          clasificacion         VARCHAR(15)   NULL,
                          almacenamiento        INT           NULL,
                          condicion             VARCHAR(20)   NULL,
                          tipo_periferico       VARCHAR(40)   NULL,

                          CONSTRAINT pk_producto PRIMARY KEY (codigo),
                          CONSTRAINT fk_producto_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_producto (id_tipo),
                          CONSTRAINT fk_producto_proveedor FOREIGN KEY (rut_proveedor) REFERENCES proveedor (rut),
                          CONSTRAINT ck_producto_anno_lanzamiento CHECK (anno_lanzamiento >= 2000),
                          CONSTRAINT ck_producto_estado CHECK (estado IN('En bodega', 'En vitrina', 'Reservado', 'Vendido')),
                          CONSTRAINT ck_producto_plataforma CHECK (plataforma IN('PS5','Xbox Series', 'Switch', 'PC')),
                          CONSTRAINT ck_producto_clasificacion CHECK (clasificacion IN('Todo público', '+12', '+16', '+18')),
                          CONSTRAINT ck_producto_almacenamiento CHECK (almacenamiento BETWEEN 32 AND 2000),
                          CONSTRAINT ck_producto_condicion CHECK (condicion IN('Nueva', 'Reacondicionada', 'Usada')),
                          CONSTRAINT ck_producto_tipo_periferico CHECK (tipo_periferico IN('Control', 'Audífonos', 'Teclado', 'Otro'))
);

-- Datos iniciales
INSERT INTO tipo_producto (id_tipo, descripcion) VALUES (1, 'Videojuego');
INSERT INTO tipo_producto (id_tipo, descripcion) VALUES (2, 'Consola');
INSERT INTO tipo_producto (id_tipo, descripcion) VALUES (3, 'Accesorio');'Accesorio');