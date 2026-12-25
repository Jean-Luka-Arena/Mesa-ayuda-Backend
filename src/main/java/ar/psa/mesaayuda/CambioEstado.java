package ar.psa.mesaayuda;

import jakarta.validation.constraints.NotNull;

public record CambioEstado(@NotNull Estado estado) {
}
