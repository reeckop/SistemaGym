package gym.persistencia.entidades;

import gym.persistencia.enums.EstadoPago;
import java.time.LocalDateTime;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Entidad que modela un pago efectuado por una transacción o venta.
 *
 * @author PC GAMER MASTER RACE
 */
public class Pago {
    
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idPago;
    
    private double monto;
    private LocalDateTime fechaHora;
    private EstadoPago estado;
    private MetodoPago metodoPago;

    /**
     * Crea una instancia de pago.
     */
    public Pago() {
    }

    /**
     * Crea una instancia de pago.
     * @param idPago identificador de pago.
     * @param monto valor de monto que se utilizará en la operación.
     * @param fechaHora valor de fecha hora que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public Pago(String idPago, double monto, LocalDateTime fechaHora, EstadoPago estado) {
        this.idPago = idPago;
        this.monto = monto;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    /**
     * Crea una instancia de pago.
     * @param idPago identificador de pago.
     * @param monto valor de monto que se utilizará en la operación.
     * @param fechaHora valor de fecha hora que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param metodoPago valor de metodo pago que se utilizará en la operación.
     */
    public Pago(String idPago, double monto, LocalDateTime fechaHora, EstadoPago estado, MetodoPago metodoPago) {
        this.idPago = idPago;
        this.monto = monto;
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.metodoPago = metodoPago;
    }

    /**
     * Devuelve el valor de id pago.
     * @return texto resultante.
     */
    public String getIdPago() {
        return idPago;
    }

    /**
     * Establece el valor de id pago.
     * @param idPago identificador de pago.
     */
    public void setIdPago(String idPago) {
        this.idPago = idPago;
    }

    /**
     * Devuelve el valor de monto.
     * @return valor calculado.
     */
    public double getMonto() {
        return monto;
    }

    /**
     * Establece el valor de monto.
     * @param monto valor de monto que se utilizará en la operación.
     */
    public void setMonto(double monto) {
        this.monto = monto;
    }

    /**
     * Devuelve el valor de fecha hora.
     * @return valor solicitado.
     */
    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    /**
     * Establece el valor de fecha hora.
     * @param fechaHora valor de fecha hora que se utilizará en la operación.
     */
    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    /**
     * Devuelve el valor de estado.
     * @return valor solicitado.
     */
    public EstadoPago getEstado() {
        return estado;
    }

    /**
     * Establece el valor de estado.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public void setEstado(EstadoPago estado) {
        this.estado = estado;
    }

    /**
     * Devuelve el valor de metodo pago.
     * @return valor solicitado.
     */
    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    /**
     * Establece el valor de metodo pago.
     * @param metodoPago valor de metodo pago que se utilizará en la operación.
     */
    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Pago{" + "idPago=" + idPago + ", monto=" + monto + ", fechaHora=" + fechaHora + ", estado=" + estado + ", metodoPago=" + metodoPago + '}';
    }

}
