/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

import gym.servicios.enums.EstadoInscripcion;
import java.time.LocalDate;

/**
 * Transporta los datos de inscripción entre las capas del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class InscripcionDTO {
    private String idInscripcion;
    private LocalDate fecha;
    private EstadoInscripcion estado;
    private String idCliente;
    private HorarioDTO horario;

    /**
     * Crea una instancia de inscripcion dto.
     */
    public InscripcionDTO() {
    }

    /**
     * Crea una instancia de inscripcion dto.
     * @param idInscripcion identificador de inscripcion.
     * @param fecha valor de fecha que se utilizará en la operación.
     * @param estado valor de estado que se utilizará en la operación.
     * @param idCliente identificador de cliente.
     * @param horario valor de horario que se utilizará en la operación.
     */
    public InscripcionDTO(String idInscripcion, LocalDate fecha, EstadoInscripcion estado, String idCliente, HorarioDTO horario) {
        this.idInscripcion = idInscripcion;
        this.fecha = fecha;
        this.estado = estado;
        this.idCliente = idCliente;
        this.horario = horario;
    }

    /**
     * Devuelve el valor de id inscripcion.
     * @return texto resultante.
     */
    public String getIdInscripcion() {
        return idInscripcion;
    }

    /**
     * Establece el valor de id inscripcion.
     * @param idInscripcion identificador de inscripcion.
     */
    public void setIdInscripcion(String idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    /**
     * Devuelve el valor de fecha.
     * @return valor solicitado.
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Establece el valor de fecha.
     * @param fecha valor de fecha que se utilizará en la operación.
     */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /**
     * Devuelve el valor de estado.
     * @return valor solicitado.
     */
    public EstadoInscripcion getEstado() {
        return estado;
    }

    /**
     * Establece el valor de estado.
     * @param estado valor de estado que se utilizará en la operación.
     */
    public void setEstado(EstadoInscripcion estado) {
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

    /**
     * Devuelve el valor de horario.
     * @return objeto con los datos obtenidos.
     */
    public HorarioDTO getHorario() {
        return horario;
    }

    /**
     * Establece el valor de horario.
     * @param horario valor de horario que se utilizará en la operación.
     */
    public void setHorario(HorarioDTO horario) {
        this.horario = horario;
    }
}