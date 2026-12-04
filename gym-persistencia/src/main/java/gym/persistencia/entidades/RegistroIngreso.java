package gym.persistencia.entidades;

import gym.persistencia.enums.EstadoRegistroIngreso;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Entidad que registra el control de acceso/asistencia de los socios al gimnasio.
 *
 * @author PC GAMER MASTER RACE
 */
public class RegistroIngreso {

    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idAcceso;
    
    private LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;
    private EstadoRegistroIngreso estado;
    private Cliente cliente;

    /**
     * Crea una instancia de registro ingreso.
     */
    public RegistroIngreso() {
    }

    /**
     * Crea una instancia de registro ingreso.
     * @param idAcceso identificador de acceso.
     * @param fechaHoraEntrada valor de fecha hora entrada que se utilizará en la operación.
     * @param fechaHoraSalida valor de fecha hora salida que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public RegistroIngreso(String idAcceso, LocalDateTime fechaHoraEntrada, LocalDateTime fechaHoraSalida, EstadoRegistroIngreso estado) {
        this.idAcceso = idAcceso;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoraSalida = fechaHoraSalida;
        this.estado = estado;
    }

    /**
     * Crea una instancia de registro ingreso.
     * @param idAcceso identificador de acceso.
     * @param fechaHoraEntrada valor de fecha hora entrada que se utilizará en la operación.
     * @param fechaHoraSalida valor de fecha hora salida que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param cliente valor de cliente que se utilizará en la operación.
     */
    public RegistroIngreso(String idAcceso, LocalDateTime fechaHoraEntrada, LocalDateTime fechaHoraSalida, EstadoRegistroIngreso estado, Cliente cliente) {
        this.idAcceso = idAcceso;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoraSalida = fechaHoraSalida;
        this.estado = estado;
        this.cliente = cliente;
    }

    /**
     * Devuelve el valor de id acceso.
     * @return texto resultante.
     */
    public String getIdAcceso() {
        return idAcceso;
    }

    /**
     * Establece el valor de id acceso.
     * @param idAcceso identificador de acceso.
     */
    public void setIdAcceso(String idAcceso) {
        this.idAcceso = idAcceso;
    }

    /**
     * Devuelve el valor de fecha hora entrada.
     * @return valor solicitado.
     */
    public LocalDateTime getFechaHoraEntrada() {
        return fechaHoraEntrada;
    }

    /**
     * Establece el valor de fecha hora entrada.
     * @param fechaHoraEntrada valor de fecha hora entrada que se utilizará en la operación.
     */
    public void setFechaHoraEntrada(LocalDateTime fechaHoraEntrada) {
        this.fechaHoraEntrada = fechaHoraEntrada;
    }

    /**
     * Devuelve el valor de fecha hora salida.
     * @return valor solicitado.
     */
    public LocalDateTime getFechaHoraSalida() {
        return fechaHoraSalida;
    }

    /**
     * Establece el valor de fecha hora salida.
     * @param fechaHoraSalida valor de fecha hora salida que se utilizará en la operación.
     */
    public void setFechaHoraSalida(LocalDateTime fechaHoraSalida) {
        this.fechaHoraSalida = fechaHoraSalida;
    }

    /**
     * Devuelve el valor de estado.
     * @return valor solicitado.
     */
    public EstadoRegistroIngreso getEstado() {
        return estado;
    }

    /**
     * Establece el valor de estado.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public void setEstado(EstadoRegistroIngreso estado) {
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
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "RegistroIngreso{" + "idAcceso=" + idAcceso + ", fechaHoraEntrada=" + fechaHoraEntrada + ", fechaHoraSalida=" + fechaHoraSalida + ", estado=" + estado + ", cliente=" + cliente + '}';
    }

    
}
