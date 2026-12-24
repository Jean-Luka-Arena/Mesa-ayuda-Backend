# language: es
Característica: Ver los incidentes priorizados

  Escenario: Primero la mayor severidad
    Dado un incidente "A" de severidad "S3"
    Y un incidente "B" de severidad "S1"
    Cuando consulto la cola
    Entonces "B" aparece antes que "A"

  Escenario: A igual severidad, el que vence antes
    Dado un incidente "A" de severidad "S2" registrado hace 1 hora
    Y un incidente "B" de severidad "S2" registrado hace 3 horas
    Cuando consulto la cola
    Entonces "B" aparece antes que "A"
