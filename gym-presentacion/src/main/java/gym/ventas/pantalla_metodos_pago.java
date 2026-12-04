package gym.ventas;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import gym.excepciones.NegocioException;
import gym.servicios.dto.MetodoPagoDTO;
import gym.servicios.dto.PagoDTO;
import gym.servicios.dto.DetalleVentaDTO;
import gym.servicios.enums.EstadoPago;
import gym.servicios.interfaces.IVentaServicios;
import gym.servicios.pagos.ResultadoPago;
import gym.servicios.pagos.StripeSimulado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bson.types.ObjectId;

/**
 *  Selección del método y registro del pago de la venta.
 *
 * @author PC GAMER MASTER RACE
 */
public class pantalla_metodos_pago extends JFrame {
    private final StripeSimulado pasarelaPago = new StripeSimulado();
    private final pantalla_ventas_carrito pantallaCarrito;
    private final pantalla_ventas_principal pantallaPrincipal;
    private final IVentaServicios ventaServicios;
    private final CarritoVentas carrito;
    private final String idCliente;
    private boolean procesando;

    /**
     * Crea una instancia de pantalla metodos pago.
     * @param pantallaCarrito valor de pantalla carrito que se utilizará en la operación.
     * @param pantallaPrincipal valor de pantalla principal que se utilizará en la operación.
     * @param ventaServicios valor de venta servicios que se utilizará en la operación.
     * @param carrito valor de carrito que se utilizará en la operación.
     * @param idCliente identificador de cliente.
     */
    public pantalla_metodos_pago(pantalla_ventas_carrito pantallaCarrito, pantalla_ventas_principal pantallaPrincipal, IVentaServicios ventaServicios, CarritoVentas carrito, String idCliente) {
        this.pantallaCarrito = pantallaCarrito;
        this.pantallaPrincipal = pantallaPrincipal;
        this.ventaServicios = ventaServicios;
        this.carrito = carrito;
        this.idCliente = idCliente;
        construirPantalla();
    }

    /**
     * Construye la interfaz y configura la pantalla.
     */
    private void construirPantalla() {
        setTitle("Métodos de pago | Fit Life Gym");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 410);
        setMinimumSize(new Dimension(600, 380));
        setLocationRelativeTo(pantallaCarrito);
        getContentPane().setBackground(pantalla_ventas_principal.FONDO);
        setLayout(new BorderLayout(12, 12));

        JLabel titulo = new JLabel("MÉTODOS DE PAGO", JLabel.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, pantalla_ventas_principal.ROJO));
        add(titulo, BorderLayout.NORTH);

        JPanel metodos = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 62));
        metodos.setBackground(pantalla_ventas_principal.FONDO);
        metodos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JButton efectivo = crearBotonMetodo("Efectivo");
        efectivo.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                procesarPago("Efectivo");
            }
        });
        JButton tarjeta = crearBotonMetodo("Tarjeta (simular Stripe)");
        tarjeta.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                procesarPago("Tarjeta");
            }
        });
        metodos.add(efectivo);
        metodos.add(tarjeta);
        add(metodos, BorderLayout.CENTER);

        JPanel abajo = new JPanel(new BorderLayout());
        abajo.setBackground(pantalla_ventas_principal.FONDO);
        JLabel monto = new JLabel(String.format(Locale.US, "Total a pagar: $%.2f", carrito.obtenerTotal()));
        monto.setForeground(Color.WHITE);
        monto.setFont(new Font("Arial", Font.BOLD, 18));
        monto.setBorder(BorderFactory.createEmptyBorder(0, 24, 12, 0));
        JButton volver = pantalla_ventas_principal.boton("Volver");
        volver.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_metodos_pago.this.dispose();
                if (pantallaCarrito != null) {
                    pantallaCarrito.setVisible(true);
                }
            }
        });
        JPanel derecha = new JPanel();
        derecha.setBackground(pantalla_ventas_principal.FONDO);
        derecha.add(volver);
        derecha.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 20));
        abajo.add(monto, BorderLayout.WEST);
        abajo.add(derecha, BorderLayout.EAST);
        add(abajo, BorderLayout.SOUTH);
    }

    /**
     * Crea boton metodo.
     * @param texto texto que se va a procesar.
     * @return componente visual creado.
     */
    private JButton crearBotonMetodo(String texto) {
        JButton boton = pantalla_ventas_principal.boton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 17));
        boton.setBackground(new Color(75, 75, 75));
        boton.setBorder(BorderFactory.createLineBorder(pantalla_ventas_principal.ROJO));
        boton.setPreferredSize(new Dimension(225, 58));
        boton.setFocusPainted(false);
        return boton;
    }

    /**
     * Procesa pago.
     * @param nombreMetodo valor de nombre metodo que se utilizará en la operación.
     */
    private void procesarPago(String nombreMetodo) {
        if (procesando) {
            return;
        }
        procesando = true;
        try {
            boolean simularAprobacion = true;
            if ("Tarjeta".equals(nombreMetodo)) {
                Object[] opciones = {"Simular aprobación", "Simular rechazo", "Cancelar"};
                int resultado = JOptionPane.showOptionDialog(this, "modo simulado; no se realizará ningún cobro real.", "Simulación de tarjeta", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                if (resultado == 2 || resultado == JOptionPane.CLOSED_OPTION) {
                    procesando = false;
                    return;
                }
                simularAprobacion = resultado == 0;
            }
            ResultadoPago resultadoPago = pasarelaPago.procesar(carrito.obtenerTotal(), simularAprobacion);
            if (resultadoPago == ResultadoPago.RECHAZADO) {
                procesando = false;
                JOptionPane.showMessageDialog(this, "Pago rechazado. No se registró la venta ni se modificó el stock.", "Pago rechazado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            PagoDTO pago = new PagoDTO();
            pago.setIdPago(new ObjectId().toHexString());
            pago.setMonto(carrito.obtenerTotal());
            pago.setFechaHora(LocalDateTime.now());
            pago.setEstado(EstadoPago.COMPLETADO);
            pago.setMetodoPago(new MetodoPagoDTO(new ObjectId().toHexString(), nombreMetodo));
            List<DetalleVentaDTO> detalles = new ArrayList<>();
            for (CarritoVentas.Item item : carrito.obtenerItems()) {
                detalles.add(new DetalleVentaDTO(item.getProducto(), item.getCantidad(), item.getProducto().getPrecio(), item.obtenerSubtotal()));
            }
            String clienteDeLaVenta = idCliente;
            if (clienteDeLaVenta != null && clienteDeLaVenta.isBlank()) {
                clienteDeLaVenta = null;
            }
            ventaServicios.procesarVenta(clienteDeLaVenta, detalles, pago);

            JOptionPane.showMessageDialog(
                    this,
                    "¡Pago registrado correctamente!\nTotal: "
                            + String.format(Locale.US, "$%.2f", carrito.obtenerTotal()),
                    "Venta completada",
                    JOptionPane.INFORMATION_MESSAGE);
            pantallaPrincipal.finalizarFlujo(pantallaCarrito, this);
        } catch (NegocioException e) {
            procesando = false;
            JOptionPane.showMessageDialog(this, e.getMessage(), "No se pudo completar la venta", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            procesando = false;
            JOptionPane.showMessageDialog(this, "Ocurrió un error al procesar la venta: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
