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
        Instant ahora = ahora();
        Vencimientos vencimientos = calculadora.calcular(datos.severidad(), ahora);
        return repositorio.save(Incidente.registrar(datos, ahora, vencimientos, autor));
    }

    /** Cola priorizada según la RN-04. Sin filtro de estado, solo los pendientes. */
    @Transactional(readOnly = true)
    public List<Incidente> listar(Estado estado, Severidad severidad) {
        return repositorio.findAll().stream()
                .filter(i -> estado == null
                        ? i.getEstado() == Estado.ABIERTO || i.getEstado() == Estado.EN_CURSO
                        : i.getEstado() == estado)
                .filter(i -> severidad == null || i.getSeveridad() == severidad)
                .sorted(Comparator.comparing(Incidente::getSeveridad)
                        .thenComparing(Incidente::proximoVencimiento))
                .toList();
    }

    @Transactional(readOnly = true)
    public Incidente obtener(Long codigo) {
        return repositorio.findById(codigo).orElseThrow(() -> new IncidenteNoEncontrado(codigo));
    }

    @Transactional(readOnly = true)
    public List<EventoHistorial> historial(Long codigo) {
        return obtener(codigo).historial();
    }

    @Transactional
    public Incidente asignar(Long codigo, String legajo, String autor) {
        Incidente incidente = obtener(codigo);
        incidente.asignar(legajo, autor, ahora());
        return incidente;
    }

    @Transactional
    public Incidente cambiarEstado(Long codigo, Estado estado, String autor) {
        Incidente incidente = obtener(codigo);
        incidente.cambiarEstado(estado, autor, ahora());
        return incidente;
    }

    @Transactional
    public Incidente responder(Long codigo, String detalle, String autor) {
        Incidente incidente = obtener(codigo);
        incidente.responder(detalle, autor, ahora());
        return incidente;
    }

    private Instant ahora() {
        return reloj.instant().truncatedTo(ChronoUnit.MICROS);
    }
}
