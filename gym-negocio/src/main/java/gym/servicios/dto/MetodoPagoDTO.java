/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

/**
 * Transporta los datos de un método de pago.
 *
 * @author PC GAMER MASTER RACE
 */
public class MetodoPagoDTO {
    private String idMetodoPago;
    private String nombre;

    /**
     * Crea una instancia de metodo pago dto.
     */
    public MetodoPagoDTO() {
    }

    /**
     * Crea una instancia de metodo pago dto.
     * @param idMetodoPago identificador de metodo pago.
     * @param nombre valor de nombre que se utilizará en la operación.
     */
    public MetodoPagoDTO(String idMetodoPago, String nombre) {
        this.idMetodoPago = idMetodoPago;
        this.nombre = nombre;
    }

    /**
     * Devuelve el valor de id metodo pago.
     * @return texto resultante.
     */
    public String getIdMetodoPago() {
        return idMetodoPago;
    }

    /**
     * Establece el valor de id metodo pago.
     * @param idMetodoPago identificador de metodo pago.
     */
    public void setIdMetodoPago(String idMetodoPago) {
        this.idMetodoPago = idMetodoPago;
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
}