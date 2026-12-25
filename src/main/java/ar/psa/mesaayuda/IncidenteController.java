package ar.psa.mesaayuda;

import jakarta.validation.Valid;
import java.time.Clock;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IncidenteController {

    private final IncidenteService servicio;

    private final Clock reloj;

    public IncidenteController(IncidenteService servicio, Clock reloj) {
        this.servicio = servicio;
        this.reloj = reloj;
    }

    @GetMapping("/api/incidentes")
    public List<IncidenteRespuesta> listar(@RequestParam(required = false) Estado estado,
            @RequestParam(required = false) Severidad severidad) {
        return servicio.listar(estado, severidad).stream().map(this::respuesta).toList();
    }

    @PostMapping("/api/incidentes")
    @ResponseStatus(HttpStatus.CREATED)
    public IncidenteRespuesta registrar(@Valid @RequestBody NuevoIncidente datos,
            @RequestHeader("X-Usuario-Codigo") String autor) {
        return respuesta(servicio.registrar(datos, autor));
    }

    @GetMapping("/api/incidentes/{codigo}")
    public IncidenteRespuesta obtener(@PathVariable Long codigo) {
        return respuesta(servicio.obtener(codigo));
    }

    @GetMapping("/api/incidentes/{codigo}/historial")
    public List<EventoHistorial> historial(@PathVariable Long codigo) {
        return servicio.historial(codigo);
    }

    @PutMapping("/api/incidentes/{codigo}/responsable")
    public IncidenteRespuesta asignar(@PathVariable Long codigo, @Valid @RequestBody Asignacion pedido,
            @RequestHeader("X-Usuario-Codigo") String autor) {
        return respuesta(servicio.asignar(codigo, pedido.empleadoLegajo(), autor));
    }

    @PutMapping("/api/incidentes/{codigo}/estado")
    public IncidenteRespuesta cambiarEstado(@PathVariable Long codigo, @Valid @RequestBody CambioEstado pedido,
            @RequestHeader("X-Usuario-Codigo") String autor) {
        return respuesta(servicio.cambiarEstado(codigo, pedido.estado(), autor));
    }

    @PostMapping("/api/incidentes/{codigo}/primera-respuesta")
    public IncidenteRespuesta responder(@PathVariable Long codigo, @Valid @RequestBody PrimeraRespuesta pedido,
            @RequestHeader("X-Usuario-Codigo") String autor) {
        return respuesta(servicio.responder(codigo, pedido.detalle(), autor));
    }

    private IncidenteRespuesta respuesta(Incidente incidente) {
        return IncidenteRespuesta.de(incidente, reloj.instant());
    }
}
