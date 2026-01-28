DROP TABLE IF EXISTS FA_ExaBot;
DROP TABLE IF EXISTS FA_Persona;
DROP TABLE IF EXISTS FA_IABot;
DROP TABLE IF EXISTS FA_Etnia;
DROP TABLE IF EXISTS FA_EstadoCivil;
DROP TABLE IF EXISTS FA_Sexo;
DROP TABLE IF EXISTS FA_TipoPersona;

CREATE TABLE FA_TipoPersona (
    IdTipoPersona      INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre             VARCHAR (30) NOT NULL UNIQUE,
    Descripcion        VARCHAR (50) NOT NULL,

    Estado             VARCHAR(1) NOT NULL DEFAULT('A'),
    FechaCreacion      DATETIME DEFAULT(datetime('now', 'localtime')),
    FechaModifica      DATETIME DEFAULT(datetime('now', 'localtime'))
);

CREATE TABLE FA_Sexo (
    IdSexo             INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre             VARCHAR (30) NOT NULL UNIQUE,
    Descripcion        VARCHAR (50) NOT NULL,

    Estado             VARCHAR(1) NOT NULL DEFAULT('A'),
    FechaCreacion      DATETIME DEFAULT(datetime('now', 'localtime')),
    FechaModifica      DATETIME DEFAULT(datetime('now', 'localtime'))
);

CREATE TABLE FA_EstadoCivil (
    IdEstadoCivil      INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre             VARCHAR (30) NOT NULL UNIQUE,
    Descripcion        VARCHAR (50) NOT NULL,

    Estado             VARCHAR(1) NOT NULL DEFAULT('A'),
    FechaCreacion      DATETIME DEFAULT(datetime('now', 'localtime')),
    FechaModifica      DATETIME DEFAULT(datetime('now', 'localtime'))
);

CREATE TABLE FA_Etnia (
    IdEtnia      INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre             VARCHAR (30) NOT NULL UNIQUE,
    Descripcion        VARCHAR (50) NOT NULL,

    Estado             VARCHAR(1) NOT NULL DEFAULT('A'),
    FechaCreacion      DATETIME DEFAULT(datetime('now', 'localtime')),
    FechaModifica      DATETIME DEFAULT(datetime('now', 'localtime'))
);

CREATE TABLE FA_IABot (
    IdIABot            INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre             VARCHAR (30) NOT NULL UNIQUE,
    Descripcion        VARCHAR (50) NOT NULL,

    Estado             VARCHAR(1) NOT NULL DEFAULT('A'),
    FechaCreacion      DATETIME DEFAULT(datetime('now', 'localtime')),
    FechaModifica      DATETIME DEFAULT(datetime('now', 'localtime'))
);

CREATE TABLE FA_Persona (
    IdPersona              INTEGER PRIMARY KEY AUTOINCREMENT,
    IdTipoPersona          INTEGER NOT NULL REFERENCES FA_TipoPersona (IdTipoPersona),
    IdSexo                 INTEGER NOT NULL REFERENCES FA_Sexo (IdSexo),
    IdEstadoCivil          INTEGER NOT NULL REFERENCES FA_EstadoCivil (IdEstadoCivil),
    IdEtnia                INTEGER NOT NULL REFERENCES FA_Etnia (IdEtnia),
    Cedula                 VARCHAR(10) NOT NULL UNIQUE,
    Nombre                 VARCHAR(50) NOT NULL,
    Apellido               VARCHAR(50) NOT NULL,

    Estado                 VARCHAR(1) NOT NULL DEFAULT('A'),
    FechaCreacion          DATETIME DEFAULT(datetime('now', 'localtime')),
    FechaModifica          DATETIME DEFAULT(datetime('now', 'localtime'))
);

CREATE TABLE FA_ExaBot (
    IdExaBot           INTEGER PRIMARY KEY AUTOINCREMENT,
    IdIABot            INTEGER NOT NULL REFERENCES FA_IABot (IdIABot),
    IdPersona          INTEGER NOT NULL REFERENCES FA_Persona (IdPersona),
    Nombre             VARCHAR (30) NOT NULL,
    Serie              VARCHAR (30) NOT NULL UNIQUE,
    
    Estado             VARCHAR(1) NOT NULL DEFAULT('A'),
    FechaCreacion      DATETIME DEFAULT(datetime('now', 'localtime')),
    FechaModifica      DATETIME DEFAULT(datetime('now', 'localtime'))
);

