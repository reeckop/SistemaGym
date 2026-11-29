package gym.persistencia.dao;

import com.mongodb.MongoException;
import com.mongodb.client.ClientSession;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;
import gym.persistencia.interfaces.IClienteDAO;
import gym.persistencia.entidades.Cliente;
import gym.persistencia.entidades.ClienteConComprasMembresia;
import gym.persistencia.entidades.CompraMembresia;
import gym.persistencia.entidades.Membresia;
import gym.persistencia.excepciones.PersistenciaException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 * Implementa las operaciones de persistencia para cliente.
 *
 * @author PC GAMER MASTER RACE
 */
public class ClienteDAO extends BaseDAO implements IClienteDAO {

    private static final String NOMBRE_COLECCION = "clientes";

    public ClienteDAO(ClientSession sesion) {
        super(sesion);
    }

    @Override
    public void guardar(Cliente cliente) throws PersistenciaException {
        try {
            MongoCollection<Cliente> coleccion = obtenerColeccion(NOMBRE_COLECCION, Cliente.class);

            coleccion.insertOne(obtenerSesion(), cliente);

        } catch (MongoException e) {
            throw new PersistenciaException("Error al guardar el cliente.");
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws PersistenciaException {
        try {
            MongoCollection<Cliente> coleccion = obtenerColeccion(NOMBRE_COLECCION, Cliente.class);
            ObjectId id = new ObjectId(cliente.getIdCliente());
            UpdateResult resultado = coleccion.updateOne(obtenerSesion(), Filters.eq("_id", id),
                    Updates.combine(
                            Updates.set("nombre", cliente.getNombre()),
                            Updates.set("apellido", cliente.getApellido()),
                            Updates.set("telefono", cliente.getTelefono()),
                            Updates.set("fechaIngreso", cliente.getFechaIngreso()),
                            Updates.set("membresia", cliente.getMembresia()),
                            Updates.set("fechaInicioMembresia", cliente.getFechaInicioMembresia()),
                            Updates.set("fechaFinMembresia", cliente.getFechaFinMembresia())));

            if (resultado.getMatchedCount() == 0) {
                throw new PersistenciaException("No se encontró el Cliente que se desea actualizar.");
            }
        } catch (MongoException e) {
            throw new PersistenciaException("Error al actualizar el cliente.", e);
        }
    }

    @Override
    public Cliente obtenerPorId(String id) throws PersistenciaException {
        try {
            MongoCollection<Cliente> coleccion = obtenerColeccion(NOMBRE_COLECCION, Cliente.class);
            return coleccion.find(obtenerSesion(), Filters.eq("_id", new ObjectId(id))).first();
        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener el cliente.", e);
        }
    }

    @Override
    public List<Cliente> obtenerTodos() throws PersistenciaException {
        try {
            MongoCollection<Cliente> coleccion = obtenerColeccion(NOMBRE_COLECCION, Cliente.class);
            return coleccion.find(obtenerSesion()).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener los clientes.", e);
        }
    }

    @Override
    public void guardarCompraMembresia(String idCliente, Membresia membresia, LocalDate inicio, CompraMembresia compra)
            throws PersistenciaException {
        try {
            MongoCollection<Cliente> coleccion = obtenerColeccion(NOMBRE_COLECCION, Cliente.class);
            ObjectId id = new ObjectId(idCliente);
            var cliente = Filters.eq("_id", id);
            var compraRegistrada = Filters.eq("comprasMembresia.idCompra", compra.getIdCompra());
            UpdateResult resultado = coleccion.updateOne(obtenerSesion(),
                    Filters.and(cliente, Filters.ne("comprasMembresia.idCompra", compra.getIdCompra())),
                    Updates.combine(Updates.set("membresia", membresia),
                            Updates.set("fechaInicioMembresia", inicio),
                            Updates.set("fechaFinMembresia", inicio.plusMonths(1)),
                            Updates.push("comprasMembresia", compra)));
            if (resultado.getMatchedCount() == 0
                    && coleccion.countDocuments(obtenerSesion(), Filters.and(cliente, compraRegistrada)) == 0) {
                throw new PersistenciaException("No se encontró el cliente de la compra.");
            }
        } catch (MongoException e) {
            throw new PersistenciaException("Error al guardar la compra de membresía.", e);
        }
    }

    @Override
    public List<ClienteConComprasMembresia> obtenerClientesConComprasMembresia() throws PersistenciaException {
        try {
            var coleccion = obtenerColeccion(NOMBRE_COLECCION, ClienteConComprasMembresia.class);
            return coleccion.find(obtenerSesion(), Filters.exists("comprasMembresia.0"))
                    .projection(Projections.include("nombre", "apellido", "comprasMembresia"))
                    .into(new ArrayList<>());
        } catch (MongoException e) {
            throw new PersistenciaException("Error al consultar las compras de membresía.", e);
        }
    }
}
