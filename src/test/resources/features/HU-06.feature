# language: es
Característica: Cambiar el estado de un incidente

  Escenario: Resolución
    Dado un incidente en estado "EN_CURSO"
    Cuando lo paso a "RESUELTO"
    Entonces queda registrada la fecha de resolución

  Escenario: Reapertura
    Dado un incidente en estado "RESUELTO"
    Cuando lo paso a "EN_CURSO"
    Entonces se borra la fecha de resolución
    Y el historial conserva la resolución anterior

  Escenario: Un incidente cerrado no cambia
    Dado un incidente en estado "CERRADO"
    Cuando intento pasarlo a "EN_CURSO"
    Entonces la operación es rechazada
