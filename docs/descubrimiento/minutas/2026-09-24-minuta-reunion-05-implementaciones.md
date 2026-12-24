# Minuta de Reunión: Relevamiento del Área de Implementaciones

## Fecha y hora
- 2026-09-24 (horario a confirmar por el squad)

## Lugar o medio
- Clase sincrónica / Entrevista de descubrimiento (Simulación de rol), con duración aproximada de 20 minutos, a continuación de la entrevista de Productos

## Participantes
- Conrado Instala (Gerente de Implementaciones - Docente en rol)
- Squads de Ingeniería de la cátedra, entre ellos este squad (sesión compartida con preguntas de integrantes de distintos squads)

## Objetivo
- Relevar qué hace el área de Implementaciones, por qué sus fechas de entrega no son predecibles y cómo debería gestionarse su trabajo en la plataforma.

## Hallazgos
- **Qué es una implementación:** la adaptación de una versión de un producto para un cliente. Funciona como un proyecto: tiene líder de proyecto, fecha de inicio y de fin, estado y un líder de implementación.
- **Parametrización vs. customización:** la parametrización son ajustes previstos por el producto sin tocar su código (ejemplo: el logo de la facultad). La customización es un desarrollo mayor para una particularidad del cliente que no es parte del producto base (ejemplo: el sistema de correlatividades de una facultad).
- **Roles del área:** analistas de implementación (ayudan a definir qué hay que hacer) e implementadores (ingenieros de implementación, comparables a los Forward Deployment Engineers).
- **Problema de previsibilidad:** Fernando Soluzzia se queja de que el área promete terminar una implementación en septiembre y la entrega en noviembre. Esto obliga a Implementaciones a trabajar como el área de proyectos de desarrollo: con estimaciones, fases, iteraciones y todas las tareas cargadas en un sistema, con horas asociadas.
- **Priorización y registro de pedidos del cliente:** definir qué se hace y qué no es un "arte" de negociación con el cliente: se le explica cómo funciona el producto base y cuánto costaría un desarrollo custom. Conrado confirmó que interesa registrar tanto lo que se lleva a cabo como lo que no, y que las tareas de implementación deben tener prioridad.
- **Modalidades contractuales:** llave en mano (costo fijo acordado, con alcance incluido) y time & materials (se cobra por hora por persona, con alcance más variable y registro de horas trabajadas). La modalidad depende del cliente.
- **Estimación de horas:** cada tarea debe poder tener una cantidad de horas. La respuesta a cómo estimarlas se remitió a las dos modalidades contractuales; no se describió un método de estimación.
- **Ambición del producto:** preguntado sobre usar una herramienta existente (Jira), explicó que no alcanza porque el objetivo es competir con ese tipo de herramientas, y que el sistema sirva a PSA y luego se venda. Jira se considera solo un sistema de seguimiento; la plataforma debe ser más ambiciosa, con todos los módulos conectados.
- **Integración con Finanzas:** el sistema de carga de horas debe estar integrado con Finanzas para saber en todo momento cuánto cuesta un desarrollo, sin exportar información manualmente.
- **Visión de agentes:** el sistema debe pensarse también para agentes, con una capa MCP. Los agentes pueden ser de PSA y de los clientes; el usuario principal ya no sería solo el analista de implementación.
- **Soporte y origen del problema:** cuando un cliente reporta un problema, contacta a Soporte. El analista de soporte debe discernir si el problema está en el producto base (lo corrige el área de desarrollo, a cargo de Maximiliano Banda) o en la implementación (lo corrige Implementaciones). El sistema de soporte también se va a construir.
- **Tipos de proyecto:** tanto implementación como desarrollo son proyectos de tipos distintos; sus tareas son customizaciones o parametrizaciones en el primer caso, con una base común.
- **Tecnología heterogénea:** el área usa lo que haga falta (assembler, Rust, Java, PHP). Muchas veces la implementación debe conectar el producto con sistemas legacy del cliente, como un mainframe. Mencionó que hoy el desarrollo es más barato por el uso de inteligencia artificial.
- **Costo de la carga de información:** frente a la preocupación por el trabajo administrativo extra, respondió que trabajan de forma muy ineficiente y que el costo de cargar información es mínimo frente al beneficio de trabajar de forma estandarizada e integrada.

## Decisiones
- No se tomaron decisiones de alcance en esta reunión. La incorporación de estos requerimientos al MVP queda sujeta al arbitraje del Product Owner.

## Confirmaciones
- Una implementación se gestiona como un proyecto, con fases, iteraciones, tareas y horas por tarea.
- Los dos modelos contractuales son llave en mano y time & materials.
- Debe registrarse prioridad y estado de las tareas, incluyendo las que finalmente no se ejecutan.
- El sistema de soporte debe poder derivar tickets al área de desarrollo o de implementaciones según el origen.
- La integración con Finanzas debe ser automática.

## Compromisos asumidos
- **Conrado Instala:** coordinarse con Tomás Bruneleski y Fernando Soluzzia sobre los siguientes pasos; ofreció contacto por Slack.
- **Squad:** reflejar en la especificación la regla de derivación de tickets, la distinción entre parametrización y customización y el registro de horas por tarea.

## Pendientes
- Definir con el PO si Implementaciones es un tipo de proyecto dentro del mismo módulo o un módulo aparte que reutiliza su estructura.
- Definir cómo y quién clasifica el origen de un ticket (producto base o implementación) y con qué criterio.
- Definir con qué criterio se mide el éxito de una implementación; la pregunta fue derivada a Conrado pero no quedó respondida.
- Acotar la capa de agentes (MCP): si es requisito del MVP o visión futura, y si incluye agentes del cliente.
- Precisar la diferencia entre sistemas legacy del cliente (que el área conecta en cada implementación) y la pauta de no parchear software legado de PSA.
- Incorporar a Conrado Instala y a Maximiliano Banda al Onion Model y al organigrama.
