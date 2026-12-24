# language: es
Característica: Consultar el historial de un incidente

  Escenario: Eventos en orden cronológico
    Dado un incidente registrado
    Y que luego se le asignó un responsable
    Cuando consulto su historial
    Entonces veo el registro y la asignación en ese orden
    Y cada evento tiene fecha y autor
