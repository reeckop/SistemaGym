/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.persistencia.interfaces;

import gym.persistencia.entidades.Pago;
import gym.persistencia.excepciones.PersistenciaException;
import java.util.List;

/**
 * Define las operaciones de persistencia relacionadas con pago.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IPagoDAO {
    /**
     * Guarda la operación solicitada.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void guardar(Pago pago) throws PersistenciaException;
    /**
     * Actualiza la operación solicitada.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    void actualizar(Pago pago) throws PersistenciaException;
    /**
     * Obtiene por id.
     * @param id valor de id que se utilizará en la operación.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    Pago obtenerPorId(String id) throws PersistenciaException;
    /**
     * Obtiene todos.
     * @return lista con los resultados.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    List<Pago> obtenerTodos() throws PersistenciaException;
}
