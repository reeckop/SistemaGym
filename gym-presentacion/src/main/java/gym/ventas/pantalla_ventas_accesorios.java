package gym.ventas;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import gym.excepciones.NegocioException;
import gym.servicios.dto.ProductoDTO;
import gym.servicios.interfaces.IProductoServicios;
import gym.servicios.interfaces.IVentaServicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 *  Catálogo filtrado por categoría con opción para agregar productos.
 *
 * @author PC GAMER MASTER RACE
 */
public class pantalla_ventas_accesorios extends JFrame {
    private final pantalla_ventas_principal pantallaPrincipal;
    private final String categoria;
    private final IProductoServicios productoServicios;
    private final IVentaServicios ventaServicios;
    private final CarritoVentas carrito;
    private JPanel productos;
    private JButton carritoBoton;

    /**
     * Crea una instancia de pantalla ventas accesorios.
     * @param pantallaPrincipal valor de pantalla principal que se utilizará en la operación.
     * @param categoria valor de categoria que se utilizará en la operación.
     * @param productoServicios valor de producto servicios que se utilizará en la operación.
     * @param ventaServicios valor de venta servicios que se utilizará en la operación.
     * @param carrito valor de carrito que se utilizará en la operación.
     */
    public pantalla_ventas_accesorios(pantalla_ventas_principal pantallaPrincipal, String categoria, IProductoServicios productoServicios, IVentaServicios ventaServicios, CarritoVentas carrito) {
        this.pantallaPrincipal = pantallaPrincipal;
        this.categoria = categoria;
        this.productoServicios = productoServicios;
        this.ventaServicios = ventaServicios;
        this.carrito = carrito;
        construirPantalla();
        cargarProductos();
    }

