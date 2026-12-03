package uy.automotorax.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Datos modificables de un cliente: la cédula no cambia. */
public record DatosCliente(
        @NotBlank(message = "es obligatorio") @Size(max = 60, message = "admite hasta 60 caracteres") String nombre,
        @NotBlank(message = "es obligatorio") @Size(max = 60, message = "admite hasta 60 caracteres") String apellido,
        @NotBlank(message = "es obligatorio") @Email(message = "no es un email válido")
        @Size(max = 120, message = "admite hasta 120 caracteres") String email,
        @Pattern(regexp = "\\d{8,9}", message = "debe tener 8 o 9 dígitos, sin espacios") String telefono) {
}
