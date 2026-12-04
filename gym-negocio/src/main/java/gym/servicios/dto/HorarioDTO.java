/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Transporta los datos de horario entre las capas del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class HorarioDTO {
    private String idHorario;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    /**
     * Crea una instancia de horario dto.
     */
    public HorarioDTO() {
    }

    /**
     * Crea una instancia de horario dto.
     * @param idHorario identificador de horario.
     * @param fecha valor de fecha que se utilizará en la operación.
     * @param horaInicio valor de hora inicio que se utilizará en la operación.
     * @param horaFin valor de hora fin que se utilizará en la operación.
     */
    public HorarioDTO(String idHorario, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        this.idHorario = idHorario;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    /**
     * Devuelve el valor de id horario.
     * @return texto resultante.
     */
    public String getIdHorario() {
        return idHorario;
    }

    /**
     * Establece el valor de id horario.
     * @param idHorario identificador de horario.
     */
    public void setIdHorario(String idHorario) {
        this.idHorario = idHorario;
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
     * Devuelve el valor de hora inicio.
     * @return valor solicitado.
     */
    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    /**
     * Establece el valor de hora inicio.
     * @param horaInicio valor de hora inicio que se utilizará en la operación.
     */
    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    /**
     * Devuelve el valor de hora fin.
     * @return valor solicitado.
     */
    public LocalTime getHoraFin() {
        return horaFin;
    }

    /**
     * Establece el valor de hora fin.
     * @param horaFin valor de hora fin que se utilizará en la operación.
     */
    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }
}