package gym.persistencia.interfaces;

import gym.persistencia.entidades.Producto;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con producto.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IProductoDAO {
    /**
     * Guarda la operación solicitada.
     * @param producto valor de producto que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Producto producto) throws PersistenciaException;
    /**
     * Actualiza la operación solicitada.
     * @param producto valor de producto que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Producto producto) throws PersistenciaException;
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
    Producto obtenerPorId(String id) throws PersistenciaException;
    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Producto> obtenerTodos() throws PersistenciaException;
}
