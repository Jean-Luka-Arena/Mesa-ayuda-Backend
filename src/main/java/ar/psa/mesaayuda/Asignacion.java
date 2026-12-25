package ar.psa.mesaayuda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record Asignacion(@NotBlank @Size(max = 30) String empleadoLegajo) {
}
