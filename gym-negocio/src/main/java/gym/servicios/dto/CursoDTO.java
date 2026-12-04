/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.dto;

import java.util.List;

/**
 * Transporta los datos de curso entre las capas del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class CursoDTO {
    private String idCurso;
    private String nombre;
    private double precio;
    private int cupo;
    private String imagen;
    private List<HorarioDTO> horarios;

    /**
     * Crea una instancia de curso dto.
     */
    public CursoDTO() {
    }

    /**
     * Crea una instancia de curso dto.
     * @param idCurso identificador de curso.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param precio valor de precio que se utilizará en la operación.
     * @param cupo valor de cupo que se utilizará en la operación.
     * @param imagen valor de imagen que se utilizará en la operación.
     * @param horarios valor de horarios que se utilizará en la operación.
     */
    public CursoDTO(String idCurso, String nombre, double precio, int cupo, String imagen, List<HorarioDTO> horarios) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.precio = precio;
        this.cupo = cupo;
        this.imagen = imagen;
        this.horarios = horarios;
    }

    /**
     * Devuelve el valor de id curso.
     * @return texto resultante.
     */
    public String getIdCurso() {
        return idCurso;
    }

    /**
     * Establece el valor de id curso.
     * @param idCurso identificador de curso.
     */
    public void setIdCurso(String idCurso) {
        this.idCurso = idCurso;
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
     * Devuelve el valor de cupo.
     * @return valor calculado.
     */
    public int getCupo() {
        return cupo;
    }

    /**
     * Establece el valor de cupo.
     * @param cupo valor de cupo que se utilizará en la operación.
     */
    public void setCupo(int cupo) {
        this.cupo = cupo;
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

    /**
     * Devuelve el valor de horarios.
     * @return lista con los resultados.
     */
    public List<HorarioDTO> getHorarios() {
        return horarios;
    }

    /**
     * Establece el valor de horarios.
     * @param horarios valor de horarios que se utilizará en la operación.
     */
    public void setHorarios(List<HorarioDTO> horarios) {
        this.horarios = horarios;
    }
}
