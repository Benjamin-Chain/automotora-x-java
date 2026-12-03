package uy.automotorax.config;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;

/** La raíz lleva a la documentación interactiva. */
@Hidden
@RestController
class InicioController {

    @GetMapping("/")
    ResponseEntity<Void> inicio() {
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create("/swagger-ui.html")).build();
    }
}
