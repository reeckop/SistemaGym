/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.servicios.interfaces;

import gym.excepciones.NegocioException;
import gym.servicios.dto.PagoDTO;
import gym.servicios.dto.DetalleVentaDTO;
import gym.servicios.dto.VentaDTO;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con venta.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IVentaServicios {
    /**
     * Procesa venta.
     * @param idCliente identificador de cliente.
     * @param detalles valor de detalles que se utilizará en la operación.
     * @param pago valor de pago que se utilizará en la operación.
     * @return texto resultante.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    String procesarVenta(String idCliente, List<DetalleVentaDTO> detalles, PagoDTO pago) throws NegocioException;
    /**
     * Agrega producto.
     * @param idVenta identificador de venta.
     * @param idProducto identificador de producto.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void agregarProducto(String idVenta, String idProducto, int cantidad)throws NegocioException;
    /**
     * Calcula total.
     * @param idVenta identificador de venta.
     * @return valor calculado.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    double calcularTotal(String idVenta)throws NegocioException;
    /**
     * Calcula el descuento aplicable a la venta del cliente.
     * @param idVenta identificador de venta.
     * @param idCliente identificador de cliente.
     * @return valor calculado.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    double aplicarDescuento(String idVenta, String idCliente) throws NegocioException;
    /**
     * Confirma la venta y actualiza su estado.
     * @param idVenta identificador de venta.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void confirmarVenta(String idVenta) throws NegocioException;
    /**
     * Registra pago.
     * @param idVenta identificador de venta.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    void registrarPago(String idVenta, PagoDTO pago) throws NegocioException;
    /**
     * Consulta ventas.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    List<VentaDTO> consultarVentas()throws NegocioException;
}

