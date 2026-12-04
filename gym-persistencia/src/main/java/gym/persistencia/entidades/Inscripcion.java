package gym.persistencia.entidades;

import gym.persistencia.enums.EstadoInscripcion;
import gym.persistencia.enums.EstadoRegistroIngreso;
import java.time.LocalDate;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Entidad que modela la inscripción de un cliente en un horario de curso.
 *
 * @author PC GAMER MASTER RACE
 */
public class Inscripcion {
    
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idInscripcion;
    private LocalDate fecha;
    private EstadoInscripcion estado;
    private Cliente cliente;
    private Horario horario;

    /**
     * Crea una instancia de inscripcion.
     */
    public Inscripcion() {
    }

    /**
     * Crea una instancia de inscripcion.
     * @param idInscripcion identificador de inscripcion.
     * @param fecha valor de fecha que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public Inscripcion(String idInscripcion, LocalDate fecha, EstadoInscripcion estado) {
        this.idInscripcion = idInscripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    /**
     * Crea una instancia de inscripcion.
     * @param idInscripcion identificador de inscripcion.
     * @param fecha valor de fecha que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @param horario valor de horario que se utilizará en la operación.
     */
    public Inscripcion(String idInscripcion, LocalDate fecha, EstadoInscripcion estado, Cliente cliente, Horario horario) {
        this.idInscripcion = idInscripcion;
        this.fecha = fecha;
        this.estado = estado;
        this.cliente = cliente;
        this.horario = horario;
    }

    /**
     * Devuelve el valor de id inscripcion.
     * @return texto resultante.
     */
    public String getIdInscripcion() {
        return idInscripcion;
    }

    /**
     * Establece el valor de id inscripcion.
     * @param idInscripcion identificador de inscripcion.
     */
    public void setIdInscripcion(String idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    /**
     * Devuelve el valor de fecha.
     * @return valor solicitado.
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Establece el valor de fecha.
     * @param fecha valor de fecha que se utilizará en la operación.
     */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /**
     * Devuelve el valor de estado.
     * @return valor solicitado.
     */
    public EstadoInscripcion getEstado() {
        return estado;
    }

    /**
     * Establece el valor de estado.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public void setEstado(EstadoInscripcion estado) {
        this.estado = estado;
    }

    /**
     * Devuelve el valor de cliente.
     * @return valor solicitado.
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Establece el valor de cliente.
     * @param cliente valor de cliente que se utilizará en la operación.
     */
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    /**
     * Devuelve el valor de horario.
     * @return valor solicitado.
     */
    public Horario getHorario() {
        return horario;
    }

    /**
     * Establece el valor de horario.
     * @param horario valor de horario que se utilizará en la operación.
     */
    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Inscripcion{" + "idInscripcion=" + idInscripcion + ", fecha=" + fecha + ", estado=" + estado + ", cliente=" + cliente + ", horario=" + horario + '}';
    }
   
}
