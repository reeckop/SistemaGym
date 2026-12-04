package gym.persistencia.entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Entidad que representa un cliente/socio registrado en el gimnasio.
 *
 * @author PC GAMER MASTER RACE
 */
public class Cliente {
    
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idCliente;
    
    private String nombre;
    private String apellido;
    private String telefono;
    private LocalDate fechaIngreso;
    private Membresia membresia;
    private LocalDate fechaInicioMembresia;
    private LocalDate fechaFinMembresia;

    /**
     * Crea una instancia de cliente.
     */
    public Cliente() {
    }

    /**
     * Crea una instancia de cliente.
     * @param idCliente identificador de cliente.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param apellido valor de apellido que se utilizará en la operación.
     * @param telefono valor de telefono que se utilizará en la operación.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     */
    public Cliente(String idCliente, String nombre, String apellido, String telefono, LocalDate fechaIngreso) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Crea una instancia de cliente.
     * @param idCliente identificador de cliente.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param apellido valor de apellido que se utilizará en la operación.
     * @param telefono valor de telefono que se utilizará en la operación.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     * @param membresia valor de membresia que se utilizará en la operación.
     */
    public Cliente(String idCliente, String nombre, String apellido, String telefono, LocalDate fechaIngreso, Membresia membresia) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.fechaIngreso = fechaIngreso;
        this.membresia = membresia;
    }

    /**
     * Crea una instancia de cliente.
     * @param idCliente identificador de cliente.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param apellido valor de apellido que se utilizará en la operación.
     * @param telefono valor de telefono que se utilizará en la operación.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     * @param membresia valor de membresia que se utilizará en la operación.
     * @param fechaInicioMembresia valor de fecha inicio membresia que se utilizará en la operación.
     * @param fechaFinMembresia valor de fecha fin membresia que se utilizará en la operación.
     */
    public Cliente(String idCliente, String nombre, String apellido, String telefono, LocalDate fechaIngreso, Membresia membresia, LocalDate fechaInicioMembresia, LocalDate fechaFinMembresia) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.fechaIngreso = fechaIngreso;
        this.membresia = membresia;
        this.fechaInicioMembresia = fechaInicioMembresia;
        this.fechaFinMembresia = fechaFinMembresia;
    }

    /**
     * Devuelve el valor de id cliente.
     * @return texto resultante.
     */
    public String getIdCliente() {
        return idCliente;
    }

    /**
     * Establece el valor de id cliente.
     * @param idCliente identificador de cliente.
     */
    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    /**
     * Devuelve el valor de nombre.
     * @return texto resultante.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el valor de nombre.
     * @param nombre valor de nombre que se utilizará en la operación.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el valor de apellido.
     * @return texto resultante.
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Establece el valor de apellido.
     * @param apellido valor de apellido que se utilizará en la operación.
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Devuelve el valor de telefono.
     * @return texto resultante.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el valor de telefono.
     * @param telefono valor de telefono que se utilizará en la operación.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Devuelve el valor de fecha ingreso.
     * @return valor solicitado.
     */
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * Establece el valor de fecha ingreso.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     */
    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Devuelve el valor de membresia.
     * @return valor solicitado.
     */
    public Membresia getMembresia() {
        return membresia;
    }

    /**
     * Establece el valor de membresia.
     * @param membresia valor de membresia que se utilizará en la operación.
     */
    public void setMembresia(Membresia membresia) {
        this.membresia = membresia;
    }

    /**
     * Devuelve el valor de fecha inicio membresia.
     * @return valor solicitado.
     */
    public LocalDate getFechaInicioMembresia() {
        return fechaInicioMembresia;
    }

    /**
     * Establece el valor de fecha inicio membresia.
     * @param fechaInicioMembresia valor de fecha inicio membresia que se utilizará en la operación.
     */
    public void setFechaInicioMembresia(LocalDate fechaInicioMembresia) {
        this.fechaInicioMembresia = fechaInicioMembresia;
    }

    /**
     * Devuelve el valor de fecha fin membresia.
     * @return valor solicitado.
     */
    public LocalDate getFechaFinMembresia() {
        return fechaFinMembresia;
    }

    /**
     * Establece el valor de fecha fin membresia.
     * @param fechaFinMembresia valor de fecha fin membresia que se utilizará en la operación.
     */
    public void setFechaFinMembresia(LocalDate fechaFinMembresia) {
        this.fechaFinMembresia = fechaFinMembresia;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Cliente{" + "idCliente=" + idCliente + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono + ", fechaIngreso=" + fechaIngreso + ", membresia=" + membresia + '}';
    }

    
}
