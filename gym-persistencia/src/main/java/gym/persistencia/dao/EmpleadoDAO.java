/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.persistencia.dao;

import com.mongodb.client.ClientSession;
import com.mongodb.client.MongoCollection;
import static com.mongodb.client.model.Filters.eq;
import gym.persistencia.entidades.Empleado;
import gym.persistencia.excepciones.PersistenciaException;
import gym.persistencia.interfaces.IEmpleadoDAO;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementa las operaciones de persistencia para empleado.
 *
 * @author PC GAMER MASTER RACE
 */
public class EmpleadoDAO extends BaseDAO implements IEmpleadoDAO {

    private final MongoCollection<Empleado> coleccion;

    /**
     * Crea una instancia de empleado dao.
     * @param sesion valor de sesion que se utilizará en la operación.
     */
    public EmpleadoDAO(ClientSession sesion) {
        super(sesion);
        coleccion = obtenerColeccion("empleados", Empleado.class);
    }

    /**
     * Guarda la operación solicitada.
     * @param empleado valor de empleado que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void guardar(Empleado empleado) throws PersistenciaException {
        try {
            coleccion.insertOne(obtenerSesion(), empleado);
        } catch (Exception e) {
            throw new PersistenciaException("No fue posible guardar el empleado.", e);
        }
    }

    /**
     * Actualiza la operación solicitada.
     * @param empleado valor de empleado que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public void actualizar(Empleado empleado) throws PersistenciaException {
        try {
            coleccion.replaceOne(obtenerSesion(), eq("_id", empleado.getIdEmpleado()), empleado);
        } catch (Exception e) {
            throw new PersistenciaException("No fue posible actualizar el empleado.", e);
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
            coleccion.deleteOne(obtenerSesion(), eq("_id", id));
        } catch (Exception e) {
            throw new PersistenciaException("No fue posible eliminar el empleado.", e);
        }
    }

    /**
     * Obtiene por id.
     * @param id valor de id que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public Empleado obtenerPorId(String id) throws PersistenciaException {
        try {
            return coleccion.find(obtenerSesion(), eq("_id", id)).first();
        } catch (Exception e) {
            throw new PersistenciaException("No fue posible consultar el empleado.", e);
        }
    }

    /**
     * Obtiene por nip.
     * @param nip valor de nip que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public Empleado obtenerPorNip(String nip) throws PersistenciaException {
        try {
            return coleccion.find(obtenerSesion(), eq("nip", nip)).first();
        } catch (Exception e) {
            throw new PersistenciaException("No fue posible consultar el empleado por NIP.", e);
        }
    }

    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    @Override
    public List<Empleado> obtenerTodos() throws PersistenciaException {
        try {
            return coleccion.find(obtenerSesion()).into(new ArrayList<>());
        } catch (Exception e) {
            throw new PersistenciaException("No fue posible consultar los empleados.", e);
        }
    }
}
