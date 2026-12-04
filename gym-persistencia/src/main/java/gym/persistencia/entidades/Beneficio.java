package gym.persistencia.entidades;

import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Entidad que representa un beneficio otorgado por una membresía.
 *
 * @author PC GAMER MASTER RACE
 */
public class Beneficio {
   
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idBeneficio;
   
    private String nombre;
    private double valor;
    private String unidad;

    /**
     * Crea una instancia de beneficio.
     */
    public Beneficio() {
    }

    /**
     * Crea una instancia de beneficio.
     * @param idBeneficio identificador de beneficio.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param valor valor de valor que se utilizará en la operación.
     * @param unidad valor de unidad que se utilizará en la operación.
     */
    public Beneficio(String idBeneficio, String nombre, double valor, String unidad) {
        this.idBeneficio = idBeneficio;
        this.nombre = nombre;
        this.valor = valor;
        this.unidad = unidad;
    }

    /**
     * Devuelve el valor de id beneficio.
     * @return texto resultante.
     */
    public String getIdBeneficio() {
        return idBeneficio;
    }

    /**
     * Establece el valor de id beneficio.
     * @param idBeneficio identificador de beneficio.
     */
    public void setIdBeneficio(String idBeneficio) {
        this.idBeneficio = idBeneficio;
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
     * Devuelve el valor de valor.
     * @return valor calculado.
     */
    public double getValor() {
        return valor;
    }

    /**
     * Establece el valor de valor.
     * @param valor valor de valor que se utilizará en la operación.
     */
    public void setValor(double valor) {
        this.valor = valor;
    }

    /**
     * Devuelve el valor de unidad.
     * @return texto resultante.
     */
    public String getUnidad() {
        return unidad;
    }

    /**
     * Establece el valor de unidad.
     * @param unidad valor de unidad que se utilizará en la operación.
     */
    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Beneficio{" + "idBeneficio=" + idBeneficio + ", nombre=" + nombre + ", valor=" + valor + ", unidad=" + unidad + '}';
    }

    
}
