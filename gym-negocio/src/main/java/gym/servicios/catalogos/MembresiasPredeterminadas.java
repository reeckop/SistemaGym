package gym.servicios.catalogos;

import gym.servicios.dto.BeneficioDTO;
import gym.servicios.dto.MembresiaDTO;
import gym.servicios.enums.EstadoMembresia;
import java.util.List;

/**
 *  Catalogo base Membresias Bronce, Plata y Oro.
 *
 * @author PC GAMER MASTER RACE
 */
public final class MembresiasPredeterminadas {
    private static final List<MembresiaDTO> MEMBRESIAS = List.of(
            crear("000000000000000000000001", "Bronce", 350, "/gym/membresias/bronce.png", List.of(
                    new BeneficioDTO("100000000000000000000001", "Acceso al gimnasio", 1, "mes"),
                    new BeneficioDTO("100000000000000000000002", "Rutina inicial", 1, "incluida"))),
            crear("000000000000000000000002", "Plata", 500, "/gym/membresias/plata.png", List.of(
                    new BeneficioDTO("200000000000000000000001", "Acceso al gimnasio", 1, "mes"),
                    new BeneficioDTO("200000000000000000000002", "Clases grupales", 4, "sesiones"),
                    new BeneficioDTO("200000000000000000000003", "Invitaciones", 1, "al mes"))),
            crear("000000000000000000000003", "Oro", 650, "/gym/membresias/oro.png", List.of(
                    new BeneficioDTO("300000000000000000000001", "Acceso al gimnasio", 1, "mes"),
                    new BeneficioDTO("300000000000000000000002", "Clases grupales", 30, "sesiones"),
                    new BeneficioDTO("300000000000000000000003", "Invitaciones", 2, "al mes"),
                    new BeneficioDTO("300000000000000000000004", "Descuento en tienda", 10, "%")))
    );

    /**
     * Crea una instancia de membresias predeterminadas.
     */
    private MembresiasPredeterminadas() {
    }

    /**
     * Obtiene todas.
     * @return lista con los resultados.
     */
    public static List<MembresiaDTO> obtenerTodas() {
        return MEMBRESIAS;
    }

    /**
     * Crea la operación solicitada.
     * @param id valor de id que se utilizará en la operación.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param precio valor de precio que se utilizará en la operación.
     * @param imagen valor de imagen que se utilizará en la operación.
     * @param beneficios valor de beneficios que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     */
    private static MembresiaDTO crear(String id, String nombre, double precio, String imagen, List<BeneficioDTO> beneficios) {
        return new MembresiaDTO(id, nombre, precio, imagen, EstadoMembresia.ACTIVA, null, null, beneficios);
    }
}
