package uy.automotorax;

import java.time.Clock;
import java.time.ZoneId;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AutomotoraApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutomotoraApplication.class, args);
    }

    /** Las fechas de los alquileres se toman en hora de Uruguay. */
    @Bean
    Clock reloj() {
        return Clock.system(ZoneId.of("America/Montevideo"));
    }
}
