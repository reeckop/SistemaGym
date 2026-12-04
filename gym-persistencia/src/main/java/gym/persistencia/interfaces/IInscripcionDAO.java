package gym.persistencia.interfaces;

import gym.persistencia.entidades.Inscripcion;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con inscripción.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IInscripcionDAO {
    /**
     * Guarda la operación solicitada.
     * @param inscripcion valor de inscripcion que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Inscripcion inscripcion) throws PersistenciaException;
    /**
     * Actualiza la operación solicitada.
     * @param inscripcion valor de inscripcion que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Inscripcion inscripcion) throws PersistenciaException;
    /**
     * Elimina la operación solicitada.
     * @param id valor de id que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void eliminar(String id) throws PersistenciaException;
    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Inscripcion> obtenerTodos() throws PersistenciaException;
}
