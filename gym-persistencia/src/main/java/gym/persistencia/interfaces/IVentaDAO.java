package gym.persistencia.interfaces;

import gym.persistencia.entidades.Venta;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con venta.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IVentaDAO {
    /**
     * Guarda la operación solicitada.
     * @param venta valor de venta que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Venta venta) throws PersistenciaException;
    /**
     * Actualiza venta.
     * @param venta valor de venta que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizarVenta(Venta venta) throws PersistenciaException;
    /**
     * Obtiene por id.
     * @param id valor de id que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    Venta obtenerPorId(String id) throws PersistenciaException;
    /**
     * Obtiene todas.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Venta> obtenerTodas() throws PersistenciaException;
}
