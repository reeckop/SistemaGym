/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Transporta los datos de venta entre las capas del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class VentaDTO {
    private String idVenta;
    private LocalDateTime fechaHora;
    private double subtotal;
    private double descuento;
    private double total;
    private String idCliente;
    private String nombreCliente;
    private String nombreMembresia;
    private boolean compraMembresia;
    private List<DetalleVentaDTO> detalles;
    private PagoDTO pago;

    /**
     * Crea una instancia de venta dto.
     */
    public VentaDTO() {
    }

    /**
     * Crea una instancia de venta dto.
     * @param idVenta identificador de venta.
     * @param fechaHora valor de fecha hora que se utilizará en la operación.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     * @param descuento valor de descuento que se utilizará en la operación.
     * @param total valor de total que se utilizará en la operación.
     * @param idCliente identificador de cliente.
     * @param detalles valor de detalles que se utilizará en la operación.
     * @param pago valor de pago que se utilizará en la operación.
     */
    public VentaDTO(String idVenta, LocalDateTime fechaHora, double subtotal, double descuento, double total, String idCliente, List<DetalleVentaDTO> detalles, PagoDTO pago) {
        this.idVenta = idVenta;
        this.fechaHora = fechaHora;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.total = total;
        this.idCliente = idCliente;
        this.detalles = detalles;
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
     * Devuelve el valor de nombre cliente.
     * @return texto resultante.
     */
    public String getNombreCliente() {
        return nombreCliente;
    }

    /**
     * Establece el valor de nombre cliente.
     * @param nombreCliente valor de nombre cliente que se utilizará en la operación.
     */
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    /**
     * Devuelve el valor de nombre membresia.
     * @return texto resultante.
     */
    public String getNombreMembresia() {
        return nombreMembresia;
    }

    /**
     * Establece el valor de nombre membresia.
     * @param nombreMembresia valor de nombre membresia que se utilizará en la operación.
     */
    public void setNombreMembresia(String nombreMembresia) {
        this.nombreMembresia = nombreMembresia;
    }

    /**
     * Indica si compra membresia.
     * @return true si se cumple la condición; de lo contrario, false.
     */
    public boolean isCompraMembresia() {
        return compraMembresia;
    }

    /**
     * Establece el valor de compra membresia.
     * @param compraMembresia valor de compra membresia que se utilizará en la operación.
     */
    public void setCompraMembresia(boolean compraMembresia) {
        this.compraMembresia = compraMembresia;
    }

    /**
     * Devuelve el valor de detalles.
     * @return lista con los resultados.
     */
    public List<DetalleVentaDTO> getDetalles() {
        return detalles;
    }

    /**
     * Establece el valor de detalles.
     * @param detalles valor de detalles que se utilizará en la operación.
     */
    public void setDetalles(List<DetalleVentaDTO> detalles) {
        this.detalles = detalles;
    }

    /**
     * Devuelve el valor de pago.
     * @return objeto con los datos obtenidos.
     */
    public PagoDTO getPago() {
        return pago;
    }

    /**
     * Establece el valor de pago.
     * @param pago valor de pago que se utilizará en la operación.
     */
    public void setPago(PagoDTO pago) {
        this.pago = pago;
    }
}
