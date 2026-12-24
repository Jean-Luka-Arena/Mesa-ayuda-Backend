CREATE TABLE incidente (
  codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  titulo VARCHAR(150) NOT NULL,
  descripcion TEXT NOT NULL,
  severidad VARCHAR(2) NOT NULL CHECK (severidad IN ('S1','S2','S3')),
  estado VARCHAR(10) NOT NULL CHECK (estado IN ('ABIERTO','EN_CURSO','RESUELTO','CERRADO')),
  origen VARCHAR(15) CHECK (origen IN ('PRODUCTO_BASE','IMPLEMENTACION')),
  cliente_codigo BIGINT NOT NULL,
  producto_codigo VARCHAR(50) NOT NULL,
  version_numero VARCHAR(30) NOT NULL,
  empleado_legajo VARCHAR(30),
  fecha_registro TIMESTAMPTZ NOT NULL,
  vence_respuesta TIMESTAMPTZ NOT NULL,
  vence_resolucion TIMESTAMPTZ NOT NULL,
  fecha_primera_respuesta TIMESTAMPTZ,
  fecha_resolucion TIMESTAMPTZ
);

CREATE TABLE evento_historial (
  id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  incidente_codigo BIGINT NOT NULL REFERENCES incidente(codigo),
  tipo VARCHAR(20) NOT NULL,
  detalle TEXT,
  autor VARCHAR(50) NOT NULL,
  fecha TIMESTAMPTZ NOT NULL
);