-- Poblar Tablar
INSERT INTO FA_TipoPersona (Nombre, Descripcion)
VALUES
    ('Soldado', 'Tipo Persona 1'),
    ('Mecanico', 'Tipo Persona 2'),
    ('Experto Ingles', 'Tipo Persona 3'),
    ('Experto Español', 'Tipo Persona 4')
;

INSERT INTO FA_Sexo (Nombre, Descripcion)
VALUES
    ('Masculino', 'Tipo Sexualidad 1'),
    ('Femenino', 'Tipo Sexualidad 2'),
    ('Hibrido', 'Tipo Sexualidad 3'),
    ('Asexual', 'Tipo Sexualidad 4')
;

INSERT INTO FA_EstadoCivil (Nombre, Descripcion)
VALUES
    ('Soltero', 'Tipo Estado Civil 1'),
    ('Casado', 'Tipo Estado Civil 2'),
    ('Divorciado', 'Tipo Estado Civil 3'),
    ('Viudo', 'Tipo Estado Civil 4')
;

INSERT INTO FA_Etnia (Nombre, Descripcion)
VALUES
    ('Blanco', 'Tipo de etnia 1'),  
    ('Negro', 'Tipo de etnia 2'),   
    ('Mestizo', 'Tipo de etnia 3'), 
    ('Indigena', 'Tipo de etnia 4')
;

INSERT INTO FA_IABot (Nombre, Descripcion)
VALUES 
    ('IA-RUSO', 'Inteligencia artificial')
;

INSERT INTO FA_Persona (IdTipoPersona, IdSexo, IdEstadoCivil, IdEtnia, Cedula, Nombre, Apellido)
VALUES
    (1, 1, 1, 3, '1756172894', 'Erick', 'Chicaiza'),
    (2, 4, 1, 1, '1726439534', 'Santiago', 'Guzmán'),
    (3, 2, 2, 3, '1646143254', 'Sofía', 'Rojas'),
    (4, 3, 1, 2, '1854613155', 'Laura', 'Macías')
;

INSERT INTO FA_ExaBot (IdIABot, IdPersona, Nombre, Serie) 
VALUES 
    (1, 1, 'Exabot_1', 'Serie E1'),
    (1, 3, 'Exabot_2', 'Serie E2'),
    (1, 4, 'Exabot_3', 'Serie E3'),
    (1, 2, 'Exabot_4', 'Serie E4')
;

-- view

DROP VIEW IF EXISTS FA_vwExaBot;

CREATE VIEW FA_vwExaBot AS
SELECT 
    -- Datos del ExaBot
    eb.IdExaBot,
    eb.Nombre AS ExaBotNombre,
    eb.Serie,
    
    -- Datos de la IA
    ia.Nombre AS IANombre,
    
    -- Datos de la Persona
    p.IdPersona,
    p.Cedula,
    p.Nombre AS PersonaNombre,
    p.Apellido AS PersonaApellido,
    
    -- Detalles de la Persona (Nombres en lugar de IDs)
    tp.Nombre AS TipoPersona,
    s.Nombre  AS Sexo,
    ec.Nombre AS EstadoCivil,
    et.Nombre AS Etnia,
    
    -- Metadatos (Importante para el DataHelper)
    eb.Estado,
    eb.FechaCreacion,
    eb.FechaModifica

FROM FA_ExaBot eb
JOIN FA_IABot           ia ON eb.IdIABot      = ia.IdIABot
JOIN FA_Persona         p  ON eb.IdPersona    = p.IdPersona
JOIN FA_TipoPersona     tp ON p.IdTipoPersona = tp.IdTipoPersona
JOIN FA_Sexo            s  ON p.IdSexo        = s.IdSexo
JOIN FA_EstadoCivil     ec ON p.IdEstadoCivil = ec.IdEstadoCivil
JOIN FA_Etnia           et ON p.IdEtnia       = et.IdEtnia
WHERE eb.Estado = 'A';

