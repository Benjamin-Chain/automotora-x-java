package uy.automotorax.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Automotora X",
        version = "2.0",
        description = "Alquiler de autos: catálogo público, registro de clientes y gestión para administradores. "
                + "Para las rutas con candado, tocá Authorize y entrá con admin / demo1234."))
@SecurityScheme(name = "admin", type = SecuritySchemeType.HTTP, scheme = "basic")
public class OpenApiConfig {
}
