package uy.automotorax.alquiler;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import uy.automotorax.cliente.CedulaValida;

public record AlquilerRequest(
        @NotBlank(message = "es obligatoria") @CedulaValida String cedula,
        @NotNull(message = "es obligatorio") Long autoId,
        @NotNull(message = "es obligatorio") @Min(value = 1, message = "el mínimo es 1 día")
        @Max(value = 60, message = "el máximo es 60 días") Integer dias) {
}
