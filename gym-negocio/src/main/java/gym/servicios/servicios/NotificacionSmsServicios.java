package gym.servicios.servicios;

import gym.excepciones.NegocioException;
import gym.infraestructura.notificaciones.TwilioSmsNotificador;
import gym.servicios.interfaces.INotificacionSmsServicios;

/**
 * Coordina el envío de SMS con el proveedor configurado en infraestructura.
 *
 * @author PC GAMER MASTER RACE
 */
public class NotificacionSmsServicios implements INotificacionSmsServicios {

    private final TwilioSmsNotificador notificador;

    public NotificacionSmsServicios() {
        notificador = new TwilioSmsNotificador();
    }

    @Override
    public String enviarSms(String telefono, String mensaje) throws NegocioException {
        try {
            return notificador.enviar(telefono, mensaje);
        } catch (IllegalArgumentException | IllegalStateException excepcion) {
            throw new NegocioException(excepcion.getMessage(), excepcion);
        }
    }
}
