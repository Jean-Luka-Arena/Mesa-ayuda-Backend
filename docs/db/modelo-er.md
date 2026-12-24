# Modelo ER

```mermaid
erDiagram
    INCIDENTE ||--|{ EVENTO_HISTORIAL : tiene
```

El detalle de columnas está en [schema.sql](schema.sql).

## Supuestos de persistencia
- Las referencias a otros módulos no tienen clave foránea.
- La situación del SLA no se guarda: se calcula al consultar.
- En el repo, el esquema se aplicará con una migración de Flyway.
