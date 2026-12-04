/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.ProductoDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con producto.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IProductoServicios {
    /**
     * Registra producto.
     * @param producto valor de producto que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarProducto(ProductoDTO producto) throws NegocioException;
    /**
     * Actualiza producto.
     * @param producto valor de producto que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void actualizarProducto(ProductoDTO producto) throws NegocioException;
    /**
     * Elimina producto.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void eliminarProducto(String id) throws NegocioException;
    /**
     * Consulta todos los productos.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<ProductoDTO> consultarTodosLosProductos() throws NegocioException;
}
