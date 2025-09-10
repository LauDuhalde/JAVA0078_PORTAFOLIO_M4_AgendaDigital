package cl.clases;

import java.util.Date;
import java.util.Objects;

/**
 * La clase {@code Tarea} representa una actividad dentro de la agenda.
 * Contiene un identificador único, descripción, fecha con hora y estado.
 * 
 * <p>Los estados válidos son: {@code pendiente} y {@code completada}.</p>
 * 
 * @author Laura Duhalde
 */
public class Tarea {
    private String id;
    private String descripción;
    private Date fecha;
    private String estado;

    /**
     * Construye una nueva tarea con los datos proporcionados.
     *
     * @param id identificador único de la tarea
     * @param descripción detalle o título de la tarea
     * @param fecha fecha y hora de la tarea
     * @param estado estado de la tarea ("pendiente" o "completada")
     * @throws IllegalArgumentException si el estado no es válido
     */
    public Tarea(String id, String descripción, Date fecha, String estado) {
        if (!estado.equals("pendiente") && !estado.equals("completada")) {
            throw new IllegalArgumentException("El estado debe ser 'pendiente' o 'completada'");
        }
        this.id = id;
        this.descripción = descripción;
        this.fecha = fecha;
        this.estado = estado;
    }

    /** @return el identificador de la tarea */
    public String getId() { return id; }

    /** @param id el nuevo identificador de la tarea */
    public void setId(String id) { this.id = id; }

    /** @return la descripción de la tarea */
    public String getDescripción() { return descripción; }

    /** @param descripción la nueva descripción de la tarea */
    public void setDescripción(String descripción) { this.descripción = descripción; }

    /** @return la fecha y hora de la tarea */
    public Date getFecha() { return fecha; }

    /** @param fecha la nueva fecha de la tarea */
    public void setFecha(Date fecha) { this.fecha = fecha; }

    /** @return el estado de la tarea */
    public String getEstado() { return estado; }

    /** @param estado el nuevo estado de la tarea */
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Tarea [id=" + id + ", descripción=" + descripción + ", fecha=" + fecha + ", estado=" + estado + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        Tarea other = (Tarea) obj;
        return Objects.equals(id, other.id);
    }
}
