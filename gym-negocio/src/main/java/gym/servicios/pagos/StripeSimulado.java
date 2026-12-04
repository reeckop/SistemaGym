package gym.servicios.pagos;

/**
 *  Simulación local de Stripe para pruebas de interfaz, sin cobros ni llamadas externas.
 *
 * @author PC GAMER MASTER RACE
 */
public final class StripeSimulado {
    /**
     * Procesa la operación solicitada.
     * @param monto valor de monto que se utilizará en la operación.
     * @param simularAprobacion valor de simular aprobacion que se utilizará en la operación.
     * @return resultado de la operación.
     */
    public ResultadoPago procesar(double monto, boolean simularAprobacion) {
        if (!Double.isFinite(monto) || monto <= 0 || !simularAprobacion) {
            return ResultadoPago.RECHAZADO;
        }
        return ResultadoPago.APROBADO;
    }
}
