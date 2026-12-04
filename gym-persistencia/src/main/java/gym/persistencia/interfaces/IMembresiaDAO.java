package gym.persistencia.interfaces;

import gym.persistencia.entidades.Membresia;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con membresía.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IMembresiaDAO {
    /**
     * Guarda la operación solicitada.
     * @param membresia valor de membresia que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Membresia membresia) throws PersistenciaException;
    /**
     * Actualiza la operación solicitada.
     * @param membresia valor de membresia que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Membresia membresia) throws PersistenciaException;
    /**
     * Elimina la operación solicitada.
     * @param id valor de id que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void eliminar(String id) throws PersistenciaException;
    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Membresia> obtenerTodos() throws PersistenciaException;
}
