package ar.psa.mesaayuda;

import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IncidenteService {

    private final IncidenteRepository repositorio;
    private final CalculadoraSla calculadora;
    private final Clock reloj;

    public IncidenteService(IncidenteRepository repositorio, CalculadoraSla calculadora, Clock reloj) {
        this.repositorio = repositorio;
        this.calculadora = calculadora;
        this.reloj = reloj;
    }

    @Transactional
    public Incidente registrar(NuevoIncidente datos, String autor) {
        Instant ahora = reloj.instant().truncatedTo(ChronoUnit.MICROS);
        Vencimientos vencimientos = calculadora.calcular(datos.severidad(), ahora);
        return repositorio.save(Incidente.registrar(datos, ahora, vencimientos, autor));
    }
}
