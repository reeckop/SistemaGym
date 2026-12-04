/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.PagoDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con pago.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IPagoServicios {
    /**
     * Registra pago.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarPago(PagoDTO pago) throws NegocioException;
    /**
     * Actualiza pago.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarPago(PagoDTO pago) throws NegocioException;
    /**
     * Consulta pago.
     * @param id valor de id que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    PagoDTO consultarPago(String id) throws NegocioException;
    /**
     * Consulta todos los pagos.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<PagoDTO> consultarTodosLosPagos() throws NegocioException;
}
