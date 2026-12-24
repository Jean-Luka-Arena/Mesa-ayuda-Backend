package ar.psa.mesaayuda;

import static ar.psa.mesaayuda.CucumberSpringConfig.LUNES_10;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

public class RegistrarIncidenteSteps {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper json;

    private MvcResult resultado;

    @Cuando("registro un incidente {string} el lunes a las 10:00")
    public void registro(String severidad) throws Exception {
        enviar(severidad);
    }

    @Cuando("registro un incidente sin severidad")
    public void registroSinSeveridad() throws Exception {
        enviar(null);
    }

    @Entonces("queda en estado {string}")
    public void quedaEnEstado(String estado) throws Exception {
        assertEquals(201, resultado.getResponse().getStatus());
        assertEquals(estado, cuerpo().get("estado").asText());
    }

    @Entonces("la primera respuesta vence {string}")
    public void venceRespuesta(String cuando) throws Exception {
        assertEquals(momento(cuando), Instant.parse(cuerpo().get("venceRespuesta").asText()));
    }

    @Entonces("la resolución vence {string}")
    public void venceResolucion(String cuando) throws Exception {
        assertEquals(momento(cuando), Instant.parse(cuerpo().get("venceResolucion").asText()));
    }

    @Entonces("el registro es rechazado")
    public void rechazado() {
        assertEquals(400, resultado.getResponse().getStatus());
    }

    private void enviar(String severidad) throws Exception {
        Map<String, Object> pedido = new HashMap<>();
        pedido.put("clienteCodigo", 1);
        pedido.put("productoCodigo", "1");
        pedido.put("versionNumero", "2.0");
        pedido.put("titulo", "No se exportan reportes");
        pedido.put("descripcion", "La exportación devuelve un error.");
        pedido.put("severidad", severidad);
        resultado = mvc.perform(post("/api/incidentes")
                        .header("X-Usuario-Codigo", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(pedido)))
                .andReturn();
    }

    private JsonNode cuerpo() throws Exception {
        return json.readTree(resultado.getResponse().getContentAsString());
    }

    /** Admite "lunes HH:mm", "martes HH:mm" y "N días después". */
    private Instant momento(String texto) {
        String[] partes = texto.trim().split(" ");
        if (texto.contains("después")) {
            return LUNES_10.plusDays(Long.parseLong(partes[0])).toInstant();
        }
        ZonedDateTime dia = partes[0].equals("martes") ? LUNES_10.plusDays(1) : LUNES_10;
        String[] hora = partes[1].split(":");
        return dia.withHour(Integer.parseInt(hora[0])).withMinute(Integer.parseInt(hora[1])).toInstant();
    }
}
