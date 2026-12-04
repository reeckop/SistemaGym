package gym.persistencia.unitofwork;

/**
 * Crea unidades de trabajo para las operaciones de persistencia.
 *
 * @author PC GAMER MASTER RACE
 */
public final class UnitOfWorkFactory implements IUnitOfWorkFactory {
    private static final UnitOfWorkFactory INSTANCIA = new UnitOfWorkFactory();

    /**
     * Crea una instancia de unit of work factory.
     */
    private UnitOfWorkFactory() {
    }

    /**
     * Obtiene instancia.
     * @return valor solicitado.
     */
    public static UnitOfWorkFactory obtenerInstancia() {
        return INSTANCIA;
    }

    /**
     * Crea la operación solicitada.
     * @return resultado de la operación.
     */
    @Override
    public IUnitOfWork crear() {
        return new UnitOfWork();
    }
}
