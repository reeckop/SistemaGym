/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.persistencia.entidades;

import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

/**
 * Representa la entidad persistente de empleado.
 *
 * @author PC GAMER MASTER RACE
 */
public class Empleado {
    @BsonId
    @BsonRepresentation(BsonType.STRING)
    private String idEmpleado;
    
    private String nombre;
    private String apellido;
    private String telefono;
    private String nip;
    private String contrasena;
    private String fechaIngreso;
    private String puesto;

    /**
     * Crea una instancia de empleado.
     */
    public Empleado() {
    }

    /**
     * Crea una instancia de empleado.
     * @param idEmpleado identificador de empleado.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param apellido valor de apellido que se utilizará en la operación.
     * @param telefono valor de telefono que se utilizará en la operación.
     * @param nip valor de nip que se utilizará en la operación.
     * @param contrasena valor de contrasena que se utilizará en la operación.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     * @param puesto valor de puesto que se utilizará en la operación.
     */
    public Empleado(String idEmpleado, String nombre, String apellido, String telefono, String nip, String contrasena, String fechaIngreso, String puesto) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.nip = nip;
        this.contrasena = contrasena;
        this.fechaIngreso = fechaIngreso;
        this.puesto = puesto;
    }

    /**
     * Devuelve el valor de id empleado.
     * @return texto resultante.
     */
    public String getIdEmpleado() {
        return idEmpleado;
    }

    /**
     * Establece el valor de id empleado.
     * @param idEmpleado identificador de empleado.
     */
    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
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
     * Devuelve el valor de apellido.
     * @return texto resultante.
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Establece el valor de apellido.
     * @param apellido valor de apellido que se utilizará en la operación.
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Devuelve el valor de telefono.
     * @return texto resultante.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el valor de telefono.
     * @param telefono valor de telefono que se utilizará en la operación.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Devuelve el valor de nip.
     * @return texto resultante.
     */
    public String getNip() {
        return nip;
    }

    /**
     * Establece el valor de nip.
     * @param nip valor de nip que se utilizará en la operación.
     */
    public void setNip(String nip) {
        this.nip = nip;
    }

    /**
     * Devuelve el valor de contrasena.
     * @return texto resultante.
     */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Establece el valor de contrasena.
     * @param contrasena valor de contrasena que se utilizará en la operación.
     */
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    /**
     * Devuelve el valor de fecha ingreso.
     * @return texto resultante.
     */
    public String getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * Establece el valor de fecha ingreso.
     * @param fechaIngreso valor de fecha ingreso que se utilizará en la operación.
     */
    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Devuelve el valor de puesto.
     * @return texto resultante.
     */
    public String getPuesto() {
        return puesto;
    }

    /**
     * Establece el valor de puesto.
     * @param puesto valor de puesto que se utilizará en la operación.
     */
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    /**
     * Devuelve una representación en texto del objeto.
     * @return texto resultante.
     */
    @Override
    public String toString() {
        return "Empleado{" + "idEmpleado=" + idEmpleado + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono + ", nip=" + nip + ", contrasena=" + contrasena + ", fechaIngreso=" + fechaIngreso + ", puesto=" + puesto + '}';
    }
    
}
