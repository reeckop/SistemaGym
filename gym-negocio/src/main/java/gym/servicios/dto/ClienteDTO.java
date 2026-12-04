/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

import java.time.LocalDate;

/**
 * Transporta los datos de cliente entre las capas del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class ClienteDTO {
    private String idCliente;
    private String nombre;
    private String apellido;
    private String telefono;
    private LocalDate fechaIngreso;
    private String idMembresia;
    private LocalDate fechaInicioMembresia;
    private LocalDate fechaFinMembresia;

    /**
     * Crea una instancia de cliente dto.
     */
    public ClienteDTO() {
    }

    /**
     * Crea una instancia de cliente dto.
     * @param idCliente identificador de cliente.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param apellido valor de apellido que se utilizará en la operación.
     * @param telefono valor de telefono que se utilizará en la operación.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     * @param idMembresia identificador de membresia.
     */
    public ClienteDTO(String idCliente, String nombre, String apellido, String telefono, LocalDate fechaIngreso, String idMembresia) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.fechaIngreso = fechaIngreso;
        this.idMembresia = idMembresia;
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
     * Devuelve el valor de apellido.
     * @return texto resultante.
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Establece el valor de apellido.
     * @param apellido valor de apellido que se utilizará en la operación.
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Devuelve el valor de telefono.
     * @return texto resultante.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el valor de telefono.
     * @param telefono valor de telefono que se utilizará en la operación.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Devuelve el valor de fecha ingreso.
     * @return valor solicitado.
     */
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * Establece el valor de fecha ingreso.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     */
    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Devuelve el valor de id membresia.
     * @return texto resultante.
     */
    public String getIdMembresia() {
        return idMembresia;
    }

    /**
     * Establece el valor de id membresia.
     * @param idMembresia identificador de membresia.
     */
    public void setIdMembresia(String idMembresia) {
        this.idMembresia = idMembresia;
    }

    /**
     * Devuelve el valor de fecha inicio membresia.
     * @return valor solicitado.
     */
    public LocalDate getFechaInicioMembresia() {
        return fechaInicioMembresia;
    }

    /**
     * Establece el valor de fecha inicio membresia.
     * @param fechaInicioMembresia valor de fecha inicio membresia que se utilizará en la operación.
     */
    public void setFechaInicioMembresia(LocalDate fechaInicioMembresia) {
        this.fechaInicioMembresia = fechaInicioMembresia;
    }

    /**
     * Devuelve el valor de fecha fin membresia.
     * @return valor solicitado.
     */
    public LocalDate getFechaFinMembresia() {
        return fechaFinMembresia;
    }

    /**
     * Establece el valor de fecha fin membresia.
     * @param fechaFinMembresia valor de fecha fin membresia que se utilizará en la operación.
     */
    public void setFechaFinMembresia(LocalDate fechaFinMembresia) {
        this.fechaFinMembresia = fechaFinMembresia;
    }
}