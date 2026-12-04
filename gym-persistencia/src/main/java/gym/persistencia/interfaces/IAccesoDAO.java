package gym.persistencia.interfaces;

import gym.persistencia.entidades.RegistroIngreso;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con acceso.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IAccesoDAO {
    /**
     * Guarda la operación solicitada.
     * @param registro valor de registro que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(RegistroIngreso registro) throws PersistenciaException;
    /**
     * Obtiene por cliente.
     * @param idCliente identificador de cliente.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<RegistroIngreso> obtenerPorCliente(String idCliente) throws PersistenciaException;
    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<RegistroIngreso> obtenerTodos() throws PersistenciaException;
}
