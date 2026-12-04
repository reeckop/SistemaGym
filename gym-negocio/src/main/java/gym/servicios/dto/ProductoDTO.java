/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

/**
 * Transporta los datos de producto entre las capas del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class ProductoDTO {
    private String idProducto;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
    private String imagen;

    /**
     * Crea una instancia de producto dto.
     */
    public ProductoDTO() {
    }

    /**
     * Crea una instancia de producto dto.
     * @param idProducto identificador de producto.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param categoria valor de categoria que se utilizará en la operación.
     * @param precio valor de precio que se utilizará en la operación.
     * @param stock valor de stock que se utilizará en la operación.
     * @param imagen valor de imagen que se utilizará en la operación.
     */
    public ProductoDTO(String idProducto, String nombre, String categoria, double precio, int stock, String imagen) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.imagen = imagen;
    }

    /**
     * Devuelve el valor de id producto.
     * @return texto resultante.
     */
    public String getIdProducto() {
        return idProducto;
    }

    /**
     * Establece el valor de id producto.
     * @param idProducto identificador de producto.
     */
    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    /**
     * Devuelve el valor de nombre.
     * @return texto resultante.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el valor de nombre.
     * @param nombre valor de nombre que se utilizará en la operación.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el valor de categoria.
     * @return texto resultante.
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Establece el valor de categoria.
     * @param categoria valor de categoria que se utilizará en la operación.
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Devuelve el valor de precio.
     * @return valor calculado.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el valor de precio.
     * @param precio valor de precio que se utilizará en la operación.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Devuelve el valor de stock.
     * @return valor calculado.
     */
    public int getStock() {
        return stock;
    }

    /**
     * Establece el valor de stock.
     * @param stock valor de stock que se utilizará en la operación.
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * Devuelve el valor de imagen.
     * @return texto resultante.
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * Establece el valor de imagen.
     * @param imagen valor de imagen que se utilizará en la operación.
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
