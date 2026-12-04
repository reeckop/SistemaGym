/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.InscripcionDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con inscripción.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IInscripcionServicios {
    /**
     * Registra inscripcion.
     * @param inscripcion valor de inscripcion que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarInscripcion(InscripcionDTO inscripcion) throws NegocioException;
    /**
     * Actualiza inscripcion.
     * @param inscripcion valor de inscripcion que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarInscripcion(InscripcionDTO inscripcion) throws NegocioException;
    /**
     * Elimina inscripcion.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void eliminarInscripcion(String id) throws NegocioException;
    /**
     * Consulta todas las inscripciones.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<InscripcionDTO> consultarTodasLasInscripciones() throws NegocioException;
}
