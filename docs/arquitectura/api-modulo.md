# API del módulo

## Alcance
REST y JSON, para las historias priorizadas. Las escrituras exigen `X-Usuario-Codigo`, que se guarda como autor. No es autenticación.

## Endpoints

| Método | Ruta | Historia |
|---|---|---|
| GET | `/api/health` | Operación |
| POST | `/api/incidentes` | HU-01 |
| GET | `/api/incidentes?estado=&severidad=` | HU-02 |
| GET | `/api/incidentes/{codigo}` | HU-03 |
| GET | `/api/incidentes/{codigo}/historial` | HU-03 |
| PUT | `/api/incidentes/{codigo}/responsable` | HU-04 |
| POST | `/api/incidentes/{codigo}/primera-respuesta` | HU-05 |
| PUT | `/api/incidentes/{codigo}/estado` | HU-06 |

## Contratos principales

Alta (`201`):
```json
{
  "clienteCodigo": 1,
  "productoCodigo": "1",
  "versionNumero": "2.0",
  "titulo": "No se pueden exportar reportes",
  "descripcion": "La exportación devuelve un error.",
  "severidad": "S2"
}
```
La respuesta agrega `codigo`, `estado`, `fechaRegistro`, `venceRespuesta`, `venceResolucion`, `slaRespuesta` y `slaResolucion` (`EN_PLAZO`, `POR_VENCER`, `CUMPLIDO` o `INCUMPLIDO`).

Otros cuerpos: `{"empleadoLegajo":"1001"}`, `{"detalle":"texto"}` para la primera respuesta y `{"estado":"EN_CURSO"}`.

## Errores y validaciones

| Código | Caso |
|---|---|
| 400 | Dato faltante o inválido |
| 404 | Incidente inexistente |
| 409 | Transición no permitida, falta responsable o respuesta repetida |

Formato: `{"error":"mensaje"}`

## Decisiones abiertas
Confirmar los tipos de `clienteCodigo`, `productoCodigo` y `versionNumero` contra el OpenAPI de Productos.
