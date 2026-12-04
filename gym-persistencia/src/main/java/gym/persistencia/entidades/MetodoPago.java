package gym.persistencia.entidades;

import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Entidad que representa la forma de pago utilizada (Efectivo, Tarjeta, Transferencia, etc.).
 *
 * @author PC GAMER MASTER RACE
 */
public class MetodoPago {

    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idMetodoPago;
    
    private String nombre;

    /**
     * Crea una instancia de metodo pago.
     */
    public MetodoPago() {
    }

    /**
     * Crea una instancia de metodo pago.
     * @param idMetodoPago identificador de metodo pago.
     * @param nombre valor de nombre que se utilizará en la operación.
     */
    public MetodoPago(String idMetodoPago, String nombre) {
        this.idMetodoPago = idMetodoPago;
        this.nombre = nombre;
    }

    /**
     * Devuelve el valor de id metodo pago.
     * @return texto resultante.
     */
    public String getIdMetodoPago() {
        return idMetodoPago;
    }

    /**
     * Establece el valor de id metodo pago.
     * @param idMetodoPago identificador de metodo pago.
     */
    public void setIdMetodoPago(String idMetodoPago) {
        this.idMetodoPago = idMetodoPago;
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
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "MetodoPago{" + "idMetodoPago=" + idMetodoPago + ", nombre=" + nombre + '}';
    }

   
}
