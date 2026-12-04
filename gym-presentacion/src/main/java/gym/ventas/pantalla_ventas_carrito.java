package gym.ventas;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;

import gym.excepciones.NegocioException;
import gym.servicios.dto.ClienteDTO;
import gym.servicios.interfaces.IVentaServicios;
import gym.servicios.interfaces.IClienteServicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Locale;

/**
 *  Revisión de productos, cliente y total antes del pago.
 *
 * @author PC GAMER MASTER RACE
 */
public class pantalla_ventas_carrito extends JFrame {
    private final pantalla_ventas_principal pantallaPrincipal;
    private final CarritoVentas carrito;
    private final IVentaServicios ventaServicios;
    private final IClienteServicios clienteServicios;
    private final JComboBox<ClienteDTO> clientes = new JComboBox<>();
    private final JTextArea productos = new JTextArea(8, 30);
    private final JLabel descuento = new JLabel("$0.00");
    private final JLabel total = new JLabel();

    /**
     * Crea una instancia de pantalla ventas carrito.
     * @param pantallaPrincipal valor de pantalla principal que se utilizará en la operación.
     * @param carrito valor de carrito que se utilizará en la operación.
     * @param ventaServicios valor de venta servicios que se utilizará en la operación.
     * @param clienteServicios valor de cliente servicios que se utilizará en la operación.
     */
    public pantalla_ventas_carrito(pantalla_ventas_principal pantallaPrincipal, CarritoVentas carrito, IVentaServicios ventaServicios, IClienteServicios clienteServicios) {
        this.pantallaPrincipal = pantallaPrincipal;
        this.carrito = carrito;
        this.ventaServicios = ventaServicios;
        this.clienteServicios = clienteServicios;
        construirPantalla();
        cargarClientes();
        actualizarResumen();
    }

    /**
     * Construye la interfaz y configura la pantalla.
     */
    private void construirPantalla() {
        setTitle("Carrito | Fit Life Gym");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 580);
        setMinimumSize(new Dimension(620, 520));
        setLocationRelativeTo(pantallaPrincipal);
        getContentPane().setBackground(pantalla_ventas_principal.FONDO);
        setLayout(new BorderLayout(12, 12));

