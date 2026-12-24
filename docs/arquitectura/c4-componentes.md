# C4 - Componentes

| Componente | Responsabilidad |
|---|---|
| IncidenteController | Endpoints y validación de entrada |
| IncidenteService | Casos de uso y transacciones |
| Incidente (dominio) | Transiciones de estado y reglas |
| CalculadoraSla | Vencimientos y situación de cada plazo |
| IncidenteRepository | Persistencia con JPA |
| ManejadorErrores | Errores de API uniformes |

```mermaid
flowchart LR
    C[IncidenteController] --> S[IncidenteService]
    S --> D[Incidente]
    S --> L[CalculadoraSla]
    S --> R[IncidenteRepository]
    R --> DB[(PostgreSQL)]
```

## Riesgos o límites del diseño
- La hora se inyecta con `Clock`, para probar los plazos sin esperar.
- Las alertas se calculan al consultar; no hay procesos en segundo plano.
- Sin autenticación, el autor informado no es verificable.
