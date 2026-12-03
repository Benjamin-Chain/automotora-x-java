package uy.automotorax;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;

class ApiTest extends PruebaDeApi {

    @Test
    void elCatalogoEsPublicoYSeFiltraPorEstado() {
        Respuesta todos = get("/api/autos");
        assertThat(todos.estado()).isEqualTo(200);
        List<Object> matriculas = todos.lista().stream().map(auto -> auto.get("matricula")).toList();
        assertThat(matriculas).contains("SCA 1015", "SDB 2020");

        Respuesta disponibles = get("/api/autos?estado=DISPONIBLE");
        List<Object> estados = disponibles.lista().stream().map(auto -> auto.get("estado")).distinct().toList();
        assertThat(estados).containsExactly("DISPONIBLE");
    }

    @Test
    void laGestionPideUsuarioDeAdministrador() {
        Map<String, Object> auto = Map.of("matricula", matriculaNueva(), "modelo", "Fiat Mobi", "color", "Blanco",
                "anio", 2022, "costoDiario", 1100);
        assertThat(post("/api/autos", auto).estado()).isEqualTo(401);
        assertThat(get("/api/clientes").estado()).isEqualTo(401);
        assertThat(pedirConClave(HttpMethod.GET, "/api/clientes", null, "clave-incorrecta").estado()).isEqualTo(401);
        assertThat(getAdmin("/api/clientes").estado()).isEqualTo(200);
    }

    @Test
    void altaModificacionYBajaDeAutos() {
        String matricula = matriculaNueva();
        Map<String, Object> datos = new HashMap<>(Map.of("matricula", matricula.toLowerCase().replace(" ", ""),
                "modelo", "Peugeot 208", "color", "Azul", "anio", 2022, "costoDiario", 2100));

        Respuesta creado = postAdmin("/api/autos", datos);
        assertThat(creado.estado()).isEqualTo(201);
        assertThat(creado.campo("matricula")).isEqualTo(matricula);
        assertThat(creado.campo("estado")).isEqualTo("DISPONIBLE");
        long id = creado.numero("id");
        assertThat(creado.encabezados().getLocation()).hasToString("/api/autos/" + id);

        assertThat(postAdmin("/api/autos", datos).estado()).isEqualTo(409);

        datos.put("color", "Rojo");
        Respuesta modificado = pedir(HttpMethod.PUT, "/api/autos/" + id, datos, true);
        assertThat(modificado.estado()).isEqualTo(200);
        assertThat(modificado.campo("color")).isEqualTo("Rojo");

        String rutaEstado = "/api/autos/" + id + "/estado";
        Respuesta enTaller = pedir(HttpMethod.PATCH, rutaEstado, Map.of("estado", "EN_MANTENIMIENTO"), true);
        assertThat(enTaller.campo("estado")).isEqualTo("EN_MANTENIMIENTO");
        assertThat(pedir(HttpMethod.PATCH, rutaEstado, Map.of("estado", "ALQUILADO"), true).estado()).isEqualTo(409);

        assertThat(pedir(HttpMethod.DELETE, "/api/autos/" + id, null, true).estado()).isEqualTo(204);
        assertThat(get("/api/autos/" + id).estado()).isEqualTo(404);
    }

    @Test
    void rechazaDatosInvalidosConElDetalleDeCadaCampo() {
        Respuesta respuesta = post("/api/clientes", Map.of("cedula", "1.234.567-3", "nombre", " ",
                "apellido", "Prueba", "email", "no-es-un-email"));
        assertThat(respuesta.estado()).isEqualTo(400);
        assertThat(respuesta.campo("title")).isEqualTo("Datos inválidos");

        @SuppressWarnings("unchecked")
        Map<String, Object> errores = (Map<String, Object>) respuesta.campo("errores");
        assertThat(errores).containsKeys("cedula", "nombre", "email").doesNotContainKey("apellido");
        assertThat(errores.get("cedula")).isEqualTo("no es una cédula uruguaya válida");
    }