        JLabel encabezado = new JLabel("Carrito", JLabel.CENTER);
        encabezado.setForeground(Color.WHITE);
        encabezado.setFont(new Font("Arial", Font.BOLD, 28));
        encabezado.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, pantalla_ventas_principal.ROJO));
        add(encabezado, BorderLayout.NORTH);

        JPanel contenido = new JPanel(new GridBagLayout());
        contenido.setBackground(pantalla_ventas_principal.FONDO);
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        c.gridy = 0;
        JLabel clienteLabel = etiqueta("Cliente (opcional):");
        contenido.add(clienteLabel, c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        configurarComboClientes();
        contenido.add(clientes, c);

        c.gridx = 0;
        c.gridy = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0;
        contenido.add(etiqueta("Productos"), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.weighty = 1;
        productos.setEditable(false);
        productos.setLineWrap(true);
        productos.setWrapStyleWord(true);
        productos.setBackground(new Color(38, 38, 38));
        productos.setForeground(Color.WHITE);
        productos.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane lista = new JScrollPane(productos);
        lista.setPreferredSize(new Dimension(390, 220));
        contenido.add(lista, c);

        c.gridy = 2;
        c.gridx = 0;
        c.fill = GridBagConstraints.NONE;
        c.weighty = 0;
        contenido.add(etiqueta("Descuento:"), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        estilizarValor(descuento);
        contenido.add(descuento, c);

        c.gridy = 3;
        c.gridx = 0;
        contenido.add(etiqueta("Total:"), c);
        c.gridx = 1;
        estilizarValor(total);
        contenido.add(total, c);
        add(contenido, BorderLayout.CENTER);

        JPanel acciones = new JPanel();
        acciones.setBackground(pantalla_ventas_principal.FONDO);
        JButton pagar = pantalla_ventas_principal.boton("+ ACEPTAR");
        pagar.setEnabled(!carrito.estaVacio());
        pagar.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                abrirPago();
            }
        });
        JButton agregarMas = pantalla_ventas_principal.boton("Agregar más");
        agregarMas.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_ventas_carrito.this.dispose();
                if (pantallaPrincipal != null) {
                    pantallaPrincipal.setVisible(true);
                }
            }
        });
        acciones.add(pagar);
        acciones.add(agregarMas);
        acciones.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        add(acciones, BorderLayout.SOUTH);
    }

    /**
     * Actualiza resumen.
     */
    private void actualizarResumen() {
        StringBuilder resumen = new StringBuilder();
        for (CarritoVentas.Item item : carrito.obtenerItems()) {
            resumen.append(item.getProducto().getNombre())
                    .append("  x").append(item.getCantidad())
                    .append("   $").append(String.format(Locale.US, "%.2f", item.obtenerSubtotal()))
                    .append('\n');
        }
        productos.setText(resumen.toString());
        total.setText(String.format(Locale.US, "$%.2f", carrito.obtenerTotal()));
    }

    /**
     * Abre pago.
     */
    private void abrirPago() {
        ClienteDTO clienteSeleccionado = (ClienteDTO) clientes.getSelectedItem();
        String idCliente = null;
        if (clienteSeleccionado != null) {
            idCliente = clienteSeleccionado.getIdCliente();
        }
        pantalla_metodos_pago pantalla = new pantalla_metodos_pago(
                this, pantallaPrincipal, ventaServicios, carrito, idCliente);
        this.setVisible(false);
        pantalla.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        pantalla.addWindowListener(new WindowAdapter() {
            /**
             * Maneja el cierre de la ventana.
             * @param evento evento que activa el método.
             */
            @Override
            public void windowClosing(WindowEvent evento) {
                pantalla_ventas_carrito.this.setVisible(true);
            }
        });
        pantalla.setLocationRelativeTo(this);
        pantalla.setVisible(true);
    }

    /**
     * Carga clientes.
     */
    private void cargarClientes() {
        try {
            for (ClienteDTO cliente : clienteServicios.consultarTodosLosClientes()) {
                clientes.addItem(cliente);
            }
            clientes.setSelectedIndex(-1);
        } catch (NegocioException excepcion) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudieron cargar los clientes. La venta podrá continuar sin cliente.",
                    "Clientes no disponibles",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Configura combo clientes.
     */
    private void configurarComboClientes() {
        clientes.setBackground(new Color(38, 38, 38));
        clientes.setForeground(Color.WHITE);
        clientes.setRenderer(new DefaultListCellRenderer() {
            /**
             * Devuelve el valor de list cell renderer component.
             * @param lista valor de lista que se utilizará en la operación.
             * @param valor valor de valor que se utilizará en la operación.
             * @param indice valor de indice que se utilizará en la operación.
             * @param seleccionado valor de seleccionado que se utilizará en la operación.
             * @param tieneFoco valor de tiene foco que se utilizará en la operación.
             * @return valor solicitado.
             */
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice,
                    boolean seleccionado, boolean tieneFoco) {
                JLabel etiqueta = (JLabel) super.getListCellRendererComponent(
                        lista, valor, indice, seleccionado, tieneFoco);
                if (valor instanceof ClienteDTO) {
                    ClienteDTO cliente = (ClienteDTO) valor;
                    etiqueta.setText(cliente.getNombre() + " " + cliente.getApellido()
                            + "  |  " + cliente.getIdCliente());
                } else if (indice == -1) {
                    etiqueta.setText("Venta sin cliente asociado");
                }
                return etiqueta;
            }
        });
    }

    /**
     * Crea una etiqueta con el texto y el estilo indicados.
     * @param texto texto que se va a procesar.
     * @return componente visual creado.
     */
    private JLabel etiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        return label;
    }

    /**
     * Aplica al total y al descuento el estilo visual de la pantalla.
     * @param label valor de label que se utilizará en la operación.
     */
    private void estilizarValor(JLabel label) {
        label.setForeground(Color.WHITE);
        label.setOpaque(true);
        label.setBackground(new Color(38, 38, 38));
        label.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
    }

}
