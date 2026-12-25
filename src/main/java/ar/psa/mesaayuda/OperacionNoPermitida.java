package ar.psa.mesaayuda;

public class OperacionNoPermitida extends RuntimeException {

    public OperacionNoPermitida(String mensaje) {
        super(mensaje);
    }
}
