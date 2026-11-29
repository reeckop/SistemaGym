package gym.infraestructura.notificaciones;

import com.twilio.Twilio;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * Adaptador para enviar mensajes SMS mediante Twilio.
 * Lee credenciales de variables de entorno o de twilio.properties local, ignorado por Git.
 *
 * @author PC GAMER MASTER RACE
 */
public final class TwilioSmsNotificador {
    private static final String VARIABLE_CUENTA = "TWILIO_ACCOUNT_SID";
    private static final String VARIABLE_API_KEY = "TWILIO_API_KEY_SID";
    private static final String VARIABLE_API_SECRET = "TWILIO_API_KEY_SECRET";
    private static final String VARIABLE_REMITENTE = "TWILIO_FROM_NUMBER";

    /**
     * Envía un SMS usando un número destino y el texto indicado.
     * Ambos teléfonos deben estar en formato internacional E.164, por ejemplo +526441234567.
     *
     * @param destinatario número de teléfono del cliente
     * @param mensaje contenido del SMS
     * @return SID asignado por Twilio al mensaje
     * @throws IllegalArgumentException si el teléfono o el mensaje están vacíos
     * @throws IllegalStateException si falta configuración o Twilio rechaza la solicitud
     */
    public String enviar(String destinatario, String mensaje) {
        validarEntrada(destinatario, mensaje);

        String accountSid = leerConfiguracion(VARIABLE_CUENTA);
        String apiKeySid = leerConfiguracion(VARIABLE_API_KEY);
        String apiKeySecret = leerConfiguracion(VARIABLE_API_SECRET);
        String remitente = leerConfiguracion(VARIABLE_REMITENTE);

        try {
            Twilio.init(apiKeySid, apiKeySecret, accountSid);

            Message respuesta = Message.creator(new PhoneNumber(destinatario.trim()), new PhoneNumber(remitente), mensaje.trim()).create();

            return respuesta.getSid();
        } catch (ApiException excepcion) {
            throw new IllegalStateException("Twilio rechazo el SMS: " + excepcion.getMessage(), excepcion);
        }
    }

    private void validarEntrada(String destinatario, String mensaje) {
        if (destinatario == null || destinatario.isBlank()) {
            throw new IllegalArgumentException("El número destino es obligatorio.");
        }

        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje SMS es obligatorio.");
        }

        if (!destinatario.trim().matches("\\+[1-9][0-9]{7,14}")) {
            throw new IllegalArgumentException("El número destino debe usar formato internacional, por ejemplo +526441234567.");
        }
    }

    private String leerConfiguracion(String nombreVariable) {
        String valor = System.getenv(nombreVariable);

        if (valor == null || valor.isBlank()) {
            valor = System.getProperty(nombreVariable);
        }

        if (valor == null || valor.isBlank()) {
            valor = leerArchivoConfiguracion(nombreVariable);
        }

        if (valor == null || valor.isBlank()) {
            throw new IllegalStateException("Falta configurar la variable " + nombreVariable + ".");
        }

        return valor.trim();
    }

    private String leerArchivoConfiguracion(String nombreVariable) {
        Path carpeta = Paths.get("").toAbsolutePath().normalize();

        while (carpeta != null) {
            Path archivo = carpeta.resolve("twilio.properties");
            if (Files.isRegularFile(archivo)) {
                Properties configuracion = new Properties();
                try (InputStream entrada = Files.newInputStream(archivo)) {
                    configuracion.load(entrada);
                    return configuracion.getProperty(nombreVariable);
                } catch (IOException excepcion) {
                    throw new IllegalStateException(
                            "No se pudo leer el archivo local twilio.properties.", excepcion);
                }
            }
            carpeta = carpeta.getParent();
        }

        return null;
    }
}
