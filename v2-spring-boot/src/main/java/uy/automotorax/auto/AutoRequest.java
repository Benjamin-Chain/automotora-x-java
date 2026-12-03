package uy.automotorax.auto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AutoRequest(
        @NotBlank(message = "es obligatoria")
        @Pattern(regexp = "[A-Za-z]{3} ?\\d{4}", message = "debe tener 3 letras y 4 números, por ejemplo SBA 1234")
        String matricula,
        @NotBlank(message = "es obligatorio") @Size(max = 60, message = "admite hasta 60 caracteres") String modelo,
        @NotBlank(message = "es obligatorio") @Size(max = 30, message = "admite hasta 30 caracteres") String color,
        @NotNull(message = "es obligatorio") @Min(value = 1980, message = "no puede ser anterior a 1980")
        @Max(value = 2100, message = "no es un año válido") Integer anio,
        @NotNull(message = "es obligatorio") @Positive(message = "debe ser mayor que cero")
        @Digits(integer = 8, fraction = 2, message = "admite hasta 8 enteros y 2 decimales") BigDecimal costoDiario) {
}
