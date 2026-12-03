package uy.automotorax.auto;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

public interface AutoRepository extends JpaRepository<Auto, Long> {

    List<Auto> findAllByOrderByModeloAsc();

    List<Auto> findByEstadoOrderByModeloAsc(EstadoAuto estado);

    boolean existsByMatricula(String matricula);

    /**
     * SELECT ... FOR UPDATE: la fila queda bloqueada hasta que termine la transacción.
     * Si dos pedidos quieren el mismo auto, el segundo espera y después lo ve alquilado.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from Auto a where a.id = :id")
    Optional<Auto> buscarParaActualizar(@Param("id") Long id);
}
