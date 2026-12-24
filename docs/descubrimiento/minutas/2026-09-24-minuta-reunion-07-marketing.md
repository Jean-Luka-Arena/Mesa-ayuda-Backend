# Minuta de Reunión: Relevamiento de Marketing

## Fecha y hora
- 2026-09-24 (horario a confirmar por el squad)

## Lugar o medio
- Clase sincrónica / Entrevista de descubrimiento (Simulación de rol), con duración aproximada de 20 minutos, a continuación de la entrevista de Finanzas

## Participantes
- José Mercado (Gerente de Marketing - Docente en rol)
- Squads de Ingeniería de la cátedra, entre ellos este squad

## Objetivo
- Relevar qué necesita Marketing del sistema para planificar ferias y campañas, cómo le afectan los cambios en los releases y qué visibilidad necesita sobre la asignación de personas.

## Hallazgos
- **Marketing no es el foco del MVP:** el propio José entiende que el MVP se concentrará en otras áreas y vino a contar las necesidades futuras de su área.
- **Función de Marketing:** difundir los productos y atraer clientes (contactos o prospects). Una vez captados, Ventas se encarga de concretar la venta.
- **Canales:** publicidad en medios gráficos especializados, marketing en redes e influencers, radio y televisión. Lo que más trabajo e impacto tangible tiene son las ferias y exposiciones, donde PSA lleva un stand.
- **Dependencia de los releases:** para cada evento Marketing manda a hacer merchandising, folletería y material audiovisual anunciando el release. Necesita conocer con anticipación qué funcionalidades trae cada release y cuándo sale.
- **Ejemplo planteado:** el próximo release del ERP sale supuestamente en febrero y la feria es en marzo. No sería la primera vez que una funcionalidad prometida se pasa a un release posterior (de febrero a julio) cuando la folletería ya está armada.
- **Seguimiento de features por release:** necesita que quede registrado en qué release sale cada funcionalidad y que se actualice. También compara esas funcionalidades con las de la competencia para destacarlas.
- **Alertas críticas:** pidió una alerta muy visible ("en rojo, con la pantalla parpadeando") cuando una funcionalidad cambia de release, y otra cuando se replanifica la fecha de un release (ejemplo: pasa de febrero a junio).
- **Funcionalidades fundamentales vs. secundarias:** cada release tiene entre tres y cinco funcionalidades fundamentales y otras tres o cuatro que, si se caen, no tienen gran impacto en Marketing. Lo crítico es que salgan las fundamentales.
- **Mapa de fuerza laboral:** quiere un mapa o gráfico de cuántas personas trabajan en el desarrollo de cada release, en implementaciones de cada cliente, en instalaciones y en incidentes. El objetivo es entender dónde están los recursos y negociar con Desarrollo movimientos de gente (ejemplo: pasar personas del release de octubre al de marzo para salvar una funcionalidad clave).
- **Impacto de los incidentes sobre el desarrollo:** cuando un incidente escala a un especialista de desarrollo (nivel 2 o 3 de soporte), quiere saber cuántas horas le quitó a esa persona para anticipar atrasos o funcionalidades que no llegan.
- **Comunicación continua:** confirmó que el problema de fondo es que Marketing se entere lo antes posible de cambios, lanzamientos o bajas de releases para evitar sorpresas, como tener que reimprimir 20.000 folletos.
- **Campañas y prospects (necesidad futura):** quiere registrar campañas con sus costos y balancear la inversión entre medios gráficos, audiovisuales y redes según el público objetivo. También quiere vincular cada prospect con la campaña que lo originó (por ejemplo, con una pregunta de "cómo nos conociste") para medir el retorno de la inversión. Luego los prospects pasan a Ventas.
- **Madurez de la idea:** José la describió como una idea muy verde que no cree que entre en los primeros releases de la herramienta; lo comentó para que se organicen los módulos con eso en cuenta. Está pensando la funcionalidad con Tomás Bruneleski.

## Decisiones
- No se tomaron decisiones de alcance. Marketing se considera un usuario futuro del sistema; la gestión de campañas no se espera en los primeros releases, según lo planteó el propio gerente. El arbitraje final es del Product Owner.

## Confirmaciones
- Un prospect es un contacto que todavía no es cliente.
- Las alertas por cambio de release o fecha deben ser inmediatas y críticas.
- El mapa de fuerza laboral debe abarcar releases, implementaciones, instalaciones e incidentes.

## Compromisos asumidos
- **José Mercado:** disponible para otra sesión si es necesario profundizar, coordinada a través de Tomás Bruneleski.
- **Squad:** registrar las alertas de release y el mapa de fuerza laboral como requisitos candidatos, indicando que dependen de datos de Productos, Proyectos y Recursos.

## Pendientes
- Confirmar con el PO si el módulo del squad contempla algo de Marketing o si estas necesidades quedan como consumo de datos de otros módulos.
- Definir qué eventos disparan una alerta de release (cambio de fecha, cambio de release de una funcionalidad, retiro de una funcionalidad), a quién y por qué canal.
- Definir cómo se marca la criticidad de una funcionalidad dentro de un release (fundamental o secundaria).
- Aclarar la relación entre los prospects de Marketing y la gestión de clientes del módulo Ventas.
- Incorporar a José Mercado al detalle del Onion Model con sus necesidades.
