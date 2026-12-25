package ar.psa.mesaayuda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NuevoIncidente(
        @NotNull Long clienteCodigo,
        @NotBlank @Size(max = 50) String productoCodigo,
        @NotBlank @Size(max = 30) String versionNumero,
        @NotBlank @Size(max = 150) String titulo,
        @NotBlank @Size(max = 4000) String descripcion,
        @NotNull Severidad severidad) {
}
