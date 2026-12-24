# Minuta de Reunión: Relevamiento de Administración y Finanzas

## Fecha y hora
- 2026-09-24 (horario a confirmar por el squad)

## Lugar o medio
- Clase sincrónica / Entrevista de descubrimiento (Simulación de rol), con duración aproximada de 18 minutos

## Participantes
- Roberto Ratio (Gerente de Administración y Finanzas - Docente en rol)
- Tomás Bruneleski (Product Owner), quien intervino con una pregunta
- Squads de Ingeniería de la cátedra, entre ellos este squad

## Objetivo
- Relevar qué información necesita Finanzas del nuevo sistema respecto de horas trabajadas, facturación, multas por incumplimiento de SLA y planificación de proyectos.

## Hallazgos
- **Qué hace Finanzas:** gestiona ingresos y egresos para asegurar caja suficiente. Los ingresos provienen de venta de licencias, venta de soporte e implementaciones y proyectos; los costos incluyen sueldos, alquileres y servicios. Falta una fuente unificada de información, y Finanzas no es la excepción.
- **Horas de proyecto no unificadas ni fidedignas:** los proyectos (implementaciones y adaptaciones) se cobran por hora. Hoy Roberto debe pedirle los datos a la gente de Fernando Soluzzia, cruzar quién trabajó, cuántas horas y el costo por hora de cada perfil (junior, semisenior, senior), y sobre ese costo aplicar un markup. El cliente debe poder saber cuántas horas se insumieron en su proyecto.
- **Seguimiento de lo cobrado:** muchos clientes pagan por avance de proyecto y no se puede cobrar hasta tener un entregable. Roberto necesita marcar "hasta aquí está cobrado" y saber qué paquete de horas se está cobrando ahora.
- **Integración con Spring CRM:** los ingresos y egresos ya se registran en el CRM de PSA, que además es el sistema de facturación. El sistema nuevo no debe reemplazarlo sino interactuar con él. Tomás aclaró con Roberto que los "futuros" son los montos por ingresar (a partir de los cuales se genera una factura) y por egresar (orden de pago).
- **Multas por incumplimiento de SLA:** cuando se vende un contrato de soporte, queda asociado a acuerdos de nivel de servicio por severidad de incidente. Si el área responsable no cumple el plazo, PSA debe pagar una multa al cliente. Roberto se entera el último día o dos días después, lo que genera un descalce de caja.
- **Informe de incumplimientos:** necesita un listado de todos los SLA incumplidos con cliente, incidente, severidad, plazo incumplido y monto a pagar.
- **Alertas preventivas:** quiere avisos cuando un incidente está cerca de incumplir el SLA, para poder actuar: contactar a un proveedor, reasignar personas de otros proyectos o mover otras áreas.
- **Carga de horas de toda la plantilla:** toda la gente debe cargar horas. Esto sirve para facturar, para liquidar sueldos (licencias, horas extras al 150% o 200% según corresponda, por ejemplo cuando un proyecto "está en llamas" y se trabaja un fin de semana) y para controlar costos.
- **Distinción de tipos de horas:** las horas deben asignarse al proyecto correcto. Una licencia o un día de examen no se carga al proyecto porque es costo laboral de PSA y no lo paga el cliente.
- **Proyectos internos y costo por producto:** hay proyectos internos, muchas veces de desarrollo de producto, cuyo costo va al producto. Roberto necesita saber cuánto cuesta mejorar y mantener cada producto. Las horas dedicadas a incidentes de un producto se imputan a ese producto: un producto lanzado inmaduro que genera muchos incidentes debe reflejar ese costo.
- **Exportación a MS Project:** no es el enfoque de todos los clientes (muchos trabajan con metodologías ágiles), pero algunos piden tiempos e hitos en formato Microsoft Project. Roberto quiere exportar qué proyectos hay, quién trabaja en ellos y la planificación.
- **Urgencia:** Roberto remarcó que necesitan el sistema pronto.

## Decisiones
- El registro de ingresos y egresos queda en el CRM actual (Spring CRM); el sistema nuevo no lo reemplaza y solo le envía lo facturable y lo pagable.

## Confirmaciones
- La carga de horas es obligatoria para toda la plantilla y no solo para los perfiles técnicos.
- Se aplica un markup sobre el costo de la hora antes de facturar al cliente.
- Las alertas de SLA deben llegar antes del incumplimiento, no después.
- La exportación a MS Project es un requerimiento puntual para los clientes que lo piden, no para todos.
- Para consultas puntuales, Roberto pidió coordinar con Tomás Bruneleski o por mail.

## Compromisos asumidos
- **Roberto Ratio:** disponible para preguntas puntuales a través del PO o por mail.
- **Squad:** incorporar a la especificación la carga de horas, el marcado de horas cobradas, las alertas de SLA, el informe de multas y la exportación a MS Project, y trazarlos contra esta minuta.

## Pendientes
- Definir el umbral de las alertas preventivas (qué porcentaje del plazo transcurrido las dispara) y quién las recibe.
- Resolver una discrepancia en los plazos de SLA: como ejemplo, Roberto mencionó que un incidente de severidad 1 se responde "en 24 o 48 horas, no sé", mientras que la reunión del 2026-09-17 fijó 1 hora de primera respuesta y 3 días de resolución. Se considera vigente lo de la reunión del 2026-09-17 hasta que Operaciones o Finanzas confirmen otra cosa.
- Definir cómo se calculan las multas (monto por incumplimiento, por severidad o por contrato) y qué datos necesita el informe.
- Conciliar el modelo de cobro: Roberto dice que los proyectos se cobran por hora y también por avance o entregable, mientras que Implementaciones distingue llave en mano y time & materials. Hay que definir cómo se registra cada caso y cómo se marcan los hitos.
- Definir el formato exacto de la exportación a MS Project y su prioridad dentro del MVP.
- Aclarar la integración con Spring CRM (formato, frecuencia y datos) frente a la pauta de no parchear software legado. Spring CRM es un producto actual de PSA.
