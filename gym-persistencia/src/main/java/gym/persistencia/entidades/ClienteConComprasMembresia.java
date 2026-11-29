package gym.persistencia.entidades;

import java.util.List;

/** Proyección del cliente con los pagos de membresía para el reporte de ventas. */
public class ClienteConComprasMembresia extends Cliente {
    private List<CompraMembresia> comprasMembresia = List.of();

    public List<CompraMembresia> getComprasMembresia() {
        return comprasMembresia;
    }

    public void setComprasMembresia(List<CompraMembresia> comprasMembresia) {
        this.comprasMembresia = comprasMembresia == null ? List.of() : comprasMembresia;
    }
}
