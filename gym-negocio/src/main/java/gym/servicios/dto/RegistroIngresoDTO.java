/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

import gym.servicios.enums.EstadoRegistroIngreso;
import java.time.LocalDateTime;

/**
 * Transporta los datos de un registro de ingreso.
 *
 * @author PC GAMER MASTER RACE
 */
public class RegistroIngresoDTO {
    private String idAcceso;
    private LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;
    private EstadoRegistroIngreso estado;
    private String idCliente;

    /**
     * Crea una instancia de registro ingreso dto.
     */
    public RegistroIngresoDTO() {
    }

    /**
     * Crea una instancia de registro ingreso dto.
     * @param idAcceso identificador de acceso.
     * @param fechaHoraEntrada valor de fecha hora entrada que se utilizará en la operación.
     * @param fechaHoraSalida valor de fecha hora salida que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param idCliente identificador de cliente.
     */
    public RegistroIngresoDTO(String idAcceso, LocalDateTime fechaHoraEntrada, LocalDateTime fechaHoraSalida, EstadoRegistroIngreso estado, String idCliente) {
        this.idAcceso = idAcceso;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoraSalida = fechaHoraSalida;
        this.estado = estado;
        this.idCliente = idCliente;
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
}