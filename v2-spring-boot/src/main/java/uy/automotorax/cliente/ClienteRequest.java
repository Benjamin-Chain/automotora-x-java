package uy.automotorax.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Alta de cliente: los mismos datos que pedía la pantalla de registro de la v1. */
public record ClienteRequest(
        @NotBlank(message = "es obligatoria") @CedulaValida String cedula,
        @NotBlank(message = "es obligatorio") @Size(max = 60, message = "admite hasta 60 caracteres") String nombre,
        @NotBlank(message = "es obligatorio") @Size(max = 60, message = "admite hasta 60 caracteres") String apellido,
        @NotBlank(message = "es obligatorio") @Email(message = "no es un email válido")
        @Size(max = 120, message = "admite hasta 120 caracteres") String email,
        @Pattern(regexp = "\\d{8,9}", message = "debe tener 8 o 9 dígitos, sin espacios") String telefono) {
}
