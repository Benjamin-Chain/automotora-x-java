package uy.automotorax;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.RepeatedTest;

/** Dos personas piden el mismo auto en el mismo instante: uno lo consigue y el otro recibe 409. */
class ConcurrenciaTest extends PruebaDeApi {

    @RepeatedTest(5)
    void dosPedidosSimultaneosNoAlquilanElMismoAuto() throws Exception {
        String primerCliente = registrarCliente();
        String segundoCliente = registrarCliente();
        long autoId = crearAuto("1800");
        CountDownLatch largada = new CountDownLatch(1);

        List<Integer> estados;
        try (ExecutorService hilos = Executors.newFixedThreadPool(2)) {
            Future<Integer> primero = hilos.submit(alquilar(largada, primerCliente, autoId));
            Future<Integer> segundo = hilos.submit(alquilar(largada, segundoCliente, autoId));
            largada.countDown();
            estados = List.of(primero.get(30, TimeUnit.SECONDS), segundo.get(30, TimeUnit.SECONDS));
        }

        assertThat(estados).containsExactlyInAnyOrder(201, 409);
        long activosDelAuto = getAdmin("/api/alquileres?estado=ACTIVO").lista().stream()
                .filter(alquiler -> ((Number) alquiler.get("autoId")).longValue() == autoId)
                .count();
        assertThat(activosDelAuto).isEqualTo(1);
    }

    private Callable<Integer> alquilar(CountDownLatch largada, String cedula, long autoId) {
        return () -> {
            largada.await();
            return post("/api/alquileres", Map.of("cedula", cedula, "autoId", autoId, "dias", 2)).estado();
        };
    }
}
