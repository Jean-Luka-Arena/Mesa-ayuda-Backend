package ar.psa.mesaayuda;

import io.cucumber.spring.CucumberContextConfiguration;
import java.time.Clock;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

@CucumberContextConfiguration
@SpringBootTest
@AutoConfigureMockMvc
@Import(CucumberSpringConfig.RelojFijo.class)
public class CucumberSpringConfig {

    static final ZoneId ZONA = ZoneId.of("America/Argentina/Buenos_Aires");
    static final ZonedDateTime LUNES_10 = ZonedDateTime.of(2026, 1, 5, 10, 0, 0, 0, ZONA);

    @TestConfiguration
    static class RelojFijo {
        @Bean
        @Primary
        Clock relojDePrueba() {
            return Clock.fixed(LUNES_10.toInstant(), ZONA);
        }
    }
}
