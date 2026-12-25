package ar.psa.mesaayuda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PrimeraRespuesta(@NotBlank @Size(max = 1000) String detalle) {
}
