/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.MembresiaDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con membresía.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IMembresiaServicios {
    /**
     * Registra membresia.
     * @param membresia valor de membresia que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarMembresia(MembresiaDTO membresia) throws NegocioException;
    /**
     * Actualiza membresia.
     * @param membresia valor de membresia que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarMembresia(MembresiaDTO membresia) throws NegocioException;
    /**
     * Elimina membresia.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void eliminarMembresia(String id) throws NegocioException;
    /**
     * Consulta todas las membresias.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<MembresiaDTO> consultarTodasLasMembresias() throws NegocioException;
    
}
