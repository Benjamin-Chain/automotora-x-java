package uy.automotorax.auto;

import jakarta.validation.constraints.NotNull;

public record CambioEstadoRequest(@NotNull(message = "es obligatorio") EstadoAuto estado) {
}
