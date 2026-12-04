package gym.ventas;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import gym.servicios.dto.ProductoDTO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.net.URL;
import java.util.Locale;

/**
 *  Confirmación visual de un artículo agregado al carrito.
 *
 * @author PC GAMER MASTER RACE
 */
public class pantalla_venta_accesorio_agregado extends JFrame {
    private final pantalla_ventas_accesorios pantallaProductos;

    /**
     * Crea una instancia de pantalla venta accesorio agregado.
     * @param pantallaProductos valor de pantalla productos que se utilizará en la operación.
     * @param producto valor de producto que se utilizará en la operación.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     */
    public pantalla_venta_accesorio_agregado(pantalla_ventas_accesorios pantallaProductos, ProductoDTO producto, int cantidad) {
        this.pantallaProductos = pantallaProductos;
        setTitle("Producto agregado");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(370, 280);
        setMinimumSize(new Dimension(350, 250));
        setLocationRelativeTo(pantallaProductos);
        getContentPane().setBackground(pantalla_ventas_principal.FONDO);
        setLayout(new BorderLayout(12, 12));

        JLabel mensaje = new JLabel("Producto agregado al carrito", JLabel.CENTER);
        mensaje.setForeground(Color.WHITE);
        mensaje.setFont(new Font("Arial", Font.BOLD, 21));
        mensaje.setBorder(BorderFactory.createEmptyBorder(18, 8, 4, 8));
        add(mensaje, BorderLayout.NORTH);

        JPanel resumen = new JPanel(new BorderLayout(10, 8));
        resumen.setBackground(pantalla_ventas_principal.FONDO);
        JLabel imagen = new JLabel(cargarIconoProducto(producto, 100, 90));
        imagen.setOpaque(true);
        imagen.setBackground(Color.WHITE);
        String subtotal = String.format(Locale.US, "%.2f", producto.getPrecio() * cantidad);
        JLabel texto = new JLabel(
                "<html>" + producto.getNombre()
                        + "<br>Cantidad: " + cantidad
                        + "<br>Subtotal: $" + subtotal + "</html>");
        texto.setForeground(Color.WHITE);
        resumen.add(imagen, BorderLayout.WEST);
        resumen.add(texto, BorderLayout.CENTER);
        resumen.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 20));
        add(resumen, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        botones.setBackground(pantalla_ventas_principal.FONDO);
        JButton volver = pantalla_ventas_principal.boton("Volver");
        volver.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_venta_accesorio_agregado.this.dispose();
                if (pantallaProductos != null) {
                    pantallaProductos.setVisible(true);
                }
            }
        });
        JButton carritoBoton = pantalla_ventas_principal.boton("Ver carrito");
        carritoBoton.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_venta_accesorio_agregado.this.dispose();
                if (pantallaProductos != null) {
                    pantallaProductos.setVisible(true);
                }
                pantallaProductos.abrirCarrito();
            }
        });
        botones.add(volver);
        botones.add(carritoBoton);
        botones.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        add(botones, BorderLayout.SOUTH);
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
        if (icono != null) {
            return icono;
        }

        String rutaCategoria = "/gym/ventas/productos/" + imagenCategoria(producto.getCategoria());
        return cargarIcono(rutaCategoria, ancho, alto);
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
     * Obtiene el nombre del archivo de imagen según la categoría.
     * @param categoria valor de categoria que se utilizará en la operación.
     * @return texto resultante.
     */
    private String imagenCategoria(String categoria) {
        String valor = "";
        if (categoria != null) {
            valor = categoria.toLowerCase(Locale.ROOT);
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
        Image imagen = icono.getImage().getScaledInstance(anchoAjustado, altoAjustado, Image.SCALE_SMOOTH);
        return new ImageIcon(imagen);
    }
}
