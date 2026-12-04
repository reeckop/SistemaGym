package gym.ventas;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import gym.servicios.interfaces.IClienteServicios;
import gym.servicios.interfaces.IProductoServicios;
import gym.servicios.interfaces.IVentaServicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.net.URL;

/**
 *  Selector de categoría para el flujo de venta.
 *
 * @author PC GAMER MASTER RACE
 */
public class pantalla_ventas_principal extends JFrame {
    static final Color FONDO = new Color(17, 17, 17);
    static final Color ROJO = new Color(225, 0, 0);
    static final Color TEXTO = Color.WHITE;

    private final JFrame pantallaAnterior;
    private final IProductoServicios productoServicios;
    private final IClienteServicios clienteServicios;
    private final IVentaServicios ventaServicios;
    private final CarritoVentas carrito = new CarritoVentas();
    private JButton carritoBoton;

    /**
     * Crea una instancia de pantalla ventas principal.
     * @param pantallaAnterior valor de pantalla anterior que se utilizará en la operación.
     * @param productoServicios valor de producto servicios que se utilizará en la operación.
     * @param ventaServicios valor de venta servicios que se utilizará en la operación.
     * @param clienteServicios valor de cliente servicios que se utilizará en la operación.
     */
    public pantalla_ventas_principal(JFrame pantallaAnterior, IProductoServicios productoServicios, IVentaServicios ventaServicios, IClienteServicios clienteServicios) {
        this.pantallaAnterior = pantallaAnterior;
        this.productoServicios = productoServicios;
        this.ventaServicios = ventaServicios;
        this.clienteServicios = clienteServicios;
        construirPantalla();
    }

    /**
     * Construye la interfaz y configura la pantalla.
     */
    private void construirPantalla() {
        setTitle("Ventas | Fit Life Gym");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(900, 560));
        setSize(1060, 650);
        setLocationRelativeTo(pantallaAnterior);
        getContentPane().setBackground(FONDO);
        setLayout(new BorderLayout(18, 18));

