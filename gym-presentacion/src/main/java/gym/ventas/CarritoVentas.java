package gym.ventas;

import gym.servicios.dto.ProductoDTO;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *  Mantiene los productos seleccionados durante el flujo de compra.
 *
 * @author PC GAMER MASTER RACE
 */
public final class CarritoVentas {
    private final Map<String, Item> items = new LinkedHashMap<>();

    /**
     * Agrega la operación solicitada.
     * @param producto valor de producto que se utilizará en la operación.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     */
    public void agregar(ProductoDTO producto, int cantidad) {
        Item item = items.get(producto.getIdProducto());
        if (item == null) {
            items.put(producto.getIdProducto(), new Item(producto, cantidad));
        } else {
            item.cantidad += cantidad;
        }
    }

    /**
     * Quita la operación solicitada.
     * @param idProducto identificador de producto.
     */
    public void quitar(String idProducto) {
        items.remove(idProducto);
    }

    /**
     * Obtiene items.
     * @return lista con los resultados.
     */
    public List<Item> obtenerItems() {
        return new ArrayList<>(items.values());
    }

    /**
     * Obtiene total.
     * @return valor calculado.
     */
    public double obtenerTotal() {
        double total = 0;
        for (Item item : items.values()) {
            total += item.obtenerSubtotal();
        }
        return total;
    }

    /**
     * Indica si el carrito no contiene productos.
     * @return true si se cumple la condición; de lo contrario, false.
     */
    public boolean estaVacio() {
        return items.isEmpty();
    }

    /**
     * Obtiene cantidad total.
     * @return valor calculado.
     */
    public int obtenerCantidadTotal() {
        int cantidadTotal = 0;
        for (Item item : items.values()) {
            cantidadTotal += item.getCantidad();
        }
        return cantidadTotal;
    }

    /** Representa un producto y su cantidad dentro del carrito. */
    public static final class Item {
        private final ProductoDTO producto;
        private int cantidad;

        /**
         * Crea una instancia de item.
         * @param producto valor de producto que se utilizará en la operación.
         * @param cantidad valor de cantidad que se utilizará en la operación.
         */
        private Item(ProductoDTO producto, int cantidad) {
            this.producto = producto;
            this.cantidad = cantidad;
        }

        /**
         * Devuelve el valor de producto.
         * @return objeto con los datos obtenidos.
         */
        public ProductoDTO getProducto() {
            return producto;
        }

        /**
         * Devuelve el valor de cantidad.
         * @return valor calculado.
         */
        public int getCantidad() {
            return cantidad;
        }

        /**
         * Obtiene subtotal.
         * @return valor calculado.
         */
        public double obtenerSubtotal() {
            return producto.getPrecio() * cantidad;
        }
    }
}
