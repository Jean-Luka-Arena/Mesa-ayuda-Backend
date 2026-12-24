# Minuta de Reunión: Relevamiento Operativo (Soporte, Proyectos e Implementaciones)

## Fecha y hora
- 2026-09-17 19:00 ART

## Lugar o medio
- Clase sincrónica / Entrevista profunda de procesos (Simulación de rol)

## Participantes
- Fernando Soluzzia (Gerente de Operaciones y Socio Minoritario - Docente en rol)
- Tomás Bruneleski (Product Owner)
- Integrantes del Squad de Ingeniería

## Objetivo
- Relevar los puntos de dolor operativos, las reglas de negocio de soporte al cliente, la gestión de proyectos y la imputación de horas.

## Hallazgos
- **Dolores en Gestión de Proyectos (Desarrollo e Implementaciones):**
  - Se utilizan planillas de cálculo personales y desconectadas; las estimaciones suelen ser excesivamente optimistas.
  - No hay detección temprana de desvíos en el cronograma.
  - Falta un registro estandarizado de horas trabajadas (timesheets), lo que impide calcular costos laborales reales y facturar contratos por "tiempo y materiales".
- **Dolores en Soporte y Mesa de Ayuda:**
  - Falta de un punto único de entrada para incidentes y tickets.
  - Incumplimiento de compromisos de atención y falta de trazabilidad cuando un ticket pasa a desarrollo o implementaciones.
- **Diferenciación conceptual en Implementaciones:**
  - *Parametrización:* Configuraciones estándar que no modifican el código base del producto.
  - *Customización:* Desarrollos a medida para un cliente específico que luego deben evaluarse para sumarse al producto estándar.

## Decisiones
- La plataforma debe contemplar soporte para proyectos bajo dos modalidades contractuales: precio cerrado y tiempo/materiales (requiriendo registro estricto de horas).
- Soporte debe clasificar obligatoriamente los incidentes en 3 niveles de severidad con tiempos máximos vinculantes.

## Confirmaciones
- **Reglas de negocio explícitas para SLA de Soporte:**
  - *Severidad 1 (S1 - Crítica):* Máximo 1 hora para primera respuesta; máximo 3 días para resolución.
  - *Severidad 2 (S2 - Media):* Máximo 4 horas para primera respuesta; máximo 7 días para resolución.
  - *Severidad 3 (S3 - Baja):* Máximo 1 día hábil para primera respuesta; máximo 30 días para resolución.

## Compromisos asumidos
- **Squad:** Incorporar las reglas de SLA y la distinción de operadores en el Onion Model y en el organigrama operativo.
- **Squad:** Formalizar el recorte del módulo para la Entrega 1 y alinear con el PO los artefactos de la Iteración 2 (Historias de Dominio).

## Pendientes
- Acordar con el PO el módulo definitivo que desarrollará el squad para iniciar el modelado en Egon durante la Iteración 2.