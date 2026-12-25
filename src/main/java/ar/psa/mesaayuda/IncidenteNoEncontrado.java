package ar.psa.mesaayuda;

public class IncidenteNoEncontrado extends RuntimeException {

    public IncidenteNoEncontrado(Long codigo) {
        super("No existe el incidente " + codigo);
    }
}
