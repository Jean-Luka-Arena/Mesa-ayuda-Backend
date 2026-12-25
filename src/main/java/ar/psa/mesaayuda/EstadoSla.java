package ar.psa.mesaayuda;

import java.time.Duration;
import java.time.Instant;

/** Situación de un plazo (RN-08 y supuesto S-02). */
public enum EstadoSla {
    EN_PLAZO, POR_VENCER, CUMPLIDO, INCUMPLIDO;

    static EstadoSla de(Instant inicio, Instant vence, Instant hito, Instant ahora) {
        if (hito != null) {
            return hito.isAfter(vence) ? INCUMPLIDO : CUMPLIDO;
        }
        if (ahora.isAfter(vence)) {
            return INCUMPLIDO;
        }
        long plazo = Duration.between(inicio, vence).toMillis();
        long consumido = Duration.between(inicio, ahora).toMillis();
        return consumido * 5 >= plazo * 4 ? POR_VENCER : EN_PLAZO;
    }
}
