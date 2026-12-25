package ar.psa.mesaayuda;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Incidente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;
    private String titulo;
    private String descripcion;
    @Enumerated(EnumType.STRING)
    private Severidad severidad;
    @Enumerated(EnumType.STRING)
    private Estado estado;
    private Long clienteCodigo;
    private String productoCodigo;
    private String versionNumero;
    private Instant fechaRegistro;
    private Instant venceRespuesta;
    private Instant venceResolucion;
    private Instant fechaPrimeraRespuesta;
    private String empleadoLegajo;
    private Instant fechaResolucion;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "incidente_codigo", nullable = false, updatable = false)
    @OrderBy("fecha ASC, id ASC")
    private List<EventoHistorial> historial = new ArrayList<>();

    protected Incidente() {
    }

    public static Incidente registrar(NuevoIncidente datos, Instant ahora, Vencimientos vencimientos, String autor) {
        Incidente incidente = new Incidente();
        incidente.titulo = datos.titulo();
        incidente.descripcion = datos.descripcion();
        incidente.severidad = datos.severidad();
        incidente.estado = Estado.ABIERTO;
        incidente.clienteCodigo = datos.clienteCodigo();
        incidente.productoCodigo = datos.productoCodigo();
        incidente.versionNumero = datos.versionNumero();
        incidente.fechaRegistro = ahora;
        incidente.venceRespuesta = vencimientos.respuesta();
        incidente.venceResolucion = vencimientos.resolucion();
        incidente.historial.add(new EventoHistorial("REGISTRO", null, autor, ahora));
        return incidente;
    }

    void asignar(String legajo, String autor, Instant ahora) {
        if (estado == Estado.CERRADO) {
            throw new OperacionNoPermitida("Un incidente cerrado no cambia");
        }
        empleadoLegajo = legajo;
        historial.add(new EventoHistorial("ASIGNACION", "Responsable: " + legajo, autor, ahora));
    }

    /** Transiciones de la RN-05 y la RN-06. */
    void cambiarEstado(Estado nuevo, String autor, Instant ahora) {
        boolean permitida = switch (estado) {
            case ABIERTO -> nuevo == Estado.EN_CURSO;
            case EN_CURSO -> nuevo == Estado.RESUELTO;
            case RESUELTO -> nuevo == Estado.EN_CURSO || nuevo == Estado.CERRADO;
            case CERRADO -> false;
        };
        if (!permitida) {
            throw new OperacionNoPermitida("No se puede pasar de " + estado + " a " + nuevo);
        }
        if (nuevo == Estado.EN_CURSO && empleadoLegajo == null) {
            throw new OperacionNoPermitida("Falta asignar un responsable");
        }
        String detalle = estado + " -> " + nuevo;
        if (nuevo == Estado.RESUELTO) {
            fechaResolucion = ahora;
        } else if (nuevo == Estado.EN_CURSO) {
            fechaResolucion = null;
        }
        estado = nuevo;
        historial.add(new EventoHistorial("CAMBIO_ESTADO", detalle, autor, ahora));
    }

    /** RN-07: se registra una sola vez. */
    void responder(String detalle, String autor, Instant ahora) {
        if (estado == Estado.CERRADO) {
            throw new OperacionNoPermitida("Un incidente cerrado no cambia");
        }
        if (fechaPrimeraRespuesta != null) {
            throw new OperacionNoPermitida("La primera respuesta ya fue registrada");
        }
        fechaPrimeraRespuesta = ahora;
        historial.add(new EventoHistorial("PRIMERA_RESPUESTA", detalle, autor, ahora));
    }

    List<EventoHistorial> historial() {
        return List.copyOf(historial);
    }

    /** El de primera respuesta mientras no se haya respondido; después, el de resolución. */
    Instant proximoVencimiento() {
        return fechaPrimeraRespuesta == null ? venceRespuesta : venceResolucion;
    }

    public Long getCodigo() { return codigo; }
    public String getEmpleadoLegajo() { return empleadoLegajo; }
    public Instant getFechaPrimeraRespuesta() { return fechaPrimeraRespuesta; }
    public Instant getFechaResolucion() { return fechaResolucion; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public Severidad getSeveridad() { return severidad; }
    public Estado getEstado() { return estado; }
    public Long getClienteCodigo() { return clienteCodigo; }
    public String getProductoCodigo() { return productoCodigo; }
    public String getVersionNumero() { return versionNumero; }
    public Instant getFechaRegistro() { return fechaRegistro; }
    public Instant getVenceRespuesta() { return venceRespuesta; }
    public Instant getVenceResolucion() { return venceResolucion; }
}
