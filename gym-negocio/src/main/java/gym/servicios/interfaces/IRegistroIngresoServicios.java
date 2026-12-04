/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.RegistroIngresoDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con registro ingreso.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IRegistroIngresoServicios {
    /**
     * Registra ingreso.
     * @param registro valor de registro que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarIngreso(RegistroIngresoDTO registro) throws NegocioException;
    /**
     * Consulta ingresos por cliente.
     * @param idCliente identificador de cliente.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<RegistroIngresoDTO> consultarIngresosPorCliente(String idCliente) throws NegocioException;
    /**
     * Consulta todos los ingresos.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<RegistroIngresoDTO> consultarTodosLosIngresos() throws NegocioException;
}
