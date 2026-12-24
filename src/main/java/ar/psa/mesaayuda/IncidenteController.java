package ar.psa.mesaayuda;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IncidenteController {

    @PostMapping("/api/incidentes")
    public ResponseEntity<Void> registrar() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}
