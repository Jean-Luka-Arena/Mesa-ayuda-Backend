package ar.psa.mesaayuda;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;

/** Reloj que los escenarios pueden mover. */
public class RelojDePrueba extends Clock {

    private Instant ahora;
    private final ZoneId zona;

    public RelojDePrueba(Instant ahora, ZoneId zona) {
        this.ahora = ahora;
        this.zona = zona;
    }

    public void fijar(Instant instante) {
        this.ahora = instante;
    }

    @Override
    public Instant instant() {
        return ahora;
    }

    @Override
    public ZoneId getZone() {
        return zona;
    }

    @Override
    public Clock withZone(ZoneId otraZona) {
        return new RelojDePrueba(ahora, otraZona);
    }
}
