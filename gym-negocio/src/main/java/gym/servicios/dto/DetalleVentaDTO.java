/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

/**
 * Transporta los datos de una línea de detalle de venta.
 *
 * @author PC GAMER MASTER RACE
 */
public class DetalleVentaDTO {
    private ProductoDTO producto;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;

    /**
     * Crea una instancia de detalle venta dto.
     */
    public DetalleVentaDTO() {
    }

    /**
     * Crea una instancia de detalle venta dto.
     * @param producto valor de producto que se utilizará en la operación.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     * @param precioUnitario valor de precio unitario que se utilizará en la operación.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     */
    public DetalleVentaDTO(ProductoDTO producto, int cantidad, double precioUnitario, double subtotal) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    /**
     * Devuelve el valor de producto.
     * @return objeto con los datos obtenidos.
     */
    public ProductoDTO getProducto() {
        return producto;
    }

    /**
     * Establece el valor de producto.
     * @param producto valor de producto que se utilizará en la operación.
     */
    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    /**
     * Devuelve el valor de cantidad.
     * @return valor calculado.
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * Establece el valor de cantidad.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Devuelve el valor de precio unitario.
     * @return valor calculado.
     */
    public double getPrecioUnitario() {
        return precioUnitario;
    }

    /**
     * Establece el valor de precio unitario.
     * @param precioUnitario valor de precio unitario que se utilizará en la operación.
     */
    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    /**
     * Devuelve el valor de subtotal.
     * @return valor calculado.
     */
    public double getSubtotal() {
        return subtotal;
    }

    /**
     * Establece el valor de subtotal.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     */
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}
