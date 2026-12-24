# language: es
Característica: Registrar un incidente

  Esquema del escenario: Plazos según la severidad
    Cuando registro un incidente "<severidad>" el lunes a las 10:00
    Entonces queda en estado "ABIERTO"
    Y la primera respuesta vence "<respuesta>"
    Y la resolución vence "<resolucion>"

    Ejemplos:
      | severidad | respuesta         | resolucion    |
      | S1        | lunes 11:00       | 3 días después  |
      | S2        | lunes 14:00       | 7 días después  |
      | S3        | martes 10:00      | 30 días después |

  Escenario: Falta un dato obligatorio
    Cuando registro un incidente sin severidad
    Entonces el registro es rechazado
