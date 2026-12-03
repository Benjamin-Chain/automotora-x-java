package uy.automotorax;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import uy.automotorax.cliente.Cedula;

/**
 * Base de las pruebas de punta a punta: levanta la API en un puerto al azar contra MySQL (Testcontainers)
 * y le pega por HTTP como lo haría cualquier cliente.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(ContenedoresDePrueba.class)
abstract class PruebaDeApi {

    static final String ADMIN = "admin";
    static final String CLAVE = "demo1234";

    @LocalServerPort
    int puerto;

    private RestClient http;

    @BeforeEach
    void prepararCliente() {
        http = RestClient.builder()
                .baseUrl("http://localhost:" + puerto)
                .requestFactory(new JdkClientHttpRequestFactory())
                .build();
    }

    Respuesta get(String ruta) {
        return pedir(HttpMethod.GET, ruta, null, false);
    }

    Respuesta getAdmin(String ruta) {
        return pedir(HttpMethod.GET, ruta, null, true);
    }

    Respuesta post(String ruta, Object cuerpo) {
        return pedir(HttpMethod.POST, ruta, cuerpo, false);
    }

    Respuesta postAdmin(String ruta, Object cuerpo) {
        return pedir(HttpMethod.POST, ruta, cuerpo, true);
    }

    Respuesta pedir(HttpMethod metodo, String ruta, Object cuerpo, boolean comoAdmin) {
        return pedirConClave(metodo, ruta, cuerpo, comoAdmin ? CLAVE : null);
    }

    /** Nunca tira excepción por el código HTTP: las pruebas miran el estado de la respuesta. */
    Respuesta pedirConClave(HttpMethod metodo, String ruta, Object cuerpo, String claveAdmin) {
        RestClient.RequestBodySpec pedido = http.method(metodo).uri(ruta);
        if (claveAdmin != null) {
            pedido = pedido.headers(encabezados -> encabezados.setBasicAuth(ADMIN, claveAdmin));
        }
        if (cuerpo != null) {
            pedido = pedido.contentType(MediaType.APPLICATION_JSON).body(cuerpo);
        }
        ResponseEntity<Object> respuesta = pedido.retrieve()
                .onStatus(estado -> true, (req, res) -> {
                })
                .toEntity(Object.class);
        return new Respuesta(respuesta.getStatusCode().value(), respuesta.getHeaders(), respuesta.getBody());
    }

    String registrarCliente() {
        String cedula = cedulaNueva();
        Respuesta respuesta = post("/api/clientes", Map.of("cedula", cedula, "nombre", "Ana", "apellido", "Prueba",
                "email", "ana." + cedula + "@ejemplo.com"));
        assertThat(respuesta.estado()).isEqualTo(201);
        return cedula;
    }

    long crearAuto(String costoDiario) {
        Respuesta respuesta = postAdmin("/api/autos", Map.of("matricula", matriculaNueva(), "modelo", "Fiat Cronos",
                "color", "Gris", "anio", 2023, "costoDiario", new BigDecimal(costoDiario)));
        assertThat(respuesta.estado()).isEqualTo(201);
        return respuesta.numero("id");
    }

    /** Datos únicos en cada corrida, así las pruebas no dependen del orden ni de corridas anteriores. */
    static String cedulaNueva() {
        String cuerpo = String.valueOf(ThreadLocalRandom.current().nextInt(5_000_000, 9_999_999));
        return cuerpo + Cedula.digitoVerificador(cuerpo);
    }

    static String matriculaNueva() {
        ThreadLocalRandom azar = ThreadLocalRandom.current();
        return "T" + (char) ('A' + azar.nextInt(26)) + (char) ('A' + azar.nextInt(26)) + " "
                + (1000 + azar.nextInt(9000));
    }

    record Respuesta(int estado, HttpHeaders encabezados, Object cuerpo) {

        @SuppressWarnings("unchecked")
        Map<String, Object> json() {
            return (Map<String, Object>) cuerpo;
        }

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> lista() {
            return (List<Map<String, Object>>) cuerpo;
        }

        Object campo(String nombre) {
            return json().get(nombre);
        }

        long numero(String nombre) {
            return ((Number) campo(nombre)).longValue();
        }

        BigDecimal decimal(String nombre) {
            return new BigDecimal(campo(nombre).toString());
        }
    }
}
