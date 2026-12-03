package uy.automotorax.cliente;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/** Valida el dígito verificador; acepta la cédula con o sin puntos y guion. */
@Documented
@Constraint(validatedBy = CedulaValidaValidator.class)
@Target({ FIELD, METHOD, PARAMETER })
@Retention(RUNTIME)
public @interface CedulaValida {

    String message() default "no es una cédula uruguaya válida";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
