package ar.psa.mesaayuda;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "evento_historial")
public class EventoHistorial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tipo;
    private String detalle;
    private String autor;
    private Instant fecha;

    protected EventoHistorial() {
    }

    EventoHistorial(String tipo, String detalle, String autor, Instant fecha) {
        this.tipo = tipo;
        this.detalle = detalle;
        this.autor = autor;
        this.fecha = fecha;
    }

    public String getTipo() { return tipo; }
    public String getDetalle() { return detalle; }
    public String getAutor() { return autor; }
    public Instant getFecha() { return fecha; }
}
