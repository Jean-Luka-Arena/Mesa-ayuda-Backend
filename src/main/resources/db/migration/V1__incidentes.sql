CREATE TABLE incidente (
  codigo BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  titulo VARCHAR(150) NOT NULL,
  descripcion VARCHAR(4000) NOT NULL,
  severidad VARCHAR(2) NOT NULL CHECK (severidad IN ('S1','S2','S3')),
  estado VARCHAR(10) NOT NULL CHECK (estado IN ('ABIERTO','EN_CURSO','RESUELTO','CERRADO')),
  origen VARCHAR(15) CHECK (origen IN ('PRODUCTO_BASE','IMPLEMENTACION')),
  cliente_codigo BIGINT NOT NULL,
  producto_codigo VARCHAR(50) NOT NULL,
  version_numero VARCHAR(30) NOT NULL,
  empleado_legajo VARCHAR(30),
  fecha_registro TIMESTAMP WITH TIME ZONE NOT NULL,
  vence_respuesta TIMESTAMP WITH TIME ZONE NOT NULL,
  vence_resolucion TIMESTAMP WITH TIME ZONE NOT NULL,
  fecha_primera_respuesta TIMESTAMP WITH TIME ZONE,
  fecha_resolucion TIMESTAMP WITH TIME ZONE
);

CREATE TABLE evento_historial (
  id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  incidente_codigo BIGINT NOT NULL REFERENCES incidente(codigo),
  tipo VARCHAR(20) NOT NULL,
  detalle VARCHAR(1000),
  autor VARCHAR(50) NOT NULL,
  fecha TIMESTAMP WITH TIME ZONE NOT NULL
);
