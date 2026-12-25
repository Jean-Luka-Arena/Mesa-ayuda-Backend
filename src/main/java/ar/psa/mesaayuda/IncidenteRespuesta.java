package ar.psa.mesaayuda;

import java.time.Instant;

public record IncidenteRespuesta(
        Long codigo,
        String titulo,
        String descripcion,
        Severidad severidad,
        Estado estado,
        Long clienteCodigo,
        String productoCodigo,
        String versionNumero,
        String empleadoLegajo,
        Instant fechaRegistro,
        Instant venceRespuesta,
        Instant venceResolucion,
        Instant fechaPrimeraRespuesta,
        Instant fechaResolucion,
        EstadoSla slaRespuesta,
        EstadoSla slaResolucion) {

    static IncidenteRespuesta de(Incidente i, Instant ahora) {
        return new IncidenteRespuesta(i.getCodigo(), i.getTitulo(), i.getDescripcion(), i.getSeveridad(),
                i.getEstado(), i.getClienteCodigo(), i.getProductoCodigo(), i.getVersionNumero(),
                i.getEmpleadoLegajo(), i.getFechaRegistro(), i.getVenceRespuesta(), i.getVenceResolucion(),
                i.getFechaPrimeraRespuesta(), i.getFechaResolucion(),
                EstadoSla.de(i.getFechaRegistro(), i.getVenceRespuesta(), i.getFechaPrimeraRespuesta(), ahora),
                EstadoSla.de(i.getFechaRegistro(), i.getVenceResolucion(), i.getFechaResolucion(), ahora));
    }
}
