package ar.psa.mesaayuda;

import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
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

    /** Cola priorizada según la RN-04. Un filtro nulo no restringe. */
    @Transactional(readOnly = true)
    public List<Incidente> listar(Estado estado, Severidad severidad) {
        return repositorio.findAll().stream()
                .filter(i -> estado == null || i.getEstado() == estado)
                .filter(i -> severidad == null || i.getSeveridad() == severidad)
                .sorted(Comparator.comparing(Incidente::getSeveridad)
                        .thenComparing(Incidente::proximoVencimiento))
                .toList();
    }
}
