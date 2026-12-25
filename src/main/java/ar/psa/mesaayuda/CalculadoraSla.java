package ar.psa.mesaayuda;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import org.springframework.stereotype.Component;

/** Plazos de la RN-03. */
@Component
public class CalculadoraSla {

    private static final ZoneId ZONA = ZoneId.of("America/Argentina/Buenos_Aires");

    public Vencimientos calcular(Severidad severidad, Instant registro) {
        ZonedDateTime inicio = registro.atZone(ZONA);
        return switch (severidad) {
            case S1 -> vencimientos(inicio.plusHours(1), inicio.plusDays(3));
            case S2 -> vencimientos(inicio.plusHours(4), inicio.plusDays(7));
            case S3 -> vencimientos(siguienteDiaHabil(inicio), inicio.plusDays(30));
        };
    }

    private Vencimientos vencimientos(ZonedDateTime respuesta, ZonedDateTime resolucion) {
        return new Vencimientos(respuesta.toInstant(), resolucion.toInstant());
    }

    private ZonedDateTime siguienteDiaHabil(ZonedDateTime fecha) {
        ZonedDateTime dia = fecha.plusDays(1);
        while (dia.getDayOfWeek() == DayOfWeek.SATURDAY || dia.getDayOfWeek() == DayOfWeek.SUNDAY) {
            dia = dia.plusDays(1);
        }
        return dia;
    }
}
