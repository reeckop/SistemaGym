/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.ClienteDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con cliente.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IClienteServicios {
    /**
     * Registra cliente.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarCliente(ClienteDTO cliente) throws NegocioException;
    /**
     * Actualiza cliente.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarCliente(ClienteDTO cliente) throws NegocioException;
    /**
     * Confirma la compra de una membresía para el cliente indicado.
     * @param idCliente identificador de cliente.
     * @param idMembresia identificador de membresia.
     * @param idCompra identificador de compra.
     * @param monto valor de monto que se utilizará en la operación.
     * @param metodo valor de metodo que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void confirmarCompraMembresia(String idCliente, String idMembresia, String idCompra, double monto, String metodo)
            throws NegocioException;
    /**
     * Consulta cliente.
     * @param id valor de id que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    ClienteDTO consultarCliente(String id) throws NegocioException;
    /**
     * Consulta todos los clientes.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<ClienteDTO> consultarTodosLosClientes() throws NegocioException;

    
    
    
}
