package ar.psa.mesaayuda;

import static ar.psa.mesaayuda.CucumberSpringConfig.LUNES_10;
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
import java.time.Duration;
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

    @Autowired
    private RelojDePrueba reloj;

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

    @Dado("un incidente {string} registrado hace {int} minutos")
    public void registradoHaceMinutos(String severidad, int minutos) throws Exception {
        registrarHace(severidad, Duration.ofMinutes(minutos));
    }

    @Dado("un incidente {string} registrado hace {int} horas")
    public void registradoHaceHoras(String severidad, int horas) throws Exception {
        registrarHace(severidad, Duration.ofHours(horas));
    }

    @Dado("un incidente con primera respuesta")
    public void conPrimeraRespuesta() throws Exception {
        registrar();
        responder();
        assertEquals(200, resultado.getResponse().getStatus());
    }

    @Dado("un incidente en estado {string}")
    public void enEstado(String estado) throws Exception {
        registrar();
        asignar("1001");
        cambiarA("EN_CURSO");
        if (!estado.equals("EN_CURSO")) {
            cambiarA("RESUELTO");
        }
        if (estado.equals("CERRADO")) {
            cambiarA("CERRADO");
        }
    }

    @Cuando("registro la primera respuesta")
    public void registroLaPrimeraRespuesta() throws Exception {
        responder();
    }

    @Cuando("registro otra primera respuesta")
    public void registroOtraPrimeraRespuesta() throws Exception {
        responder();
    }

    @Cuando("lo paso a {string}")
    public void loPasoA(String estado) throws Exception {
        cambiarA(estado);
    }

    @Entonces("el plazo de respuesta está cumplido")
    public void respuestaCumplida() throws Exception {
        verificarSlaRespuesta("CUMPLIDO");
    }

    @Entonces("el plazo de respuesta está incumplido")
    public void respuestaIncumplida() throws Exception {
        verificarSlaRespuesta("INCUMPLIDO");
    }

    @Entonces("queda registrada la fecha de resolución")
    public void quedaLaFechaDeResolucion() throws Exception {
        assertTrue(cuerpo(resultado).hasNonNull("fechaResolucion"));
    }

    @Entonces("se borra la fecha de resolución")
    public void seBorraLaFechaDeResolucion() throws Exception {
        assertTrue(cuerpo(resultado).has("fechaResolucion"));
        assertTrue(cuerpo(resultado).get("fechaResolucion").isNull());
    }

    @Entonces("el historial conserva la resolución anterior")
    public void conservaLaResolucion() throws Exception {
        consultoSuHistorial();
        boolean conserva = false;
        for (JsonNode evento : historial) {
            conserva = conserva || evento.path("detalle").asText().endsWith("-> RESUELTO");
        }
        assertTrue(conserva);
    }

    private void responder() throws Exception {
        resultado = enviar(post("/api/incidentes/{codigo}/primera-respuesta", codigo),
                Map.of("detalle", "Estamos revisando el caso."));
    }

    private void cambiarA(String estado) throws Exception {
        intentoPasarlo(estado);
        assertEquals(200, resultado.getResponse().getStatus());
    }

    private void verificarSlaRespuesta(String esperado) throws Exception {
        assertEquals(200, resultado.getResponse().getStatus());
        assertEquals(esperado, cuerpo(resultado).get("slaRespuesta").asText());
    }

    private void registrarHace(String severidad, Duration antiguedad) throws Exception {
        reloj.fijar(LUNES_10.toInstant().minus(antiguedad));
        registrar(severidad);
        reloj.fijar(LUNES_10.toInstant());
    }

    private void registrar() throws Exception {
        registrar("S2");
    }

    private void registrar(String severidad) throws Exception {
        Map<String, Object> pedido = Map.of(
                "clienteCodigo", 1,
                "productoCodigo", "1",
                "versionNumero", "2.0",
                "titulo", "No se exportan reportes",
                "descripcion", "La exportación devuelve un error.",
                "severidad", severidad);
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
