/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.CursoDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con curso.
 *
 * @author PC GAMER MASTER RACE
 */
public interface ICursoServicios {
    /**
     * Registra curso.
     * @param curso valor de curso que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarCurso(CursoDTO curso) throws NegocioException;
    /**
     * Actualiza curso.
     * @param curso valor de curso que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarCurso(CursoDTO curso) throws NegocioException;
    /**
     * Elimina curso.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void eliminarCurso(String id) throws NegocioException;
    /**
     * Consulta todos los cursos.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<CursoDTO> consultarTodosLosCursos() throws NegocioException;
}