        JLabel titulo = new JLabel("VENTAS", JLabel.CENTER);
        titulo.setForeground(TEXTO);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ROJO));
        add(titulo, BorderLayout.NORTH);

        JPanel categorias = new JPanel(new GridLayout(1, 3, 24, 12));
        categorias.setBackground(FONDO);
        categorias.setBorder(BorderFactory.createEmptyBorder(20, 24, 8, 24));
        categorias.add(crearTarjeta("Accesorios", "mancuernas.png", "ACCESORIOS"));
        categorias.add(crearTarjeta("Suplementos", "whey.png", "SUPLEMENTOS"));
        categorias.add(crearTarjeta("Ropa", "playera.png", "ROPA"));
        add(categorias, BorderLayout.CENTER);

        JPanel acciones = new JPanel();
        acciones.setBackground(FONDO);
        JButton volver = boton("Volver");
        volver.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_ventas_principal.this.dispose();
                if (pantallaAnterior != null) {
                    pantallaAnterior.setVisible(true);
                }
            }
        });
        carritoBoton = boton("Carrito (" + carrito.obtenerCantidadTotal() + ")");
        carritoBoton.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                abrirCarrito();
            }
        });
        acciones.add(volver);
        acciones.add(carritoBoton);
        acciones.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));
        add(acciones, BorderLayout.SOUTH);
    }

    /**
     * Crea tarjeta.
     * @param categoria valor de categoria que se utilizará en la operación.
     * @param archivoImagen valor de archivo imagen que se utilizará en la operación.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @return componente visual creado.
     */
    private JPanel crearTarjeta(String categoria, String archivoImagen, String nombre) {
        JPanel tarjeta = new JPanel(new BorderLayout(8, 12));
        tarjeta.setBackground(new Color(28, 28, 28));
        tarjeta.setBorder(BorderFactory.createEmptyBorder(16, 16, 18, 16));
        JLabel encabezado = new JLabel(categoria, JLabel.CENTER);
        encabezado.setForeground(TEXTO);
        encabezado.setFont(new Font("Arial", Font.BOLD, 22));
        JLabel imagen = crearImagenCategoria(archivoImagen);
        tarjeta.add(encabezado, BorderLayout.NORTH);
        tarjeta.add(imagen, BorderLayout.CENTER);
        JButton seleccionar = boton("SELECCIONAR");
        seleccionar.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_ventas_accesorios pantalla = new pantalla_ventas_accesorios(
                        pantalla_ventas_principal.this, categoria,
                        productoServicios, ventaServicios, carrito);
                pantalla_ventas_principal.this.setVisible(false);
                pantalla.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                pantalla.addWindowListener(new WindowAdapter() {
                    /**
                     * Maneja el cierre de la ventana.
                     * @param evento evento que activa el método.
                     */
                    @Override
                    public void windowClosing(WindowEvent evento) {
                        pantalla_ventas_principal.this.setVisible(true);
                    }
                });
                pantalla.setLocationRelativeTo(pantalla_ventas_principal.this);
                pantalla.setVisible(true);
            }
        });
        tarjeta.add(seleccionar, BorderLayout.SOUTH);
        return tarjeta;
    }

    /**
     * Crea imagen categoria.
     * @param archivoImagen valor de archivo imagen que se utilizará en la operación.
     * @return componente visual creado.
     */
    private JLabel crearImagenCategoria(String archivoImagen) {
        String ruta = "/gym/ventas/productos/" + archivoImagen;
        ImageIcon icono = cargarImagen(ruta, 300, 320);
        JLabel imagen = new JLabel(icono, JLabel.CENTER);
        imagen.setOpaque(true);
        imagen.setBackground(FONDO);
        imagen.setPreferredSize(new Dimension(300, 320));
        return imagen;
    }

    /**
     * Carga imagen.
     * @param ruta valor de ruta que se utilizará en la operación.
     * @param ancho valor de ancho que se utilizará en la operación.
     * @param alto valor de alto que se utilizará en la operación.
     * @return resultado de la operación.
     */
    private ImageIcon cargarImagen(String ruta, int ancho, int alto) {
        URL recurso = getClass().getResource(ruta);
        ImageIcon icono = null;
        if (recurso != null) {
            icono = new ImageIcon(recurso);
        } else {
            File archivo = new File(ruta);
            if (archivo.isFile()) {
                icono = new ImageIcon(archivo.getAbsolutePath());
            }
        }

        if (icono == null || icono.getIconWidth() <= 0 || icono.getIconHeight() <= 0) {
            URL predeterminada = getClass().getResource("/gym/ventas/productos/accesorios.jpg");
            if (predeterminada == null) {
                return null;
            }
            icono = new ImageIcon(predeterminada);
        }

        double escala = Math.min(
                (double) ancho / icono.getIconWidth(),
                (double) alto / icono.getIconHeight());
        int anchoAjustado = Math.max(1, (int) (icono.getIconWidth() * escala));
        int altoAjustado = Math.max(1, (int) (icono.getIconHeight() * escala));
        Image imagen = icono.getImage().getScaledInstance(
                anchoAjustado, altoAjustado, Image.SCALE_SMOOTH);
        return new ImageIcon(imagen);
    }

    /**
     * Abre carrito.
     */
    void abrirCarrito() {
        actualizarCantidadCarrito();
        pantalla_ventas_carrito pantalla = new pantalla_ventas_carrito(
                this, carrito, ventaServicios, clienteServicios);
        this.setVisible(false);
        pantalla.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        pantalla.addWindowListener(new WindowAdapter() {
            /**
             * Maneja el cierre de la ventana.
             * @param evento evento que activa el método.
             */
            @Override
            public void windowClosing(WindowEvent evento) {
                pantalla_ventas_principal.this.setVisible(true);
            }
        });
        pantalla.setLocationRelativeTo(this);
        pantalla.setVisible(true);
    }

    /**
     * Actualiza cantidad carrito.
     */
    void actualizarCantidadCarrito() {
        if (carritoBoton != null) {
            carritoBoton.setText("Carrito (" + carrito.obtenerCantidadTotal() + ")");
        }
    }

    /**
     * Obtiene cliente servicios.
     * @return valor solicitado.
     */
    IClienteServicios obtenerClienteServicios() {
        return clienteServicios;
    }

    /**
     * Finaliza flujo.
     * @param carritoPantalla valor de carrito pantalla que se utilizará en la operación.
     * @param pagoPantalla valor de pago pantalla que se utilizará en la operación.
     */
    void finalizarFlujo(JFrame carritoPantalla, JFrame pagoPantalla) {
        if (pagoPantalla != null) {
            pagoPantalla.dispose();
        }
        if (carritoPantalla != null) {
            carritoPantalla.dispose();
        }
        this.dispose();
        if (pantallaAnterior != null) {
            pantallaAnterior.setVisible(true);
        }
    }

    /**
     * Crea un botón con el estilo de la pantalla.
     * @param texto texto que se va a procesar.
     * @return componente visual creado.
     */
    static JButton boton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(ROJO);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        return boton;
    }
}
