/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

import gym.servicios.enums.EstadoPago;
import java.time.LocalDateTime;

/**
 * Transporta los datos de pago entre las capas del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class PagoDTO {
    private String idPago;
    private double monto;
    private LocalDateTime fechaHora;
    private EstadoPago estado;
    private MetodoPagoDTO metodoPago;

    /**
     * Crea una instancia de pago dto.
     */
    public PagoDTO() {
    }

    /**
     * Crea una instancia de pago dto.
     * @param idPago identificador de pago.
     * @param monto valor de monto que se utilizará en la operación.
     * @param fechaHora valor de fecha hora que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param metodoPago valor de metodo pago que se utilizará en la operación.
     */
    public PagoDTO(String idPago, double monto, LocalDateTime fechaHora, EstadoPago estado, MetodoPagoDTO metodoPago) {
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
     * @return objeto con los datos obtenidos.
     */
    public MetodoPagoDTO getMetodoPago() {
        return metodoPago;
    }

    /**
     * Establece el valor de metodo pago.
     * @param metodoPago valor de metodo pago que se utilizará en la operación.
     */
    public void setMetodoPago(MetodoPagoDTO metodoPago) {
        this.metodoPago = metodoPago;
    }
}