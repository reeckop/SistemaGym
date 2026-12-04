/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.EmpleadoDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con empleado.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IEmpleadoServicios {
    /**
     * Registra empleado.
     * @param empleado valor de empleado que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarEmpleado(EmpleadoDTO empleado) throws NegocioException;

    /**
     * Inicia sesion.
     * @param nip valor de nip que se utilizará en la operación.
     * @param contrasena valor de contrasena que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    EmpleadoDTO iniciarSesion(String nip, String contrasena) throws NegocioException;

    /**
     * Actualiza empleado.
     * @param empleado valor de empleado que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarEmpleado(EmpleadoDTO empleado) throws NegocioException;

    /**
     * Elimina empleado.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void eliminarEmpleado(String id) throws NegocioException;

    /**
     * Consulta todos los empleados.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<EmpleadoDTO> consultarTodosLosEmpleados() throws NegocioException;
}
