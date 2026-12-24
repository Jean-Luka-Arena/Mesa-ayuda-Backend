# Historias de dominio

Derivadas de las minutas, sin una sesión de relevamiento propia. Conviene validarlas.

## Actores y objetos de trabajo
**Actores:** Cliente, Analista de Soporte, Gerente de Soporte, Especialista (Desarrollo o Implementaciones).
**Objetos:** incidente, respuesta, historial.

## HD-01 - Atención de un incidente
1. El Cliente reporta un problema al Analista.
2. El Analista registra el incidente y le asigna severidad.
3. El Gerente revisa la cola y asigna un responsable.
4. El responsable envía la primera respuesta al Cliente.
5. El responsable resuelve el incidente.
6. El Analista lo cierra.

## HD-02 - Derivación
1. El Analista analiza el incidente.
2. El Analista determina si el origen es el producto base o la implementación.
3. El Analista lo deriva a un Especialista del área correspondiente.

## HD-03 - Control de SLA
1. El Gerente consulta los incidentes por vencer.
2. El Gerente reasigna o gestiona ayuda.
3. Finanzas consulta los incumplimientos.
