/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.persistencia.interfaces;

import gym.persistencia.entidades.Empleado;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con empleado.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IEmpleadoDAO {
    
    /**
     * Guarda la operación solicitada.
     * @param empleado valor de empleado que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Empleado empleado) throws PersistenciaException;

    /**
     * Actualiza la operación solicitada.
     * @param empleado valor de empleado que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Empleado empleado) throws PersistenciaException;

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
    Empleado obtenerPorId(String id) throws PersistenciaException;

    /**
     * Obtiene por nip.
     * @param nip valor de nip que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    Empleado obtenerPorNip(String nip) throws PersistenciaException;

    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Empleado> obtenerTodos() throws PersistenciaException;
    
}
