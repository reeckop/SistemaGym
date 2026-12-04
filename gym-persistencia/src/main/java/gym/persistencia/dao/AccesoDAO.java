/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.persistencia.dao;

import com.mongodb.MongoException;
import com.mongodb.client.ClientSession;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import gym.persistencia.interfaces.IAccesoDAO;
import gym.persistencia.entidades.RegistroIngreso;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 * Implementa las operaciones de persistencia para acceso.
 *
 * @author PC GAMER MASTER RACE
 */
public class  AccesoDAO extends BaseDAO implements IAccesoDAO {

    private static final String NOMBRE_COLECCION = "accesos";

    /**
     * Crea una instancia de acceso dao.
     * @param sesion valor de sesion que se utilizará en la operación.
     */
    public AccesoDAO(ClientSession sesion) {
        super(sesion);
    }

    /**
     * Guarda la operación solicitada.
     * @param registroIngreso valor de registro ingreso que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void guardar(RegistroIngreso registroIngreso) throws PersistenciaException {
        try {
            MongoCollection<RegistroIngreso> coleccion = obtenerColeccion(NOMBRE_COLECCION, RegistroIngreso.class);
            coleccion.insertOne(obtenerSesion(), registroIngreso);
        } catch (MongoException e) {
            throw new PersistenciaException("Error al guardar el registro de acceso.");
        }
    }

    /**
     * Obtiene por cliente.
     * @param idCliente identificador de cliente.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public List<RegistroIngreso> obtenerPorCliente(String idCliente) throws PersistenciaException {
        try {
            MongoCollection<RegistroIngreso> coleccion = obtenerColeccion(NOMBRE_COLECCION, RegistroIngreso.class);
            return coleccion.find(obtenerSesion(), Filters.eq("cliente._id", new ObjectId(idCliente))).into(new ArrayList<>());
        } catch (MongoException | IllegalArgumentException e) {
            throw new PersistenciaException("Error al obtener los registros de acceso del cliente.");
        }
    }

    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public List<RegistroIngreso> obtenerTodos() throws PersistenciaException {
        try {
            MongoCollection<RegistroIngreso> coleccion = obtenerColeccion(NOMBRE_COLECCION, RegistroIngreso.class);
            return coleccion.find(obtenerSesion()).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener los registros de acceso.");
        }
    }
}
