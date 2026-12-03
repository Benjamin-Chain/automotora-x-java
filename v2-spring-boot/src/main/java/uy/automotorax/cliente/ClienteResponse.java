package uy.automotorax.cliente;

public record ClienteResponse(String cedula, String nombre, String apellido, String email, String telefono) {

    public static ClienteResponse de(Cliente cliente) {
        return new ClienteResponse(cliente.getCedula(), cliente.getNombre(), cliente.getApellido(),
                cliente.getEmail(), cliente.getTelefono());
    }
}
