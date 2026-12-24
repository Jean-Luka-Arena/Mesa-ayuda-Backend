# C4 - Contenedores

```mermaid
flowchart TB
    U[Usuario] --> W[Frontend web en Render]
    W -->|HTTPS JSON| P[API Productos]
    W -->|HTTPS JSON| I[API Implementaciones]
    W -->|HTTPS JSON| M[API Mesa de Ayuda - Spring Boot]
    M -->|JDBC| D[(PostgreSQL en Neon)]
```

## Decisiones
- Mesa de Ayuda no llama a otros backends, para no depender de que estén despiertos.
- En consecuencia, RN-02 la garantiza el frontend al ofrecer solo clientes de la versión elegida.
