package uy.automotorax.cliente;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uy.automotorax.alquiler.AlquilerRepository;
import uy.automotorax.error.ConflictoException;
import uy.automotorax.error.NoEncontradoException;

@Service
@Transactional
public class ClienteService {

    private final ClienteRepository clientes;
    private final AlquilerRepository alquileres;

    public ClienteService(ClienteRepository clientes, AlquilerRepository alquileres) {
        this.clientes = clientes;
        this.alquileres = alquileres;
    }

    public ClienteResponse registrar(ClienteRequest pedido) {
        String cedula = Cedula.normalizar(pedido.cedula());
        if (clientes.existsByCedula(cedula)) {
            throw new ConflictoException("Ya hay un cliente con la cédula " + cedula + ".");
        }
        String email = normalizarEmail(pedido.email());
        if (clientes.existsByEmail(email)) {
            throw new ConflictoException("Ya hay un cliente con el email " + email + ".");
        }
        Cliente cliente = clientes.save(new Cliente(cedula, pedido.nombre().trim(), pedido.apellido().trim(),
                email, pedido.telefono()));
        return ClienteResponse.de(cliente);
    }

    @Transactional(readOnly = true)
    public List<ClienteResponse> listar() {
        return clientes.findAllByOrderByApellidoAscNombreAsc().stream().map(ClienteResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponse obtener(String cedula) {
        return ClienteResponse.de(buscar(cedula));
    }

    public ClienteResponse modificar(String cedula, DatosCliente datos) {
        Cliente cliente = buscar(cedula);
        String email = normalizarEmail(datos.email());
        if (!email.equals(cliente.getEmail()) && clientes.existsByEmail(email)) {
            throw new ConflictoException("Ya hay un cliente con el email " + email + ".");
        }
        cliente.actualizar(datos.nombre().trim(), datos.apellido().trim(), email, datos.telefono());
        return ClienteResponse.de(cliente);
    }

    public void eliminar(String cedula) {
        Cliente cliente = buscar(cedula);
        if (alquileres.existsByClienteId(cliente.getId())) {
            throw new ConflictoException("El cliente tiene alquileres registrados: no se puede eliminar.");
        }
        clientes.delete(cliente);
    }

    private Cliente buscar(String cedula) {
        String normalizada = Cedula.normalizar(cedula);
        return clientes.findByCedula(normalizada)
                .orElseThrow(() -> new NoEncontradoException("No hay un cliente con la cédula " + normalizada + "."));
    }

    private static String normalizarEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
