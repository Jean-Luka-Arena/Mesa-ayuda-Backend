package ar.psa.mesaayuda;

import static ar.psa.mesaayuda.CucumberSpringConfig.LUNES_10;

import io.cucumber.java.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

public class Hooks {

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private RelojDePrueba reloj;

    /** Cada escenario empieza sin incidentes y el lunes a las 10:00. */
    @Before
    public void reiniciar() {
        jdbc.update("DELETE FROM evento_historial");
        jdbc.update("DELETE FROM incidente");
        reloj.fijar(LUNES_10.toInstant());
    }
}