    @Test
    void elAdministradorConsultaModificaYEliminaClientes() {
        String cedula = registrarCliente();
        Respuesta modificado = pedir(HttpMethod.PUT, "/api/clientes/" + cedula, Map.of("nombre", "Ana María",
                "apellido", "Prueba", "email", "ana.maria." + cedula + "@ejemplo.com", "telefono", "099123456"), true);
        assertThat(modificado.estado()).isEqualTo(200);
        assertThat(getAdmin("/api/clientes/" + cedula).campo("nombre")).isEqualTo("Ana María");

        assertThat(pedir(HttpMethod.DELETE, "/api/clientes/" + cedula, null, true).estado()).isEqualTo(204);
        assertThat(getAdmin("/api/clientes/" + cedula).estado()).isEqualTo(404);
    }

    @Test
    void alquilerCompletoDesdeElRegistroHastaLaDevolucion() {
        String cedula = registrarCliente();
        Respuesta repetido = post("/api/clientes", Map.of("cedula", cedula, "nombre", "Otra", "apellido", "Persona",
                "email", "otra." + cedula + "@ejemplo.com"));
        assertThat(repetido.estado()).isEqualTo(409);

        long autoId = crearAuto("1500.00");
        Respuesta alquiler = post("/api/alquileres", Map.of("cedula", cedula, "autoId", autoId, "dias", 3));
        assertThat(alquiler.estado()).isEqualTo(201);
        assertThat(alquiler.campo("estado")).isEqualTo("ACTIVO");
        assertThat(alquiler.decimal("costoTotal")).isEqualByComparingTo("4500");
        assertThat(get("/api/autos/" + autoId).campo("estado")).isEqualTo("ALQUILADO");

        // El mismo auto no se puede alquilar dos veces.
        assertThat(post("/api/alquileres", Map.of("cedula", cedula, "autoId", autoId, "dias", 1)).estado())
                .isEqualTo(409);

        long alquilerId = alquiler.numero("id");
        Respuesta devolucion = postAdmin("/api/alquileres/" + alquilerId + "/devolucion", null);
        assertThat(devolucion.estado()).isEqualTo(200);
        assertThat(devolucion.campo("estado")).isEqualTo("FINALIZADO");
        assertThat(devolucion.campo("devueltoEl")).isNotNull();
        assertThat(get("/api/autos/" + autoId).campo("estado")).isEqualTo("DISPONIBLE");

        assertThat(postAdmin("/api/alquileres/" + alquilerId + "/devolucion", null).estado()).isEqualTo(409);
        // Con historial de alquileres, ni el auto ni el cliente se pueden borrar.
        assertThat(pedir(HttpMethod.DELETE, "/api/autos/" + autoId, null, true).estado()).isEqualTo(409);
        assertThat(pedir(HttpMethod.DELETE, "/api/clientes/" + cedula, null, true).estado()).isEqualTo(409);
    }

    @Test
    void noSeAlquilaSinClienteRegistradoNiAutoExistente() {
        long autoId = crearAuto("1000");
        assertThat(post("/api/alquileres", Map.of("cedula", cedulaNueva(), "autoId", autoId, "dias", 2)).estado())
                .isEqualTo(404);
        assertThat(post("/api/alquileres", Map.of("cedula", registrarCliente(), "autoId", 999_999, "dias", 2))
                .estado()).isEqualTo(404);
    }

    @Test
    void publicaLaDocumentacionOpenApi() {
        Respuesta documentacion = get("/v3/api-docs");
        assertThat(documentacion.estado()).isEqualTo(200);
        @SuppressWarnings("unchecked")
        Map<String, Object> rutas = (Map<String, Object>) documentacion.campo("paths");
        assertThat(rutas).containsKeys("/api/autos", "/api/clientes", "/api/alquileres");

        Respuesta inicio = get("/");
        assertThat(inicio.estado()).isEqualTo(302);
        assertThat(inicio.encabezados().getLocation()).hasToString("/swagger-ui.html");
    }
}
