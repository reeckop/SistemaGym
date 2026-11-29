package gym.servicios.interfaces;

import gym.excepciones.NegocioException;

/**
 * Define el envío de SMS solicitado desde la aplicación.
 *
 * @author PC GAMER MASTER RACE
 */
public interface INotificacionSmsServicios {

    /**
     * Envía un mensaje de texto a un número telefónico.
     *
     * @param telefono número destino en formato internacional
     * @param mensaje contenido del mensaje
     * @return identificador del mensaje asignado por Twilio
     * @throws NegocioException si los datos no son válidos o falla el envío
     */
    String enviarSms(String telefono, String mensaje) throws NegocioException;
}
