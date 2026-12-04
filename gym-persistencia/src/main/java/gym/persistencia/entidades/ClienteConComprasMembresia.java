package gym.persistencia.entidades;

import java.util.List;

/** Proyección del cliente con los pagos de membresía para el reporte de ventas. */
public class ClienteConComprasMembresia extends Cliente {
    private List<CompraMembresia> comprasMembresia = List.of();

    /**
     * Devuelve el valor de compras membresia.
     * @return lista con los resultados.
     */
    public List<CompraMembresia> getComprasMembresia() {
        return comprasMembresia;
    }

    /**
     * Establece el valor de compras membresia.
     * @param comprasMembresia valor de compras membresia que se utilizará en la operación.
     */
    public void setComprasMembresia(List<CompraMembresia> comprasMembresia) {
        this.comprasMembresia = comprasMembresia == null ? List.of() : comprasMembresia;
    }
}
