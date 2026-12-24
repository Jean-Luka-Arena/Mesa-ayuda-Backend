# Visión del módulo

## Nombre del módulo
Mesa de Ayuda (Soporte) de la Plataforma PSA.

## Problema u oportunidad
No existe un punto único de entrada para incidentes y tickets, se incumplen compromisos de atención y se pierde la trazabilidad cuando un ticket pasa a Desarrollo o a Implementaciones (minuta 2026-09-17-03). Los clientes terminan escalando reclamos al CEO (minuta 2026-09-14-02) y Finanzas se entera tarde de los incumplimientos que generan multas (minuta 2026-09-24-06).

## Resumen ejecutivo
El módulo centraliza los incidentes de los clientes, los asocia a la versión del producto que usan, controla los plazos de cada severidad, avisa antes del incumplimiento y conserva el historial completo de cada caso.

## Alcance del MVP
- Registro de incidentes con cliente, producto, versión y severidad (S1, S2, S3).
- Cola priorizada según severidad y SLA.
- Asignación de responsable, primera respuesta, resolución y cierre.
- Historial de cada incidente.

## Fuera de alcance
- Cálculo y pago de multas (la regla de cálculo no está definida).
- Imputación de horas a incidentes.
- Creación automática de tareas o proyectos en Implementaciones.
- Carga de incidentes por el propio cliente, autenticación real y adjuntos.
- Contratos de soporte: el MVP aplica los mismos plazos a todos los clientes.

## Funcionalidades principales
1. Registro y clasificación de incidentes.
2. Control de SLA de primera respuesta y de resolución.
3. Derivación según el origen: producto base o implementación.
4. Alertas preventivas e informe de incumplimientos.

## Interacciones con otros módulos

| Módulo | Interacción |
|---|---|
| Productos | El frontend obtiene productos, versiones y clientes por versión |
| Implementaciones | El frontend obtiene los empleados para asignar responsables |
| Desarrollo | Recibe los incidentes originados en el producto base (sin integración en el MVP) |
| Finanzas | Usará el informe de incumplimientos (sin integración en el MVP) |

## Criterios de éxito del MVP
- Todo incidente queda registrado en un solo lugar, con responsable e historial.
- Los incidentes por vencer y vencidos se distinguen a simple vista.
- Las historias priorizadas pasan sus escenarios de aceptación.
