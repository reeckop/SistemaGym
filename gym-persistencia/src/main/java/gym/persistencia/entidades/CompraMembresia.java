package gym.persistencia.entidades;

/** Conserva el pago y el nombre del plan al momento de la compra. */
public class CompraMembresia {
    private String idCompra;
    private String nombreMembresia;
    private Pago pago;

    /**
     * Crea una instancia de compra membresia.
     */
    public CompraMembresia() {
    }

    /**
     * Crea una instancia de compra membresia.
     * @param idCompra identificador de compra.
     * @param nombreMembresia valor de nombre membresia que se utilizará en la operación.
     * @param pago valor de pago que se utilizará en la operación.
     */
    public CompraMembresia(String idCompra, String nombreMembresia, Pago pago) {
        this.idCompra = idCompra;
        this.nombreMembresia = nombreMembresia;
        this.pago = pago;
    }

    /**
     * Devuelve el valor de id compra.
     * @return texto resultante.
     */
    public String getIdCompra() {
        return idCompra;
    }

    /**
     * Establece el valor de id compra.
     * @param idCompra identificador de compra.
     */
    public void setIdCompra(String idCompra) {
        this.idCompra = idCompra;
    }

    /**
     * Devuelve el valor de nombre membresia.
     * @return texto resultante.
     */
    public String getNombreMembresia() {
        return nombreMembresia;
    }

    /**
     * Establece el valor de nombre membresia.
     * @param nombreMembresia valor de nombre membresia que se utilizará en la operación.
     */
    public void setNombreMembresia(String nombreMembresia) {
        this.nombreMembresia = nombreMembresia;
    }

    /**
     * Devuelve el valor de pago.
     * @return valor solicitado.
     */
    public Pago getPago() {
        return pago;
    }

    /**
     * Establece el valor de pago.
     * @param pago valor de pago que se utilizará en la operación.
     */
    public void setPago(Pago pago) {
        this.pago = pago;
    }
}
