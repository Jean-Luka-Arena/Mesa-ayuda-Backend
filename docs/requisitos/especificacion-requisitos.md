# Especificación de requisitos

## Objetivo y alcance
### Sistema a construir
Backend de Mesa de Ayuda: API para registrar, priorizar y seguir incidentes, integrada al frontend de la plataforma.
### Alcance inicial
El definido en la [visión](../vision/vision-modulo.md).
### Supuestos relevantes
- **S-01.** Los plazos en días son corridos. Un día hábil es de lunes a viernes, sin contemplar feriados.
- **S-02.** El incidente pasa a "por vencer" al consumir el 80 % del plazo.
- **S-03.** El origen (producto base o implementación) lo clasifica el analista de soporte.
- **S-04.** Los horarios se calculan en la zona de Argentina.

## Requisitos funcionales

| ID | El sistema debe | Fuente |
|---|---|---|
| RF-01 | Registrar incidentes en un punto único | Minuta 03 |
| RF-02 | Clasificarlos en tres severidades | Minuta 03 |
| RF-03 | Controlar el plazo de primera respuesta y el de resolución | Minuta 03 |
| RF-04 | Listarlos según prioridad | Minutas 01 y 03 |
| RF-05 | Asignar un responsable | Minuta 03 |
| RF-06 | Conservar el historial de cada incidente | Minuta 03 |
| RF-07 | Registrar el origen y la derivación | Minuta 05 |
| RF-08 | Alertar antes de un incumplimiento | Minuta 06 |
| RF-09 | Informar los SLA incumplidos | Minuta 06 |

## Requisitos no funcionales
- **RNF-01.** API REST sobre HTTPS, documentada con OpenAPI (minuta 01).
- **RNF-02.** Backend, base de datos y despliegue independientes.
- **RNF-03.** CORS restringido al origen del frontend.
- **RNF-04.** Credenciales solo en variables de entorno.
- **RNF-05.** Las fechas se guardan en UTC.

## Reglas de negocio
- **RN-01.** Un incidente requiere cliente, producto, versión, título, descripción y severidad.
- **RN-02.** El cliente debe usar la versión indicada.
- **RN-03.** Plazos, contados desde el registro (minuta 03):

| Severidad | Primera respuesta | Resolución |
|---|---|---|
| S1 (crítica) | 1 hora | 3 días |
| S2 (media) | 4 horas | 7 días |
| S3 (baja) | 1 día hábil | 30 días |

- **RN-04.** Orden de la cola: severidad y, a igual severidad, el vencimiento pendiente más próximo. Sin filtro de estado, solo incluye incidentes ABIERTO y EN_CURSO.
- **RN-05.** Estados: ABIERTO → EN_CURSO → RESUELTO → CERRADO. Un RESUELTO puede volver a EN_CURSO; un CERRADO no cambia.
- **RN-06.** Para pasar a EN_CURSO se necesita un responsable.
- **RN-07.** La primera respuesta se registra una sola vez.
- **RN-08.** Un plazo está incumplido si el hito ocurrió después del vencimiento, o si venció sin que ocurriera.
- **RN-09.** El historial no se edita ni se borra.
- **RN-10.** La severidad solo puede cambiar antes de la resolución; los vencimientos se recalculan desde el registro.

## Dudas abiertas

| ID | Duda | Consultar a |
|---|---|---|
| D-01 | Hay un comentario de "24 o 48 horas" para responder un S1 (minuta 06). Se mantiene 1 hora | Operaciones |
| D-02 | Umbral y destinatarios de las alertas | Finanzas |
| D-03 | Cálculo de las multas | Finanzas |
| D-04 | Criterio para clasificar el origen | Operaciones e Implementaciones |
| D-05 | ¿Los plazos dependen del contrato de soporte? | Finanzas |