    /**
     * Construye la interfaz y configura la pantalla.
     */
    private void construirPantalla() {
        setTitle(categoria + " | Ventas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(850, 560));
        setSize(1000, 680);
        setLocationRelativeTo(pantallaPrincipal);
        getContentPane().setBackground(pantalla_ventas_principal.FONDO);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(categoria.toUpperCase(), JLabel.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, pantalla_ventas_principal.ROJO));
        add(titulo, BorderLayout.NORTH);

        productos = new JPanel(new GridLayout(0, 3, 16, 16));
        productos.setBackground(pantalla_ventas_principal.FONDO);
        productos.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        JScrollPane scroll = new JScrollPane(productos);
        scroll.getViewport().setBackground(pantalla_ventas_principal.FONDO);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        add(scroll, BorderLayout.CENTER);

        JPanel acciones = new JPanel();
        acciones.setBackground(pantalla_ventas_principal.FONDO);
        JButton volver = pantalla_ventas_principal.boton("Volver a categorías");
        volver.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_ventas_accesorios.this.dispose();
                if (pantallaPrincipal != null) {
                    pantallaPrincipal.setVisible(true);
                }
            }
        });
        carritoBoton = pantalla_ventas_principal.boton("Carrito (" + carrito.obtenerCantidadTotal() + ")");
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
        acciones.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        add(acciones, BorderLayout.SOUTH);
    }

    /**
     * Carga productos.
     */
    private void cargarProductos() {
        try {
            List<ProductoDTO> catalogo = productoServicios.consultarTodosLosProductos();
            List<ProductoDTO> filtrados = new ArrayList<>();
            for (ProductoDTO producto : catalogo) {
                if (categoriaCoincide(producto.getCategoria())) {
                    filtrados.add(producto);
                }
            }
            if (filtrados.isEmpty()) {
                JLabel vacio = new JLabel("No hay productos disponibles en esta categoría.", JLabel.CENTER);
                vacio.setForeground(Color.LIGHT_GRAY);
                vacio.setFont(new Font("Arial", Font.PLAIN, 17));
                productos.setLayout(new BorderLayout());
                productos.add(vacio, BorderLayout.CENTER);
            } else {
                int columnas = Math.min(3, filtrados.size());
                productos.setLayout(new GridLayout(0, columnas, 16, 16));
                for (ProductoDTO producto : filtrados) {
                    productos.add(crearTarjeta(producto));
                }
            }
        } catch (NegocioException e) {
            JLabel error = new JLabel("No se pudo cargar el catálogo: " + e.getMessage(), JLabel.CENTER);
            error.setForeground(Color.WHITE);
            productos.setLayout(new BorderLayout());
            productos.add(error, BorderLayout.CENTER);
        }
    }

    /**
     * Comprueba si la categoría del producto corresponde a la pantalla actual.
     * @param categoriaProducto valor de categoria producto que se utilizará en la operación.
     * @return true si se cumple la condición; de lo contrario, false.
     */
    private boolean categoriaCoincide(String categoriaProducto) {
        return imagenCategoria(categoriaProducto).equals(imagenCategoria(categoria));
    }

    /**
     * Crea tarjeta.
     * @param producto valor de producto que se utilizará en la operación.
     * @return componente visual creado.
     */
    private JPanel crearTarjeta(ProductoDTO producto) {
        JPanel tarjeta = new JPanel(new BorderLayout(8, 7));
        tarjeta.setBackground(new Color(29, 29, 29));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(70, 70, 70)), BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        JLabel imagen = new JLabel(cargarIconoProducto(producto, 300, 260), JLabel.CENTER);
        imagen.setOpaque(true);
        imagen.setBackground(tarjeta.getBackground());
        imagen.setPreferredSize(new Dimension(300, 260));
        JLabel nombre = new JLabel(producto.getNombre(), JLabel.CENTER);
        nombre.setForeground(Color.WHITE);
        nombre.setFont(new Font("Arial", Font.BOLD, 15));
        JLabel precio = new JLabel(String.format(Locale.US, "$%.2f", producto.getPrecio()), JLabel.CENTER);
        precio.setForeground(Color.WHITE);
        JSpinner cantidad = new JSpinner(new SpinnerNumberModel(1, 1, Math.max(producto.getStock(), 1), 1));
        cantidad.setEnabled(producto.getStock() > 0);
        String textoBoton = "Agotado";
        if (producto.getStock() > 0) {
            textoBoton = "Agregar";
        }
        JButton agregar = pantalla_ventas_principal.boton(textoBoton);
        agregar.setEnabled(producto.getStock() > 0);
        agregar.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                agregarProducto(producto, (Integer) cantidad.getValue());
            }
        });
        JPanel acciones = new JPanel(new BorderLayout(6, 6));
        acciones.setBackground(tarjeta.getBackground());
        acciones.add(precio, BorderLayout.NORTH);
        acciones.add(cantidad, BorderLayout.CENTER);
        acciones.add(agregar, BorderLayout.SOUTH);
        tarjeta.add(nombre, BorderLayout.NORTH);
        tarjeta.add(imagen, BorderLayout.CENTER);
        tarjeta.add(acciones, BorderLayout.SOUTH);
        return tarjeta;
    }

    /**
     * Obtiene el nombre del archivo de imagen según la categoría.
     * @param categoriaProducto valor de categoria producto que se utilizará en la operación.
     * @return texto resultante.
     */
    private String imagenCategoria(String categoriaProducto) {
        String valor = "";
        if (categoriaProducto != null) {
            valor = categoriaProducto.toLowerCase(Locale.ROOT);
        }

        if (valor.contains("suplement") || valor.contains("prote")) {
            return "suplementos.jpg";
        }
        if (valor.contains("ropa") || valor.contains("shirt") || valor.contains("playera")) {
            return "ropa.jpg";
        }
        return "accesorios.jpg";
    }

    /**
     * Selecciona la imagen adecuada para el producto indicado.
     * @param producto valor de producto que se utilizará en la operación.
     * @return texto resultante.
     */
    private String rutaImagenProducto(ProductoDTO producto) {
        String nombre = "";
        if (producto.getNombre() != null) {
            nombre = producto.getNombre().toLowerCase(Locale.ROOT);
        }

        if (nombre.contains("mancuerna") || nombre.contains("dumbbell")) {
            return "mancuernas.png";
        }
        if (nombre.contains("cuerda") || nombre.contains("jump rope")) {
            return "cuerda.png";
        }
        if (nombre.contains("creatina")) {
            return "creatina.png";
        }
        if (nombre.contains("whey") || nombre.contains("proteína") || nombre.contains("proteina")) {
            return "whey.png";
        }
        if (nombre.contains("playera") || nombre.contains("camiseta") || nombre.contains("shirt")) {
            return "playera.png";
        }
        if (nombre.contains("guante")) {
            return "guantes.png";
        }
        return producto.getImagen();
    }

    /**
     * Carga icono producto.
     * @param producto valor de producto que se utilizará en la operación.
     * @param ancho valor de ancho que se utilizará en la operación.
     * @param alto valor de alto que se utilizará en la operación.
     * @return resultado de la operación.
     */
    private ImageIcon cargarIconoProducto(ProductoDTO producto, int ancho, int alto) {
        String ruta = rutaImagenProducto(producto);
        ImageIcon icono = cargarIcono(ruta, ancho, alto);

        if (icono == null) {
            String rutaCategoria = "/gym/ventas/productos/" + imagenCategoria(producto.getCategoria());
            icono = cargarIcono(rutaCategoria, ancho, alto);
        }

        return icono;
    }

    /**
     * Carga icono.
     * @param ruta valor de ruta que se utilizará en la operación.
     * @param ancho valor de ancho que se utilizará en la operación.
     * @param alto valor de alto que se utilizará en la operación.
     * @return resultado de la operación.
     */
    private ImageIcon cargarIcono(String ruta, int ancho, int alto) {
        if (ruta == null || ruta.isBlank()) {
            return null;
        }

        String rutaRecurso = ruta;
        if (!ruta.startsWith("/")) {
            rutaRecurso = "/gym/ventas/productos/" + ruta;
        }
        URL recurso = getClass().getResource(rutaRecurso);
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
            return null;
        }

        double escala = Math.min((double) ancho / icono.getIconWidth(), (double) alto / icono.getIconHeight());
        int anchoAjustado = Math.max(1, (int) (icono.getIconWidth() * escala));
        int altoAjustado = Math.max(1, (int) (icono.getIconHeight() * escala));
        Image imagen = icono.getImage().getScaledInstance(
                anchoAjustado, altoAjustado, Image.SCALE_SMOOTH);
        return new ImageIcon(imagen);
    }

    /**
     * Agrega producto.
     * @param producto valor de producto que se utilizará en la operación.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     */
    private void agregarProducto(ProductoDTO producto, int cantidad) {
        int enCarrito = contarUnidadesEnCarrito(producto);
        if (enCarrito + cantidad > producto.getStock()) {
            JOptionPane.showMessageDialog(
                    this,
                    "La cantidad supera las existencias disponibles (" + producto.getStock() + ").",
                    "Stock insuficiente",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        carrito.agregar(producto, cantidad);
        carritoBoton.setText("Carrito (" + carrito.obtenerCantidadTotal() + ")");
        pantallaPrincipal.actualizarCantidadCarrito();
        JOptionPane.showMessageDialog(
                this,
                producto.getNombre() + " se agregó al carrito.",
                "Producto agregado",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Cuenta unidades en carrito.
     * @param producto valor de producto que se utilizará en la operación.
     * @return valor calculado.
     */
    private int contarUnidadesEnCarrito(ProductoDTO producto) {
        int unidades = 0;
        for (CarritoVentas.Item item : carrito.obtenerItems()) {
            String idDelItem = item.getProducto().getIdProducto();
            if (idDelItem.equals(producto.getIdProducto())) {
                unidades += item.getCantidad();
            }
        }
        return unidades;
    }

    /**
     * Abre carrito.
     */
    void abrirCarrito() {
        pantalla_ventas_carrito pantalla = new pantalla_ventas_carrito(pantallaPrincipal, carrito, ventaServicios, pantallaPrincipal.obtenerClienteServicios());
        this.dispose();
        pantalla.setLocationRelativeTo(null);
        pantalla.setVisible(true);
    }
}
