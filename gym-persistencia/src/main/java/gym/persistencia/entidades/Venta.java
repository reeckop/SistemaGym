package gym.persistencia.entidades;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Entidad que modela una venta realizada en el gimnasio.
 *
 * @author PC GAMER MASTER RACE
 */
public class Venta {
    
    @BsonId
    @BsonRepresentation(BsonType.OBJECT_ID)
    private String idVenta;
    
    private LocalDateTime fechaHora;
    private double subtotal;
    private double descuento;
    private double total;
    private Cliente cliente;
    private List<DetalleVenta> detalles = new ArrayList<>();
    private Pago pago;

    /**
     * Crea una instancia de venta.
     */
    public Venta() {
    }

    /**
     * Crea una instancia de venta.
     * @param idVenta identificador de venta.
     * @param fechaHora valor de fecha hora que se utilizará en la operación.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     * @param descuento valor de descuento que se utilizará en la operación.
     * @param total valor de total que se utilizará en la operación.
     */
    public Venta(String idVenta, LocalDateTime fechaHora, double subtotal, double descuento, double total) {
        this.idVenta = idVenta;
        this.fechaHora = fechaHora;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.total = total;
    }

    /**
     * Crea una instancia de venta.
     * @param idVenta identificador de venta.
     * @param cliente valor de cliente que se utilizará en la operación.
     */
    public Venta(String idVenta, Cliente cliente) {
        this.idVenta = idVenta;
        this.cliente = cliente;
        this.fechaHora = LocalDateTime.now();
        this.detalles = new ArrayList<>();
    }

    /**
     * Crea una instancia de venta.
     * @param idVenta identificador de venta.
     * @param fechaHora valor de fecha hora que se utilizará en la operación.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     * @param descuento valor de descuento que se utilizará en la operación.
     * @param total valor de total que se utilizará en la operación.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @param pago valor de pago que se utilizará en la operación.
     */
    public Venta(String idVenta, LocalDateTime fechaHora, double subtotal, double descuento, double total, Cliente cliente, Pago pago) {
        this.idVenta = idVenta;
        this.fechaHora = fechaHora;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.total = total;
        this.cliente = cliente;
        this.pago = pago;
    }

    /**
     * Devuelve el valor de id venta.
     * @return texto resultante.
     */
    public String getIdVenta() {
        return idVenta;
    }

    /**
     * Establece el valor de id venta.
     * @param idVenta identificador de venta.
     */
    public void setIdVenta(String idVenta) {
        this.idVenta = idVenta;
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
     * Devuelve el valor de subtotal.
     * @return valor calculado.
     */
    public double getSubtotal() {
        return subtotal;
    }

    /**
     * Establece el valor de subtotal.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     */
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    /**
     * Devuelve el valor de descuento.
     * @return valor calculado.
     */
    public double getDescuento() {
        return descuento;
    }

    /**
     * Establece el valor de descuento.
     * @param descuento valor de descuento que se utilizará en la operación.
     */
    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    /**
     * Devuelve el valor de total.
     * @return valor calculado.
     */
    public double getTotal() {
        return total;
    }

    /**
     * Establece el valor de total.
     * @param total valor de total que se utilizará en la operación.
     */
    public void setTotal(double total) {
        this.total = total;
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
     * Devuelve el valor de detalles.
     * @return lista con los resultados.
     */
    public List<DetalleVenta> getDetalles() {
        return detalles;
    }

    /**
     * Establece el valor de detalles.
     * @param detalles valor de detalles que se utilizará en la operación.
     */
    public void setDetalles(List<DetalleVenta> detalles) {
        this.detalles = detalles;
    }

    /**
     * Devuelve el valor de pago.
     * @return valor solicitado.
     */
    public Pago getPago() {
        return pago;
    }

    /**
     * Establece el valor de pago.
     * @param pago valor de pago que se utilizará en la operación.
     */
    public void setPago(Pago pago) {
        this.pago = pago;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Venta{" + "idVenta=" + idVenta + ", fechaHora=" + fechaHora + ", subtotal=" + subtotal + ", descuento=" + descuento + ", total=" + total + ", cliente=" + cliente + ", detalles=" + detalles + ", pago=" + pago + '}';
    }
     
}
