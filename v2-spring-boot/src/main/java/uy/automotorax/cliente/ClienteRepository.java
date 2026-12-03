package uy.automotorax.cliente;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByCedula(String cedula);

    boolean existsByCedula(String cedula);

    boolean existsByEmail(String email);

    List<Cliente> findAllByOrderByApellidoAscNombreAsc();
}
