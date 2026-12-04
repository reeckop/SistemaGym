package gym.persistencia.entidades;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Representa la entidad persistente de curso.
 *
 * @author PC GAMER MASTER RACE
 */
public class Curso {
    
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idCurso;
    
    private String nombre;
    private double precio;
    private int cupo;
    private String imagen;
    private List<Horario> horarios = new ArrayList<>();

    /**
     * Crea una instancia de curso.
     */
    public Curso() {
    }

    /**
     * Crea una instancia de curso.
     * @param idCurso identificador de curso.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param precio valor de precio que se utilizará en la operación.
     * @param cupo valor de cupo que se utilizará en la operación.
     * @param imagen valor de imagen que se utilizará en la operación.
     */
    public Curso(String idCurso, String nombre, double precio, int cupo, String imagen) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.precio = precio;
        this.cupo = cupo;
        this.imagen = imagen;
    }

    /**
     * Devuelve el valor de id curso.
     * @return texto resultante.
     */
    public String getIdCurso() {
        return idCurso;
    }

    /**
     * Establece el valor de id curso.
     * @param idCurso identificador de curso.
     */
    public void setIdCurso(String idCurso) {
        this.idCurso = idCurso;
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
     * Devuelve el valor de cupo.
     * @return valor calculado.
     */
    public int getCupo() {
        return cupo;
    }

    /**
     * Establece el valor de cupo.
     * @param cupo valor de cupo que se utilizará en la operación.
     */
    public void setCupo(int cupo) {
        this.cupo = cupo;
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
     * Devuelve el valor de horarios.
     * @return lista con los resultados.
     */
    public List<Horario> getHorarios() {
        return horarios;
    }

    /**
     * Establece el valor de horarios.
     * @param horarios valor de horarios que se utilizará en la operación.
     */
    public void setHorarios(List<Horario> horarios) {
        this.horarios = horarios;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Curso{" + "idCurso=" + idCurso + ", nombre=" + nombre + ", precio=" + precio + ", cupo=" + cupo + ", imagen=" + imagen + ", horarios=" + horarios + '}';
    }

}
