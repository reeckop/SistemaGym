package gym.notificaciones;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import gym.excepciones.NegocioException;
import gym.excepciones.RecursoNoEncontradoException;
import gym.servicios.dto.NotificacionDTO;
import gym.servicios.enums.EstadoNotificacion;
import gym.servicios.interfaces.INotificacionServicios;
import gym.servicios.servicios.NotificacionServicios;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Punto de entrada HTTP de la API local de notificaciones. */
public final class ApiNotificaciones {
    private static final String RUTA = "/api/notificaciones";
    private static final int MAX_JSON_BYTES = 64 * 1024;
    private static final Gson JSON = new GsonBuilder().setStrictness(Strictness.STRICT).create();
    private static final Logger LOG = Logger.getLogger(ApiNotificaciones.class.getName());

    private final INotificacionServicios servicio;

    ApiNotificaciones(INotificacionServicios servicio) {
        this.servicio = servicio;
    }

    public static void main(String[] args) throws IOException {
        int puerto = args.length == 0 ? 8080 : Integer.parseInt(args[0]);
        var api = new ApiNotificaciones(new NotificacionServicios());
        var servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", puerto), 32);
        var executor = Executors.newFixedThreadPool(4);
        servidor.setExecutor(executor);
        servidor.createContext(RUTA, api::atender);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            servidor.stop(1);
            executor.shutdownNow();
        }));
        servidor.start();
        LOG.info("API de Notificaciones en http://127.0.0.1:" + servidor.getAddress().getPort() + RUTA);
    }

    void atender(HttpExchange intercambio) throws IOException {
        try (intercambio) {
            try {
                enrutar(intercambio);
            } catch (SolicitudException ex) {
                error(intercambio, ex.estado, ex.getMessage());
            } catch (JsonParseException | DateTimeParseException ex) {
                error(intercambio, 400, "El cuerpo JSON o la fecha no tiene un formato válido.");
            } catch (RecursoNoEncontradoException ex) {
                error(intercambio, 404, ex.getMessage());
            } catch (NegocioException ex) {
                if (ex.getCause() == null) {
                    error(intercambio, 400, ex.getMessage());
                } else {
                    errorInterno(intercambio, ex);
                }
            } catch (RuntimeException ex) {
                errorInterno(intercambio, ex);
            }
        }
    }

    private void enrutar(HttpExchange intercambio) throws IOException, NegocioException, SolicitudException {
        String ruta = intercambio.getRequestURI().getPath();
        String metodo = intercambio.getRequestMethod();
        if (RUTA.equals(ruta)) {
            switch (metodo) {
                case "GET" -> listar(intercambio);
                case "POST" -> guardar(intercambio, null);
                default -> metodoNoPermitido(intercambio, "GET, POST");
            }
            return;
        }
        if (ruta.startsWith(RUTA + "/")) {
            String id = ruta.substring(RUTA.length() + 1);
            if (!id.isBlank() && !id.contains("/")) {
                if ("PUT".equals(metodo)) {
                    guardar(intercambio, id);
                } else {
                    metodoNoPermitido(intercambio, "PUT");
                }
                return;
            }
        }
        error(intercambio, 404, "Ruta no encontrada.");
    }

    private void listar(HttpExchange intercambio) throws IOException, NegocioException, SolicitudException {
        String consulta = intercambio.getRequestURI().getRawQuery();
        String cliente = null;
        if (consulta != null && !consulta.isEmpty()) {
            if (!consulta.startsWith("idCliente=") || consulta.contains("&")) {
                throw new SolicitudException(400, "Usa el parámetro idCliente para filtrar por cliente.");
            }
            cliente = URLDecoder.decode(consulta.substring("idCliente=".length()), StandardCharsets.UTF_8);
        }
        var notificaciones = cliente == null ? servicio.consultarTodasLasNotificaciones()
                : servicio.consultarNotificacionesPorCliente(cliente);
        responder(intercambio, 200, notificaciones.stream().map(NotificacionJson::desde).toList());
    }

    private void guardar(HttpExchange intercambio, String id) throws IOException, NegocioException, SolicitudException {
        String contentType = intercambio.getRequestHeaders().getFirst("Content-Type");
        if (contentType == null || !contentType.split(";", 2)[0].strip().equalsIgnoreCase("application/json")) {
            throw new SolicitudException(415, "Se requiere Content-Type: application/json.");
        }
        byte[] datos = intercambio.getRequestBody().readNBytes(MAX_JSON_BYTES + 1);
        if (datos.length > MAX_JSON_BYTES) {
            throw new SolicitudException(413, "El cuerpo de la solicitud supera 64 KiB.");
        }
        var entrada = JSON.fromJson(new String(datos, StandardCharsets.UTF_8), NotificacionJson.class);
        if (entrada == null) {
            throw new SolicitudException(400, "Se requiere un objeto JSON de notificación.");
        }
        NotificacionDTO notificacion = entrada.aDTO(id);
        if (id == null) {
            servicio.registrarNotificacion(notificacion);
            responder(intercambio, 201, NotificacionJson.desde(notificacion));
        } else {
            servicio.actualizarNotificacion(notificacion);
            responder(intercambio, 200, NotificacionJson.desde(notificacion));
        }
    }

    private static void metodoNoPermitido(HttpExchange intercambio, String permitidos) throws IOException {
        intercambio.getResponseHeaders().set("Allow", permitidos);
        error(intercambio, 405, "Método no permitido.");
    }

    private static void errorInterno(HttpExchange intercambio, Exception ex) throws IOException {
        LOG.log(Level.WARNING, "Falló una operación de notificaciones.", ex);
        error(intercambio, 500, "No fue posible completar la operación.");
    }

    private static void error(HttpExchange intercambio, int estado, String mensaje) throws IOException {
        responder(intercambio, estado, Map.of("error", mensaje));
    }

    private static void responder(HttpExchange intercambio, int estado, Object cuerpo) throws IOException {
        byte[] datos = JSON.toJson(cuerpo).getBytes(StandardCharsets.UTF_8);
        intercambio.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        intercambio.getResponseHeaders().set("Cache-Control", "no-store");
        intercambio.sendResponseHeaders(estado, datos.length);
        intercambio.getResponseBody().write(datos);
    }

    private record NotificacionJson(String idNotificacion, String tipo, String mensaje, String fechaHora,
                                    String estado, String idCliente) {
        static NotificacionJson desde(NotificacionDTO dto) {
            return new NotificacionJson(dto.getIdNotificacion(), dto.getTipo(), dto.getMensaje(),
                    dto.getFechaHora() == null ? null : dto.getFechaHora().toString(),
                    dto.getEstado() == null ? null : dto.getEstado().name(), dto.getIdCliente());
        }

        NotificacionDTO aDTO(String id) throws SolicitudException {
            if (idNotificacion != null && !idNotificacion.equals(id)) {
                throw new SolicitudException(400, "El identificador lo asigna el servidor o se indica en la ruta.");
            }
            if (id != null && (fechaHora == null || estado == null)) {
                throw new SolicitudException(400, "La actualización requiere fechaHora y estado.");
            }
            LocalDateTime fecha = fechaHora == null ? LocalDateTime.now() : LocalDateTime.parse(fechaHora);
            EstadoNotificacion estadoNotificacion;
            try {
                estadoNotificacion = estado == null ? EstadoNotificacion.PENDIENTE : EstadoNotificacion.valueOf(estado);
            } catch (IllegalArgumentException ex) {
                throw new SolicitudException(400, "El estado debe ser PENDIENTE, ENVIADA o LEIDA.");
            }
            return new NotificacionDTO(id, tipo, mensaje, fecha, estadoNotificacion, idCliente);
        }
    }

    private static final class SolicitudException extends Exception {
        private final int estado;

        private SolicitudException(int estado, String mensaje) {
            super(mensaje);
            this.estado = estado;
        }
    }
}
