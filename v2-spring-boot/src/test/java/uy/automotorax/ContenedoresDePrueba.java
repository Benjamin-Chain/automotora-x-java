package uy.automotorax;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.mysql.MySQLContainer;
import org.testcontainers.utility.DockerImageName;

/** Un MySQL real en Docker para las pruebas; Spring toma la conexión sola (@ServiceConnection). */
@TestConfiguration(proxyBeanMethods = false)
public class ContenedoresDePrueba {

    @Bean
    @ServiceConnection
    MySQLContainer mysql() {
        return new MySQLContainer(DockerImageName.parse("mysql:8.4"));
    }
}
