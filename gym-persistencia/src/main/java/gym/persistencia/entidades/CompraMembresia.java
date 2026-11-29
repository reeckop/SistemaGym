package gym.persistencia.entidades;

/** Conserva el pago y el nombre del plan al momento de la compra. */
public class CompraMembresia {
    private String idCompra;
    private String nombreMembresia;
    private Pago pago;

    public CompraMembresia() {
    }

    public CompraMembresia(String idCompra, String nombreMembresia, Pago pago) {
        this.idCompra = idCompra;
        this.nombreMembresia = nombreMembresia;
        this.pago = pago;
    }

    public String getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(String idCompra) {
        this.idCompra = idCompra;
    }

    public String getNombreMembresia() {
        return nombreMembresia;
    }

    public void setNombreMembresia(String nombreMembresia) {
        this.nombreMembresia = nombreMembresia;
    }

    public Pago getPago() {
        return pago;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }
}
