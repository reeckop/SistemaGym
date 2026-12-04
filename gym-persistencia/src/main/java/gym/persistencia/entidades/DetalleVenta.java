package gym.persistencia.entidades;

import java.io.Serializable;
import java.util.Objects;

/**
 * Entidad que modela una línea de detalle en una venta de productos.
 *
 * @author PC GAMER MASTER RACE
 */
public class DetalleVenta {

    private Producto producto;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;

    /**
     * Crea una instancia de detalle venta.
     */
    public DetalleVenta() {
    }

    /**
     * Crea una instancia de detalle venta.
     * @param producto valor de producto que se utilizará en la operación.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     * @param precioUnitario valor de precio unitario que se utilizará en la operación.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     */
    public DetalleVenta(Producto producto, int cantidad, double precioUnitario, double subtotal) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    /**
     * Crea una instancia de detalle venta.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     * @param precioUnitario valor de precio unitario que se utilizará en la operación.
     * @param subtotal valor de subtotal que se utilizará en la operación.
     */
    public DetalleVenta(int cantidad, double precioUnitario, double subtotal) {
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    /**
     * Devuelve el valor de producto.
     * @return valor solicitado.
     */
    public Producto getProducto() {
        return producto;
    }

    /**
     * Establece el valor de producto.
     * @param producto valor de producto que se utilizará en la operación.
     */
    public void setProducto(Producto producto) {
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

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "DetalleVenta{" + "producto=" + producto + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario + ", subtotal=" + subtotal + '}';
    }
    
}
