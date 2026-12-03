package uy.automotorax.alquiler;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uy.automotorax.auto.Auto;
import uy.automotorax.auto.AutoRepository;
import uy.automotorax.cliente.Cedula;
import uy.automotorax.cliente.Cliente;
import uy.automotorax.cliente.ClienteRepository;
import uy.automotorax.error.NoEncontradoException;

@Service
@Transactional
public class AlquilerService {

    private final AlquilerRepository alquileres;
    private final AutoRepository autos;
    private final ClienteRepository clientes;
    private final Clock reloj;

    public AlquilerService(AlquilerRepository alquileres, AutoRepository autos, ClienteRepository clientes,
            Clock reloj) {
        this.alquileres = alquileres;
        this.autos = autos;
        this.clientes = clientes;
        this.reloj = reloj;
    }

    /**
     * Todo en una transacción: si algo falla, el auto no queda marcado como alquilado sin su alquiler.
     * La fila del auto se bloquea antes de mirar su estado, así dos pedidos simultáneos no lo alquilan dos veces.
     */
    public AlquilerResponse alquilar(AlquilerRequest pedido) {
        String cedula = Cedula.normalizar(pedido.cedula());
        Cliente cliente = clientes.findByCedula(cedula)
                .orElseThrow(() -> new NoEncontradoException(
                        "No hay un cliente con la cédula " + cedula + ". Registralo primero en /api/clientes."));
        Auto auto = autos.buscarParaActualizar(pedido.autoId())
                .orElseThrow(() -> new NoEncontradoException("No hay un auto con id " + pedido.autoId() + "."));
        auto.alquilar();
        Alquiler alquiler = alquileres.save(new Alquiler(cliente, auto, LocalDate.now(reloj), pedido.dias()));
        return AlquilerResponse.de(alquiler);
    }

    public AlquilerResponse registrarDevolucion(Long id) {
        Alquiler alquiler = alquileres.findById(id)
                .orElseThrow(() -> new NoEncontradoException("No hay un alquiler con id " + id + "."));
        alquiler.registrarDevolucion(LocalDate.now(reloj));
        return AlquilerResponse.de(alquiler);
    }

    @Transactional(readOnly = true)
    public List<AlquilerResponse> listar(EstadoAlquiler estado) {
        List<Alquiler> lista = estado == null
                ? alquileres.findAllByOrderByIdDesc()
                : alquileres.findByEstadoOrderByIdDesc(estado);
        return lista.stream().map(AlquilerResponse::de).toList();
    }
}
