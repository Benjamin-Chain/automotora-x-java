package uy.automotorax.cliente;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CedulaValidaValidator implements ConstraintValidator<CedulaValida, String> {

    @Override
    public boolean isValid(String valor, ConstraintValidatorContext contexto) {
        // El vacío lo informa @NotBlank, para no repetir el error.
        return valor == null || valor.isBlank() || Cedula.esValida(valor);
    }
}
