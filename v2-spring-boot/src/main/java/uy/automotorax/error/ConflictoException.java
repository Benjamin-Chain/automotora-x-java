package uy.automotorax.error;

/** Una regla de negocio impide la operación; se responde con 409. */
public class ConflictoException extends RuntimeException {

    public ConflictoException(String mensaje) {
        super(mensaje);
    }
}
