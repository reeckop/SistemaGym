package gym.persistencia.unitofwork;

/**
 * Define la creación de unidades de trabajo para las operaciones de persistencia.
 *
 * @author PC GAMER MASTER RACE
 */
@FunctionalInterface
public interface IUnitOfWorkFactory {
    /**
     * Crea la operación solicitada.
     * @return resultado de la operación.
     */
    IUnitOfWork crear();
}
