package uy.automotorax.alquiler;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/alquileres")
@Tag(name = "Alquileres", description = "Alquiler y devolución de autos")
public class AlquilerController {

    private final AlquilerService alquileres;

    public AlquilerController(AlquilerService alquileres) {
        this.alquileres = alquileres;
    }

    @PostMapping
    @Operation(summary = "Alquila un auto disponible",
            description = "El cliente se identifica con su cédula; el costo es días × costo diario del auto.")
    public ResponseEntity<AlquilerResponse> alquilar(@Valid @RequestBody AlquilerRequest pedido) {
        AlquilerResponse alquiler = alquileres.alquilar(pedido);
        return ResponseEntity.created(URI.create("/api/alquileres/" + alquiler.id())).body(alquiler);
    }

    @GetMapping
    @Operation(summary = "Lista los alquileres", description = "Se puede filtrar por estado: ACTIVO o FINALIZADO.")
    @SecurityRequirement(name = "admin")
    public List<AlquilerResponse> listar(@RequestParam(required = false) EstadoAlquiler estado) {
        return alquileres.listar(estado);
    }

    @PostMapping("/{id}/devolucion")
    @Operation(summary = "Registra la devolución y deja el auto disponible")
    @SecurityRequirement(name = "admin")
    public AlquilerResponse registrarDevolucion(@PathVariable Long id) {
        return alquileres.registrarDevolucion(id);
    }
}
