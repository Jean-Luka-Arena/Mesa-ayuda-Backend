# C4 - Contexto

```mermaid
flowchart LR
    A[Analista de Soporte] --> M[Mesa de Ayuda]
    G[Gerente de Soporte] --> M
    F[Finanzas] -. informe, futuro .-> M
    M --- P[Módulo Productos]
    M --- I[Módulo Implementaciones]
```

El cliente reporta por fuera del sistema y el analista registra el incidente. La relación con Productos e Implementaciones se resuelve en el frontend.
