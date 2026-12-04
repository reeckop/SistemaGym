/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.persistencia.dao;

import com.mongodb.MongoException;
import com.mongodb.client.ClientSession;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import gym.persistencia.interfaces.IProductoDAO;
import gym.persistencia.entidades.Producto;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 * Implementa las operaciones de persistencia para productos.
 *
 * @author PC GAMER MASTER RACE
 */
public class ProductosDAO extends BaseDAO implements IProductoDAO {

    private static final String NOMBRE_COLECCION = "productos";
    
    /**
     * Crea una instancia de productos dao.
     * @param sesion valor de sesion que se utilizará en la operación.
     */
    public ProductosDAO(ClientSession sesion) { 
        super(sesion); 
    }

    /**
     * Guarda la operación solicitada.
     * @param producto valor de producto que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void guardar(Producto producto) throws PersistenciaException {
        try {
            MongoCollection<Producto> coleccion = obtenerColeccion(NOMBRE_COLECCION, Producto.class);
            coleccion.insertOne(producto);
        } catch (MongoException e) {
            throw new PersistenciaException("Error al guardar el producto.");
        }
    }

    /**
     * Actualiza la operación solicitada.
     * @param producto valor de producto que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void actualizar(Producto producto) throws PersistenciaException {
        try {
            MongoCollection<Producto> coleccion = obtenerColeccion(NOMBRE_COLECCION, Producto.class);
            ObjectId id = new ObjectId(producto.getIdProducto());
            UpdateResult resultado = coleccion.replaceOne(Filters.eq("_id", id), producto);

            if (resultado.getMatchedCount() == 0) {
                throw new PersistenciaException("No se encontró el producto que se desea actualizar.");
            }
        } catch (MongoException e) {
            throw new PersistenciaException("Error al actualizar el producto.");
        }
    }

    /**
     * Elimina la operación solicitada.
     * @param id valor de id que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void eliminar(String id) throws PersistenciaException {
        try {
            MongoCollection<Producto> coleccion = obtenerColeccion(NOMBRE_COLECCION, Producto.class);
            coleccion.deleteOne(Filters.eq("_id", new ObjectId(id)));
        } catch (MongoException e) {
            throw new PersistenciaException("Error al eliminar el producto.");
        }
    }
    
    /**
     * Obtiene por id.
     * @param id valor de id que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public Producto obtenerPorId(String id) throws PersistenciaException {
        try {
            MongoCollection<Producto> coleccion = obtenerColeccion("productos", Producto.class);

            return coleccion.find(Filters.eq("_id", new ObjectId(id))).first();

        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener el producto.",e);
        }
    }

    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public List<Producto> obtenerTodos() throws PersistenciaException {
        try {
            MongoCollection<Producto> coleccion = obtenerColeccion(NOMBRE_COLECCION, Producto.class);
            return coleccion.find().into(new ArrayList<>());
        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener los productos.");
        }
    }
    
}
