package uy.automotorax.alquiler;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlquilerRepository extends JpaRepository<Alquiler, Long> {

    // El EntityGraph trae cliente y auto en la misma consulta (sin N+1).
    @EntityGraph(attributePaths = { "cliente", "auto" })
    List<Alquiler> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = { "cliente", "auto" })
    List<Alquiler> findByEstadoOrderByIdDesc(EstadoAlquiler estado);

    boolean existsByAutoId(Long autoId);

    boolean existsByClienteId(Long clienteId);
}
