package gym.persistencia.entidades;

import gym.persistencia.enums.EstadoMembresia;
import java.time.LocalDate;
import java.util.List;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Representa la entidad persistente de membresía.
 *
 * @author PC GAMER MASTER RACE
 */
public class Membresia {
    
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idMembresia;
    
    private String nombre;
    private double precio;
    private String imagen;
    private EstadoMembresia estado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private List<Beneficio> beneficios;

    /**
     * Crea una instancia de membresia.
     */
    public Membresia() {
    }

    /**
     * Crea una instancia de membresia.
     * @param idMembresia identificador de membresia.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param precio valor de precio que se utilizará en la operación.
     * @param imagen valor de imagen que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param fechaInicio valor de fecha inicio que se utilizará en la operación.
     * @param fechaFin valor de fecha fin que se utilizará en la operación.
     * @param beneficios valor de beneficios que se utilizará en la operación.
     */
    public Membresia(String idMembresia, String nombre, double precio, String imagen, EstadoMembresia estado, LocalDate fechaInicio, LocalDate fechaFin, List<Beneficio> beneficios) {
        this.idMembresia = idMembresia;
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
        this.estado = estado;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.beneficios = beneficios;
    }

    /**
     * Crea una instancia de membresia.
     * @param idMembresia identificador de membresia.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param precio valor de precio que se utilizará en la operación.
     * @param imagen valor de imagen que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param fechaInicio valor de fecha inicio que se utilizará en la operación.
     * @param fechaFin valor de fecha fin que se utilizará en la operación.
     */
    public Membresia(String idMembresia, String nombre, double precio, String imagen, EstadoMembresia estado, LocalDate fechaInicio, LocalDate fechaFin) {
        this.idMembresia = idMembresia;
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
        this.estado = estado;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    /**
     * Devuelve el valor de id membresia.
     * @return texto resultante.
     */
    public String getIdMembresia() {
        return idMembresia;
    }

    /**
     * Establece el valor de id membresia.
     * @param idMembresia identificador de membresia.
     */
    public void setIdMembresia(String idMembresia) {
        this.idMembresia = idMembresia;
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
     * Devuelve el valor de precio.
     * @return valor calculado.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el valor de precio.
     * @param precio valor de precio que se utilizará en la operación.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Devuelve el valor de imagen.
     * @return texto resultante.
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * Establece el valor de imagen.
     * @param imagen valor de imagen que se utilizará en la operación.
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    /**
     * Devuelve el valor de estado.
     * @return valor solicitado.
     */
    public EstadoMembresia getEstado() {
        return estado;
    }

    /**
     * Establece el valor de estado.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public void setEstado(EstadoMembresia estado) {
        this.estado = estado;
    }

    /**
     * Devuelve el valor de fecha inicio.
     * @return valor solicitado.
     */
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    /**
     * Establece el valor de fecha inicio.
     * @param fechaInicio valor de fecha inicio que se utilizará en la operación.
     */
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     * Devuelve el valor de fecha fin.
     * @return valor solicitado.
     */
    public LocalDate getFechaFin() {
        return fechaFin;
    }

    /**
     * Establece el valor de fecha fin.
     * @param fechaFin valor de fecha fin que se utilizará en la operación.
     */
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    /**
     * Devuelve el valor de beneficios.
     * @return lista con los resultados.
     */
    public List<Beneficio> getBeneficios() {
        return beneficios;
    }

    /**
     * Establece el valor de beneficios.
     * @param beneficios valor de beneficios que se utilizará en la operación.
     */
    public void setBeneficios(List<Beneficio> beneficios) {
        this.beneficios = beneficios;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Membresia{" + "idMembresia=" + idMembresia + ", nombre=" + nombre + ", precio=" + precio + ", imagen=" + imagen + ", estado=" + estado + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", beneficios=" + beneficios + '}';
    }
   
}
