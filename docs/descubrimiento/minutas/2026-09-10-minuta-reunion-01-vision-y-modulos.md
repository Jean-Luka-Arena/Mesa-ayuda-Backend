# Minuta de Reunión: Visión del Producto y Módulos de la Plataforma

## Fecha y hora
- 2026-09-10 19:00 ART

## Lugar o medio
- Clase sincrónica / Taller de Requisitos (Simulación de rol)

## Participantes
- Tomás Bruneleski (Product Owner - Docente en rol)
- Leonardo (Program Manager / Consultor metodológico - Docente en rol)
- Integrantes del Squad de Ingeniería

## Objetivo
- Relevar la visión estratégica del nuevo producto de PSA, entender la estrategia de lanzamiento y relevar la arquitectura modular propuesta para la plataforma unificada.

## Hallazgos
- **Problema de fondo (Esencia):** PSA opera con herramientas heterogéneas y silos de información que impiden una visión consolidada de clientes, proyectos y soporte.
- **Estrategia "Eat Your Own Dog Food":** La plataforma se desarrollará primero para resolver el desorden operativo interno de PSA; una vez validada, se empaquetará como producto comercializable para empresas cliente medianas y grandes.
- **Arquitectura prevista:** Aplicación web con backend desacoplado, acceso integral mediante APIs estructuradas y diseño preparado para interactuar con agentes inteligentes/IA. No se admiten parches sobre código legado.
- **Descomposición modular preliminar planteada por el PO:**
  1. *Proyectos:* Planificación en fases/iteraciones, seguimiento de tareas y gestión de riesgos.
  2. *Soporte:* Recepción de reclamos, categorización por severidad, control de SLA y derivación.
  3. *Recursos:* Carga de partes de horas (timesheets) y gestión de licencias.
  4. *Ventas:* Pipeline comercial y gestión de prospectos/cuentas.
  5. *Finanzas:* Flujo de fondos, rentabilidad e imputación de costos laborales.
  6. *Marketing:* Campañas y captación de leads.
  7. *Productos:* Roadmaps, requerimientos y releases.
  8. *Implementaciones:* Parametrizaciones estándar y customizaciones a medida para clientes.

## Decisiones
- El producto se abordará de forma modular desde cero bajo una concepción cloud native.
- El alcance definitivo del MVP se negociará exclusivamente con el Product Owner (Tomás Bruneleski), actuando como árbitro entre las demandas de las gerencias.

## Confirmaciones
- El foco de la fase de inicio es el descubrimiento de la esencia del problema antes de plantear interfaces definitivas o código backend.
- Cada squad trabajará sobre un módulo asignado o validado por el PO.

## Compromisos asumidos
- **Squad:** Consolidar el registro de interesados inicial y preparar las preguntas para las entrevistas con Dirección y Operaciones.
- **PO:** Facilitar el relevamiento con los gerentes de área y coordinar el recorte del backlog inicial.

## Pendientes
- Entrevistar al CEO (Juan Zeo) para relevar dolores a nivel dirección y expectativas de negocio.
- Entrevistar al Gerente de Operaciones (Fernando Soluzzia) para profundizar en los flujos operativos de soporte y proyectos.