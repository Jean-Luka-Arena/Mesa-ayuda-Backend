# language: es
Característica: Asignar un responsable

  Escenario: Asignación
    Dado un incidente sin responsable
    Cuando le asigno el empleado "1001"
    Entonces el responsable es "1001"
    Y el historial registra la asignación

  Escenario: No avanza sin responsable
    Dado un incidente sin responsable
    Cuando intento pasarlo a "EN_CURSO"
    Entonces la operación es rechazada
