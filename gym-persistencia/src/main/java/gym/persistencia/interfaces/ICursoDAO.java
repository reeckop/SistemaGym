package gym.persistencia.interfaces;

import gym.persistencia.entidades.Curso;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con curso.
 *
 * @author PC GAMER MASTER RACE
 */
public interface ICursoDAO {
    /**
     * Guarda la operación solicitada.
     * @param curso valor de curso que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Curso curso) throws PersistenciaException;
    /**
     * Actualiza la operación solicitada.
     * @param curso valor de curso que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Curso curso) throws PersistenciaException;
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
    List<Curso> obtenerTodos() throws PersistenciaException;
}
