package ar.psa.mesaayuda;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IncidenteController {

    private final IncidenteService servicio;

    public IncidenteController(IncidenteService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/api/incidentes")
    public List<Incidente> listar(@RequestParam(required = false) Estado estado,
            @RequestParam(required = false) Severidad severidad) {
        return servicio.listar(estado, severidad);
    }

    @PostMapping("/api/incidentes")
    @ResponseStatus(HttpStatus.CREATED)
    public Incidente registrar(@Valid @RequestBody NuevoIncidente datos,
            @RequestHeader("X-Usuario-Codigo") String autor) {
        return servicio.registrar(datos, autor);
    }
}
