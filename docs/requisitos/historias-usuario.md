# Historias de usuario

## Backlog

| ID | Historia | Evidencia | Épica |
|---|---|---|---|
| HU-01 | Como Analista de Soporte, quiero registrar un incidente de un cliente, para darle seguimiento en un único lugar | RF-01, RF-02, RN-01 | Gestión |
| HU-02 | Como Gerente de Soporte, quiero ver los incidentes priorizados por severidad y SLA, para atender primero lo urgente | RF-04, RN-03, RN-04 | SLA |
| HU-03 | Como Analista de Soporte, quiero consultar el historial de un incidente, para saber qué se hizo | RF-06, RN-09 | Gestión |
| HU-04 | Como Gerente de Soporte, quiero asignar un responsable, para que cada incidente tenga quién lo atienda | RF-05, RN-06 | Gestión |
| HU-05 | Como Analista de Soporte, quiero registrar la primera respuesta, para controlar ese compromiso | RF-03, RN-07, RN-08 | SLA |
| HU-06 | Como Analista de Soporte, quiero cambiar el estado de un incidente, para reflejar su avance hasta el cierre | RF-03, RN-05 | Gestión |
| HU-07 | Como Analista de Soporte, quiero indicar el origen de un incidente, para derivarlo al área que lo corrige | RF-07, D-04 | Derivación |
| HU-08 | Como Gerente de Soporte, quiero ver los incidentes por vencer, para actuar antes del incumplimiento | RF-08, S-02 | SLA |
| HU-09 | Como Gerente de Administración y Finanzas, quiero un informe de SLA incumplidos, para anticipar multas | RF-09, D-03 | SLA |

## Historias priorizadas
HU-01 a HU-06 forman el circuito completo de un incidente, del registro al cierre. Cada una tiene su `.feature`. HU-07 a HU-09 quedan para la siguiente iteración.

## Criterios de calidad
- Cada historia priorizada tiene un `.feature` 1:1 con `# language: es`.
- No se mezclan historias en un mismo archivo.
