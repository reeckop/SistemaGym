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
import gym.persistencia.interfaces.IInscripcionDAO;
import gym.persistencia.entidades.Inscripcion;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 * Implementa las operaciones de persistencia para inscripción.
 *
 * @author PC GAMER MASTER RACE
 */
public class InscripcionDAO extends BaseDAO implements IInscripcionDAO {

    private static final String NOMBRE_COLECCION = "inscripciones";

    /**
     * Crea una instancia de inscripcion dao.
     * @param sesion valor de sesion que se utilizará en la operación.
     */
    public InscripcionDAO(ClientSession sesion) {
        super(sesion);
    }

    /**
     * Guarda la operación solicitada.
     * @param inscripcion valor de inscripcion que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void guardar(Inscripcion inscripcion) throws PersistenciaException {
        try {
            MongoCollection<Inscripcion> coleccion = obtenerColeccion(NOMBRE_COLECCION, Inscripcion.class);
            coleccion.insertOne(obtenerSesion(), inscripcion);
        } catch (MongoException e) {
            throw new PersistenciaException("Error al guardar la inscripcion.");
        }
    }

    /**
     * Actualiza la operación solicitada.
     * @param inscripcion valor de inscripcion que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void actualizar(Inscripcion inscripcion) throws PersistenciaException {
        try {
            MongoCollection<Inscripcion> coleccion = obtenerColeccion(NOMBRE_COLECCION, Inscripcion.class);
            ObjectId id = new ObjectId(inscripcion.getIdInscripcion());
            UpdateResult resultado = coleccion.replaceOne(obtenerSesion(), Filters.eq("_id", id), inscripcion);
            if (resultado.getMatchedCount() == 0) {
                throw new PersistenciaException("No se encontro la inscripcion que se desea actualizar.");
            }
        } catch (MongoException | IllegalArgumentException e) {
            throw new PersistenciaException("Error al actualizar la inscripcion.");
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
            MongoCollection<Inscripcion> coleccion = obtenerColeccion(NOMBRE_COLECCION, Inscripcion.class);
            coleccion.deleteOne(obtenerSesion(), Filters.eq("_id", new ObjectId(id)));
        } catch (MongoException | IllegalArgumentException e) {
            throw new PersistenciaException("Error al eliminar la inscripcion.");
        }
    }

    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public List<Inscripcion> obtenerTodos() throws PersistenciaException {
        try {
            MongoCollection<Inscripcion> coleccion = obtenerColeccion(NOMBRE_COLECCION, Inscripcion.class);
            return coleccion.find(obtenerSesion()).into(new ArrayList<>());
        } catch (MongoException e) {
            throw new PersistenciaException("Error al obtener las inscripciones.");
        }
    }
}
