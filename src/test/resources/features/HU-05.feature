# language: es
Característica: Registrar la primera respuesta

  Escenario: Respuesta en plazo
    Dado un incidente "S1" registrado hace 30 minutos
    Cuando registro la primera respuesta
    Entonces el plazo de respuesta está cumplido

  Escenario: Respuesta fuera de plazo
    Dado un incidente "S1" registrado hace 2 horas
    Cuando registro la primera respuesta
    Entonces el plazo de respuesta está incumplido

  Escenario: Solo una primera respuesta
    Dado un incidente con primera respuesta
    Cuando registro otra primera respuesta
    Entonces la operación es rechazada
