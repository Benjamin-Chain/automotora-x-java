package uy.automotorax.cliente;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Registro público y gestión de clientes")
public class ClienteController {

    private final ClienteService clientes;

    public ClienteController(ClienteService clientes) {
        this.clientes = clientes;
    }

    @PostMapping
    @Operation(summary = "Registra un cliente", description = "Valida el dígito verificador de la cédula.")
    public ResponseEntity<ClienteResponse> registrar(@Valid @RequestBody ClienteRequest pedido) {
        ClienteResponse registrado = clientes.registrar(pedido);
        return ResponseEntity.created(URI.create("/api/clientes/" + registrado.cedula())).body(registrado);
    }

    @GetMapping
    @Operation(summary = "Lista los clientes")
    @SecurityRequirement(name = "admin")
    public List<ClienteResponse> listar() {
        return clientes.listar();
    }

    @GetMapping("/{cedula}")
    @Operation(summary = "Busca un cliente por cédula")
    @SecurityRequirement(name = "admin")
    public ClienteResponse obtener(@PathVariable String cedula) {
        return clientes.obtener(cedula);
    }

    @PutMapping("/{cedula}")
    @Operation(summary = "Modifica los datos de un cliente")
    @SecurityRequirement(name = "admin")
    public ClienteResponse modificar(@PathVariable String cedula, @Valid @RequestBody DatosCliente datos) {
        return clientes.modificar(cedula, datos);
    }

    @DeleteMapping("/{cedula}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Elimina un cliente sin alquileres")
    @SecurityRequirement(name = "admin")
    public void eliminar(@PathVariable String cedula) {
        clientes.eliminar(cedula);
    }
}
