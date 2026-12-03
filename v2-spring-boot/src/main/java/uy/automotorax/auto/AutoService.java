package uy.automotorax.auto;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uy.automotorax.alquiler.AlquilerRepository;
import uy.automotorax.error.ConflictoException;
import uy.automotorax.error.NoEncontradoException;

@Service
@Transactional
public class AutoService {

    private final AutoRepository autos;
    private final AlquilerRepository alquileres;

    public AutoService(AutoRepository autos, AlquilerRepository alquileres) {
        this.autos = autos;
        this.alquileres = alquileres;
    }

    @Transactional(readOnly = true)
    public List<AutoResponse> listar(EstadoAuto estado) {
        List<Auto> lista = estado == null
                ? autos.findAllByOrderByModeloAsc()
                : autos.findByEstadoOrderByModeloAsc(estado);
        return lista.stream().map(AutoResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public AutoResponse obtener(Long id) {
        return AutoResponse.de(buscar(id));
    }

    public AutoResponse crear(AutoRequest pedido) {
        String matricula = Matricula.normalizar(pedido.matricula());
        if (autos.existsByMatricula(matricula)) {
            throw new ConflictoException("Ya hay un auto con la matrícula " + matricula + ".");
        }
        Auto auto = autos.save(new Auto(matricula, pedido.modelo().trim(), pedido.color().trim(),
                pedido.anio(), pedido.costoDiario()));
        return AutoResponse.de(auto);
    }

    public AutoResponse modificar(Long id, AutoRequest pedido) {
        Auto auto = buscar(id);
        String matricula = Matricula.normalizar(pedido.matricula());
        if (!matricula.equals(auto.getMatricula()) && autos.existsByMatricula(matricula)) {
            throw new ConflictoException("Ya hay un auto con la matrícula " + matricula + ".");
        }
        auto.actualizar(matricula, pedido.modelo().trim(), pedido.color().trim(), pedido.anio(),
                pedido.costoDiario());
        return AutoResponse.de(auto);
    }

    public AutoResponse cambiarEstado(Long id, EstadoAuto estado) {
        Auto auto = buscar(id);
        auto.cambiarEstado(estado);
        return AutoResponse.de(auto);
    }

    public void eliminar(Long id) {
        Auto auto = buscar(id);
        if (alquileres.existsByAutoId(id)) {
            throw new ConflictoException(
                    "El auto tiene alquileres registrados: no se puede eliminar. Podés pasarlo a mantenimiento.");
        }
        autos.delete(auto);
    }

    private Auto buscar(Long id) {
        return autos.findById(id).orElseThrow(() -> new NoEncontradoException("No hay un auto con id " + id + "."));
    }
}
