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
    void guardar(Cliente cliente) throws PersistenciaException;
    void actualizar(Cliente cliente) throws PersistenciaException;
    Cliente obtenerPorId(String id) throws PersistenciaException;
    List<Cliente> obtenerTodos() throws PersistenciaException;
    void guardarCompraMembresia(String idCliente, Membresia membresia, LocalDate inicio, CompraMembresia compra)
            throws PersistenciaException;
    List<ClienteConComprasMembresia> obtenerClientesConComprasMembresia() throws PersistenciaException;
}
