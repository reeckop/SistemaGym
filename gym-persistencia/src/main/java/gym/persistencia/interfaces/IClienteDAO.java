package gym.persistencia.interfaces;

import gym.persistencia.entidades.Cliente;
import gym.persistencia.entidades.ClienteConComprasMembresia;
import gym.persistencia.entidades.CompraMembresia;
import gym.persistencia.entidades.Membresia;
import gym.persistencia.excepciones.PersistenciaException;
import java.time.LocalDate;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con cliente.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IClienteDAO {
    /**
     * Guarda la operación solicitada.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Cliente cliente) throws PersistenciaException;
    /**
     * Actualiza la operación solicitada.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Cliente cliente) throws PersistenciaException;
    /**
     * Obtiene por id.
     * @param id valor de id que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    Cliente obtenerPorId(String id) throws PersistenciaException;
    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Cliente> obtenerTodos() throws PersistenciaException;
    /**
     * Guarda compra membresia.
     * @param idCliente identificador de cliente.
     * @param membresia valor de membresia que se utilizará en la operación.
     * @param inicio valor de inicio que se utilizará en la operación.
     * @param compra valor de compra que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardarCompraMembresia(String idCliente, Membresia membresia, LocalDate inicio, CompraMembresia compra)
            throws PersistenciaException;
    /**
     * Obtiene clientes con compras membresia.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<ClienteConComprasMembresia> obtenerClientesConComprasMembresia() throws PersistenciaException;
}
