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
import gym.persistencia.interfaces.IVentaDAO;
import gym.persistencia.entidades.Venta;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 * Implementa las operaciones de persistencia para ventas.
 *
 * @author PC GAMER MASTER RACE
 */
public class VentasDAO extends BaseDAO implements IVentaDAO {

    private static final String NOMBRE_COLECCION = "ventas";
    
    /**
     * Crea una instancia de ventas dao.
     * @param sesion valor de sesion que se utilizará en la operación.
     */
    public VentasDAO(ClientSession sesion) { 
        super(sesion); 
    }

    /**
     * Guarda la operación solicitada.
     * @param venta valor de venta que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void guardar(Venta venta) throws PersistenciaException {
        try {
            MongoCollection<Venta> coleccion = obtenerColeccion(NOMBRE_COLECCION, Venta.class);
            coleccion.insertOne(venta);
        } catch (MongoException e) {
            throw new PersistenciaException("Error al guardar la venta.");
        }
    }
    
    /**
     * Actualiza venta.
     * @param venta valor de venta que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void actualizarVenta(Venta venta) throws PersistenciaException {
        try {
            MongoCollection<Venta> coleccion = obtenerColeccion(NOMBRE_COLECCION, Venta.class);
            ObjectId id = new ObjectId(venta.getIdVenta());
            UpdateResult resultado = coleccion.replaceOne(Filters.eq("_id", id), venta);

            if (resultado.getMatchedCount() == 0) {
                throw new PersistenciaException("No se encontró la venta que se desea actualizar.");
            }

        } catch (MongoException e) {
            throw new PersistenciaException("Error al actualizar la venta.", e);
        }
    }

    /**
     * Obtiene por id.
     * @param id valor de id que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public Venta obtenerPorId(String id) throws PersistenciaException {
        try {
            MongoCollection<Venta> coleccion = obtenerColeccion(NOMBRE_COLECCION, Venta.class);
            return coleccion.find(Filters.eq("_id", new ObjectId(id))).first();
        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener la venta.");
        }
    }

    /**
     * Obtiene todas.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public List<Venta> obtenerTodas() throws PersistenciaException {
        try {
            MongoCollection<Venta> coleccion = obtenerColeccion(NOMBRE_COLECCION, Venta.class);
            return coleccion.find().into(new ArrayList<>());
        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener las ventas.");
        }
    }
    
}
