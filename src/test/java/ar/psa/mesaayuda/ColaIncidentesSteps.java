package ar.psa.mesaayuda;

import static ar.psa.mesaayuda.CucumberSpringConfig.LUNES_10;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

public class ColaIncidentesSteps {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper json;

    @Autowired
    private RelojDePrueba reloj;

    private MvcResult resultado;

    @Dado("un incidente {string} de severidad {string}")
    public void unIncidente(String titulo, String severidad) throws Exception {
        registrar(titulo, severidad, 0);
    }

    @Dado("un incidente {string} de severidad {string} registrado hace {int} hora(s)")
    public void unIncidenteAnterior(String titulo, String severidad, int horas) throws Exception {
        registrar(titulo, severidad, horas);
    }

    @Cuando("consulto la cola")
    public void consultoLaCola() throws Exception {
        resultado = mvc.perform(get("/api/incidentes")).andReturn();
    }

    @Entonces("{string} aparece antes que {string}")
    public void apareceAntes(String primero, String segundo) throws Exception {
        assertEquals(200, resultado.getResponse().getStatus());
        List<String> titulos = new ArrayList<>();
        for (JsonNode incidente : json.readTree(resultado.getResponse().getContentAsString())) {
            titulos.add(incidente.get("titulo").asText());
        }
        assertTrue(titulos.contains(primero) && titulos.contains(segundo), "Faltan incidentes: " + titulos);
        assertTrue(titulos.indexOf(primero) < titulos.indexOf(segundo), "Orden recibido: " + titulos);
    }

    private void registrar(String titulo, String severidad, int horasAtras) throws Exception {
        reloj.fijar(LUNES_10.toInstant().minus(Duration.ofHours(horasAtras)));
        Map<String, Object> pedido = Map.of(
                "clienteCodigo", 1,
                "productoCodigo", "1",
                "versionNumero", "2.0",
                "titulo", titulo,
                "descripcion", "Descripción de prueba",
                "severidad", severidad);
        MvcResult alta = mvc.perform(post("/api/incidentes")
                        .header("X-Usuario-Codigo", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(pedido)))
                .andReturn();
        assertEquals(201, alta.getResponse().getStatus());
        reloj.fijar(LUNES_10.toInstant());
    }
}
