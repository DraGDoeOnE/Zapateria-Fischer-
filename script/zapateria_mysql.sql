DROP DATABASE IF NOT EXISTS zapateriafischer;

CREATE DATABASE zapateriafischer
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE zapateriafischer;

-- 1. Tabla Cliente
CREATE TABLE cliente (
    rut VARCHAR(12) NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    apellido_paterno VARCHAR(60) NOT NULL,
    apellido_materno VARCHAR(60) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    correo VARCHAR(120) NOT NULL,
    CONSTRAINT pk_cliente PRIMARY KEY (rut),
    CONSTRAINT ck_cliente_telefono CHECK (CHAR_LENGTH(telefono) = 9)
);

-- 2. Tabla catálogo de tipos (igual que el profe)
CREATE TABLE tipo_calzado (
    id_tipo INT NOT NULL,
    descripcion VARCHAR(20) NOT NULL, -- Zapatilla, ZapatoFormal, Bota
    CONSTRAINT pk_tipo_calzado PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_calzado_descripcion UNIQUE (descripcion)
);

-- 3. Tabla Calzado
CREATE TABLE calzado (
    codigo VARCHAR(8) NOT NULL,
    id_tipo INT NOT NULL,
    estado VARCHAR(25) NOT NULL,     -- Solicitado, En preparacien, Listo para retiro, Entregado
    marca VARCHAR(20) NOT NULL,      -- Generica, Nacional, Reconocida
    talla INT NOT NULL,              -- 30 a 46
    color VARCHAR(20) NOT NULL,      -- Negro, Blanco, Cafe, Azul, Gris, Rojo
    material VARCHAR(20) NOT NULL,   -- Cuero, Sintetico, Tela
    rut_cliente VARCHAR(12) NOT NULL,
    CONSTRAINT pk_calzado PRIMARY KEY (codigo),
    CONSTRAINT fk_calzado_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_calzado (id_tipo),
    CONSTRAINT fk_calzado_cliente FOREIGN KEY (rut_cliente)
        REFERENCES cliente(rut)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT ck_calzado_estado CHECK (estado IN ('Solicitado', 'En preparacion', 'Listo para retiro', 'Entregado')),
    CONSTRAINT ck_calzado_marca CHECK (marca IN ('Generica', 'Nacional', 'Reconocida')),
    CONSTRAINT ck_calzado_talla CHECK (talla BETWEEN 30 AND 46),
    CONSTRAINT ck_calzado_color CHECK (color IN ('Negro', 'Blanco', 'Cafe', 'Azul', 'Gris', 'Rojo')),
    CONSTRAINT ck_calzado_material CHECK (material IN ('Cuero', 'Sintetico', 'Tela'))
);

-- Datos iniciales
INSERT INTO tipo_calzado (id_tipo, descripcion) VALUES (1, 'Zapatilla');
INSERT INTO tipo_calzado (id_tipo, descripcion) VALUES (2, 'ZapatoFormal');
INSERT INTO tipo_calzado (id_tipo, descripcion) VALUES (3, 'Bota');

-- 4. Tabla Zapatilla
CREATE TABLE zapatilla (
    codigo VARCHAR(8) NOT NULL,
    tipo_uso VARCHAR(20) NOT NULL,       -- Urbana, Running, Deportiva
    amortiguacion VARCHAR(20) NOT NULL,  -- Basica, Aire, Gel
    CONSTRAINT pk_zapatilla PRIMARY KEY (codigo),
    CONSTRAINT fk_zapatilla_calzado FOREIGN KEY (codigo)
        REFERENCES calzado(codigo)
        ON DELETE CASCADE,
    CONSTRAINT ck_zapatilla_uso CHECK (tipo_uso IN ('Urbana', 'Running', 'Deportiva')),
    CONSTRAINT ck_zapatilla_amortiguacion CHECK (amortiguacion IN ('Basica', 'Aire', 'Gel'))
);

-- 5. Tabla ZapatoFormal
CREATE TABLE zapato_formal (
    codigo VARCHAR(8) NOT NULL,
    tipo_cierre VARCHAR(20) NOT NULL,    -- Cordones, Hebilla, Sin cordones
    altura_taco INT NOT NULL,            -- 1 a 8
    CONSTRAINT pk_zapato_formal PRIMARY KEY (codigo),
    CONSTRAINT fk_zapato_formal_calzado FOREIGN KEY (codigo)
         REFERENCES calzado(codigo)
         ON DELETE CASCADE,
    CONSTRAINT ck_zapato_formal_cierre CHECK (tipo_cierre IN ('Cordones', 'Hebilla', 'Sin cordones')),
    CONSTRAINT ck_zapato_formal_taco CHECK (altura_taco BETWEEN 1 AND 8)
);

-- 6. Tabla Bota
CREATE TABLE bota (
    codigo VARCHAR(8) NOT NULL,
    altura_cana VARCHAR(20) NOT NULL,    -- Baja, Media, Alta
    impermeable BOOLEAN NOT NULL,        -- TRUE (Si) / FALSE (No)
    CONSTRAINT pk_bota PRIMARY KEY (codigo),
    CONSTRAINT fk_bota_calzado FOREIGN KEY (codigo)
        REFERENCES calzado(codigo)
        ON DELETE CASCADE,
    CONSTRAINT ck_bota_cana CHECK (altura_cana IN ('Baja', 'Media', 'Alta'))
);