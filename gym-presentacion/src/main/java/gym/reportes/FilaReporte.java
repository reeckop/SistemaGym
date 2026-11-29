package gym.reportes;

import gym.servicios.dto.DetalleVentaDTO;
import gym.servicios.dto.PagoDTO;
import gym.servicios.dto.VentaDTO;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

record FilaReporte(String usuario, String nombre, String membresia, LocalDateTime fecha,
                   String tipo, Integer cantidad, double total, String metodo) {
    static final String[] COLUMNAS = {
        "No. Usuario", "Nombre de usuario", "Membresía", "Fecha y hora",
        "Tipo de venta", "Cantidad", "Total", "Método de pago"
    };

    static FilaReporte deVenta(VentaDTO venta) {
        List<DetalleVentaDTO> detalles = venta.getDetalles();
        if (detalles == null) {
            detalles = List.of();
        }
        PagoDTO pago = venta.getPago();
        String metodo = "";
        if (pago != null && pago.getMetodoPago() != null) {
            metodo = texto(pago.getMetodoPago().getNombre());
        }

        Integer cantidad = null;
        if (!detalles.isEmpty()) {
            cantidad = 0;
            for (DetalleVentaDTO detalle : detalles) {
                if (detalle != null) {
                    cantidad += detalle.getCantidad();
                }
            }
        }
        String tipo = tipoVenta(detalles);
        if (venta.isCompraMembresia()) {
            tipo = "Membresía";
            cantidad = 1;
        }
        return new FilaReporte(texto(venta.getIdCliente()), texto(venta.getNombreCliente()),
                texto(venta.getNombreMembresia()), venta.getFechaHora(), tipo,
                cantidad, venta.getTotal(), metodo);
    }

    boolean enPeriodo(LocalDate desde, LocalDate hasta) {
        if (fecha == null) {
            return desde == null && hasta == null;
        }
        LocalDate dia = fecha.toLocalDate();
        return (desde == null || !dia.isBefore(desde)) && (hasta == null || !dia.isAfter(hasta));
    }

    private static String tipoVenta(List<DetalleVentaDTO> detalles) {
        boolean membresia = false;
        boolean tienda = false;
        for (DetalleVentaDTO detalle : detalles) {
            if (detalle == null || detalle.getProducto() == null) {
                return "Sin clasificar";
            }
            String categoria = texto(detalle.getProducto().getCategoria());
            if (categoria.matches("(?iu)membres[ií]as?")) {
                membresia = true;
            } else {
                tienda = true;
            }
        }
        if (membresia && tienda) {
            return "Mixta";
        }
        if (membresia) {
            return "Membresía";
        }
        if (tienda) {
            return "Tienda";
        }
        return "Sin clasificar";
    }

    private static String texto(String valor) {
        return Objects.toString(valor, "").strip();
    }
}
