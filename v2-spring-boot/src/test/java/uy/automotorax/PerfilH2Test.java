package uy.automotorax;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import uy.automotorax.alquiler.AlquilerRequest;
import uy.automotorax.alquiler.AlquilerResponse;
import uy.automotorax.alquiler.AlquilerService;
import uy.automotorax.alquiler.EstadoAlquiler;
import uy.automotorax.auto.AutoResponse;
import uy.automotorax.auto.AutoService;
import uy.automotorax.auto.EstadoAuto;

/** El perfil h2 (para probar sin MySQL) corre las mismas migraciones y funciona igual. No necesita Docker. */
@SpringBootTest
@ActiveProfiles("h2")
class PerfilH2Test {

    @Autowired
    AutoService autos;

    @Autowired
    AlquilerService alquileres;

    @Test
    void funcionaSinMySqlConLosDatosDeEjemplo() {
        assertThat(autos.listar(null)).hasSize(6);
        List<AutoResponse> disponibles = autos.listar(EstadoAuto.DISPONIBLE);

        AlquilerResponse alquiler = alquileres.alquilar(new AlquilerRequest("41000019", disponibles.getFirst().id(), 2));

        assertThat(alquiler.estado()).isEqualTo(EstadoAlquiler.ACTIVO);
        assertThat(alquiler.cliente()).isEqualTo("Lucía Pereyra");
        assertThat(autos.obtener(alquiler.autoId()).estado()).isEqualTo(EstadoAuto.ALQUILADO);
    }
}
