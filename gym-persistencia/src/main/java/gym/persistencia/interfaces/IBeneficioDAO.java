/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.persistencia.interfaces;

import gym.persistencia.entidades.Beneficio;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con beneficio.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IBeneficioDAO {
    /**
     * Guarda la operación solicitada.
     * @param beneficio valor de beneficio que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Beneficio beneficio) throws PersistenciaException;
    /**
     * Actualiza la operación solicitada.
     * @param beneficio valor de beneficio que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Beneficio beneficio) throws PersistenciaException;
    /**
     * Elimina la operación solicitada.
     * @param id valor de id que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void eliminar(String id) throws PersistenciaException;
    /**
     * Obtiene por id.
     * @param id valor de id que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    Beneficio obtenerPorId(String id) throws PersistenciaException;
    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Beneficio> obtenerTodos() throws PersistenciaException;
    
}
