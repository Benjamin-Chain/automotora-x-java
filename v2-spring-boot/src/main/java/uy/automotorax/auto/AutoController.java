package uy.automotorax.auto;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/autos")
@Tag(name = "Autos", description = "Catálogo público y gestión de la flota")
public class AutoController {

    private final AutoService autos;

    public AutoController(AutoService autos) {
        this.autos = autos;
    }

    @GetMapping
    @Operation(summary = "Lista los autos", description = "Se puede filtrar por estado, por ejemplo ?estado=DISPONIBLE.")
    public List<AutoResponse> listar(@RequestParam(required = false) EstadoAuto estado) {
        return autos.listar(estado);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Muestra un auto")
    public AutoResponse obtener(@PathVariable Long id) {
        return autos.obtener(id);
    }

    @PostMapping
    @Operation(summary = "Agrega un auto a la flota")
    @SecurityRequirement(name = "admin")
    public ResponseEntity<AutoResponse> crear(@Valid @RequestBody AutoRequest pedido) {
        AutoResponse creado = autos.crear(pedido);
        return ResponseEntity.created(URI.create("/api/autos/" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifica un auto")
    @SecurityRequirement(name = "admin")
    public AutoResponse modificar(@PathVariable Long id, @Valid @RequestBody AutoRequest pedido) {
        return autos.modificar(id, pedido);
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Pasa un auto a mantenimiento o lo vuelve a habilitar")
    @SecurityRequirement(name = "admin")
    public AutoResponse cambiarEstado(@PathVariable Long id, @Valid @RequestBody CambioEstadoRequest pedido) {
        return autos.cambiarEstado(id, pedido.estado());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Elimina un auto sin alquileres")
    @SecurityRequirement(name = "admin")
    public void eliminar(@PathVariable Long id) {
        autos.eliminar(id);
    }
}
