/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.BeneficioDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con beneficio.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IBeneficioServicios {
    /**
     * Registra beneficio.
     * @param beneficio valor de beneficio que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarBeneficio(BeneficioDTO beneficio) throws NegocioException;
    /**
     * Actualiza beneficio.
     * @param beneficio valor de beneficio que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarBeneficio(BeneficioDTO beneficio) throws NegocioException;
    /**
     * Elimina beneficio.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void eliminarBeneficio(String id) throws NegocioException;
    /**
     * Consulta beneficio.
     * @param id valor de id que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    BeneficioDTO consultarBeneficio(String id) throws NegocioException;
    /**
     * Consulta todos los beneficios.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<BeneficioDTO> consultarTodosLosBeneficios() throws NegocioException;   
}
