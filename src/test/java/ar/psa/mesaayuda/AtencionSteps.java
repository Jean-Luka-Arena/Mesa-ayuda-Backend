package ar.psa.mesaayuda;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

public class AtencionSteps {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper json;

    private long codigo;
    private MvcResult resultado;
    private JsonNode historial;

    @Dado("un incidente registrado")
    public void unIncidenteRegistrado() throws Exception {
        registrar();
    }

    @Dado("un incidente sin responsable")
    public void unIncidenteSinResponsable() throws Exception {
        registrar();
    }

    @Dado("que luego se le asignó un responsable")
    public void seLeAsignoUnResponsable() throws Exception {
        asignar("1001");
        assertEquals(200, resultado.getResponse().getStatus());
    }

    @Cuando("le asigno el empleado {string}")
    public void leAsigno(String legajo) throws Exception {
        asignar(legajo);
    }

    @Cuando("intento pasarlo a {string}")
    public void intentoPasarlo(String estado) throws Exception {
        resultado = enviar(put("/api/incidentes/{codigo}/estado", codigo), Map.of("estado", estado));
    }

    @Cuando("consulto su historial")
    public void consultoSuHistorial() throws Exception {
        MvcResult respuesta = mvc.perform(get("/api/incidentes/{codigo}/historial", codigo)).andReturn();
        assertEquals(200, respuesta.getResponse().getStatus());
        historial = cuerpo(respuesta);
    }

    @Entonces("el responsable es {string}")
    public void elResponsableEs(String legajo) throws Exception {
        assertEquals(200, resultado.getResponse().getStatus());
        assertEquals(legajo, cuerpo(resultado).get("empleadoLegajo").asText());
    }

    @Entonces("el historial registra la asignación")
    public void elHistorialRegistraLaAsignacion() throws Exception {
        consultoSuHistorial();
        assertTrue(tipos().contains("ASIGNACION"), "Eventos: " + tipos());
    }

    @Entonces("la operación es rechazada")
    public void laOperacionEsRechazada() {
        assertEquals(409, resultado.getResponse().getStatus());
    }

    @Entonces("veo el registro y la asignación en ese orden")
    public void veoRegistroYAsignacion() {
        assertEquals(List.of("REGISTRO", "ASIGNACION"), tipos());
    }

    @Entonces("cada evento tiene fecha y autor")
    public void cadaEventoTieneFechaYAutor() {
        for (JsonNode evento : historial) {
            assertFalse(evento.path("fecha").asText().isBlank());
            assertFalse(evento.path("autor").asText().isBlank());
        }
    }

    private void registrar() throws Exception {
        Map<String, Object> pedido = Map.of(
                "clienteCodigo", 1,
                "productoCodigo", "1",
                "versionNumero", "2.0",
                "titulo", "No se exportan reportes",
                "descripcion", "La exportación devuelve un error.",
                "severidad", "S2");
        MvcResult alta = enviar(post("/api/incidentes"), pedido);
        assertEquals(201, alta.getResponse().getStatus());
        codigo = cuerpo(alta).get("codigo").asLong();
    }

    private void asignar(String legajo) throws Exception {
        resultado = enviar(put("/api/incidentes/{codigo}/responsable", codigo),
                Map.of("empleadoLegajo", legajo));
    }

    private MvcResult enviar(MockHttpServletRequestBuilder pedido, Object cuerpo) throws Exception {
        return mvc.perform(pedido
                        .header("X-Usuario-Codigo", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(cuerpo)))
                .andReturn();
    }

    private JsonNode cuerpo(MvcResult respuesta) throws Exception {
        return json.readTree(respuesta.getResponse().getContentAsString());
    }

    private List<String> tipos() {
        List<String> tipos = new ArrayList<>();
        historial.forEach(evento -> tipos.add(evento.get("tipo").asText()));
        return tipos;
    }
}
