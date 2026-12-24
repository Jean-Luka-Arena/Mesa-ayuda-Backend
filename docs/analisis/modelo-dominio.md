# Modelo de dominio

Diagrama editable: [modelo-dominio.puml](modelo-dominio.puml).

```mermaid
classDiagram
    class Incidente {
      codigo
      titulo
      descripcion
      severidad
      estado
      origen
      fechaRegistro
      venceRespuesta
      venceResolucion
      fechaPrimeraRespuesta
      fechaResolucion
    }
    class EventoHistorial {
      tipo
      fecha
      detalle
      autor
    }
    Incidente "1" *-- "1..*" EventoHistorial
```

Cliente, Producto, Versión y Empleado pertenecen a otros módulos. El incidente guarda solo sus identificadores: `clienteCodigo`, `productoCodigo`, `versionNumero` y `empleadoLegajo`.

## Invariantes
Las reglas RN-01 a RN-10 están en la [especificación](../requisitos/especificacion-requisitos.md).
