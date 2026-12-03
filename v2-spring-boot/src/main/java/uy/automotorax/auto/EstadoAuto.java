package uy.automotorax.auto;

public enum EstadoAuto {

    DISPONIBLE("disponible"),
    ALQUILADO("alquilado"),
    EN_MANTENIMIENTO("en mantenimiento");

    private final String descripcion;

    EstadoAuto(String descripcion) {
        this.descripcion = descripcion;
    }

    public String descripcion() {
        return descripcion;
    }
}
