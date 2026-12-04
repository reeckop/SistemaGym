package gym.reportes;

import gym.servicios.enums.EstadoPago;
import gym.servicios.interfaces.IVentaServicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/** Reporte de las ventas registradas en el gimnasio. */
public class pantalla_reportes extends JFrame {
    private static final Color FONDO = new Color(0x131313);
    private static final Color TARJETA = new Color(0x1B1B1B);
    private static final Color CAMPO = new Color(0x222222);
    private static final Color BORDE = new Color(0x373737);
    private static final Color TEXTO = new Color(0xF4F4F4);
    private static final Color SECUNDARIO = new Color(0xD6D6D6);
    private static final Color ACENTO = new Color(0xFF805F);
    private static final Color ROJO = new Color(0xDC2222);
    private static final Locale LOCALE = Locale.forLanguageTag("es-MX");
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/uuuu hh:mm a", Locale.US);

    private final IVentaServicios ventaServicios;
    private final JLabel totalMembresias = indicador();
    private final JLabel totalVentas = indicador();
    private final JLabel totalTienda = indicador();
    private final JComboBox<String> tipo = selector("Todos");
    private final JTextField usuario = campo("Déjalo vacío para incluir a todos los usuarios.");
    private final JTextField inicio = campo("Formato de fecha: dd/mm/aaaa");
    private final JTextField fin = campo("Formato de fecha: dd/mm/aaaa");
    private final JComboBox<String> metodo = selector("Todos");
    private final JComboBox<String> membresia = selector("Todas");
    private final JButton generar = boton("GENERAR REPORTE");
    private final JButton exportar = boton("EXPORTAR EXCEL");
    private final JLabel estado = new JLabel("", JLabel.CENTER);
    private final DefaultTableModel modelo = new DefaultTableModel(FilaReporte.COLUMNAS, 0) {
        /**
         * Indica si cell editable.
         * @param fila valor de fila que se utilizará en la operación.
         * @param columna valor de columna que se utilizará en la operación.
         * @return true si se cumple la condición; de lo contrario, false.
         */
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };
    private final JTable tabla = new JTable(modelo);
    private List<FilaReporte> resultados = List.of();

    /**
     * Crea una instancia de pantalla reportes.
     * @param ventaServicios valor de venta servicios que se utilizará en la operación.
     */
    public pantalla_reportes(IVentaServicios ventaServicios) {
        super("Reporte de ventas");
        this.ventaServicios = ventaServicios;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setContentPane(crearContenido());
        pack();
        setMinimumSize(new Dimension(770, 710));
        getRootPane().setDefaultButton(generar);
        generar.addActionListener(new java.awt.event.ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evento) {
                generarReporte();
            }
        });
        exportar.setEnabled(false);
        exportar.addActionListener(new java.awt.event.ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evento) {
                exportarReporte();
            }
        });
        addWindowListener(new WindowAdapter() {
            /**
             * Maneja la apertura de la ventana.
             * @param evento evento que activa el método.
             */
            @Override
            public void windowOpened(WindowEvent evento) {
                generarReporte();
            }
        });
    }

    /**
     * Crea contenido.
     * @return componente visual creado.
     */
    private JPanel crearContenido() {
        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(FONDO);
        contenido.setPreferredSize(new Dimension(834, 801));

        JLabel titulo = etiqueta("REPORTE DE VENTAS", 30, Font.BOLD, SECUNDARIO);
        titulo.setHorizontalAlignment(JLabel.CENTER);
        titulo.setPreferredSize(new Dimension(0, 67));
        titulo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0x8D1717)));
        contenido.add(titulo, BorderLayout.NORTH);

        JPanel cuerpo = new JPanel(new BorderLayout());
        cuerpo.setOpaque(false);
        cuerpo.setBorder(BorderFactory.createEmptyBorder(26, 31, 26, 31));
        contenido.add(cuerpo, BorderLayout.CENTER);

        JPanel superior = new JPanel();
        superior.setOpaque(false);
        superior.setLayout(new BoxLayout(superior, BoxLayout.Y_AXIS));
        cuerpo.add(superior, BorderLayout.NORTH);

        JPanel tarjetas = new JPanel(new GridLayout(1, 3, 24, 0));
        tarjetas.setOpaque(false);
        tarjetas.setPreferredSize(new Dimension(0, 106));
        tarjetas.setMaximumSize(new Dimension(Integer.MAX_VALUE, 106));
        tarjetas.add(tarjeta("MEMBRESÍAS", totalMembresias));
        tarjetas.add(tarjeta("VENTAS", totalVentas));
        tarjetas.add(tarjeta("TIENDA", totalTienda));
        superior.add(tarjetas);
        superior.add(Box.createVerticalStrut(16));

        JPanel filtros = new JPanel(new GridLayout(2, 3, 16, 14));
        filtros.setOpaque(false);
        filtros.setBorder(BorderFactory.createEmptyBorder(0, 11, 0, 11));
        filtros.setMaximumSize(new Dimension(Integer.MAX_VALUE, 134));
        filtros.add(filtro("Tipo de reporte", tipo));
        filtros.add(filtro("No. de usuario", usuario));
        filtros.add(filtro("Fecha inicial", inicio));
        filtros.add(filtro("Fecha fin", fin));
        filtros.add(filtro("Método de pago", metodo));
        filtros.add(filtro("Membresía", membresia));
        superior.add(filtros);
        superior.add(Box.createVerticalStrut(15));
        superior.add(centrar(generar));
        superior.add(Box.createVerticalStrut(21));

        JLabel resultadosTitulo = etiqueta("RESULTADOS", 20, Font.BOLD, ACENTO);
        superior.add(centrar(resultadosTitulo));
        superior.add(Box.createVerticalStrut(15));

        cuerpo.add(crearTabla(), BorderLayout.CENTER);
        JPanel pie = new JPanel(new BorderLayout());
        pie.setOpaque(false);
        estado.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        estado.setForeground(SECUNDARIO);
        estado.setPreferredSize(new Dimension(0, 35));
        pie.add(estado, BorderLayout.NORTH);
        pie.add(centrar(exportar), BorderLayout.SOUTH);
        cuerpo.add(pie, BorderLayout.SOUTH);
        return contenido;
    }

    /**
     * Crea tabla.
     * @return componente visual creado.
     */
    private JScrollPane crearTabla() {
        tabla.setBackground(new Color(0x181818));
        tabla.setForeground(TEXTO);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(36);
        tabla.setFillsViewportHeight(true);
        tabla.setGridColor(new Color(0x2A2A2A));
        tabla.setShowGrid(true);
        tabla.setSelectionBackground(new Color(0x572726));
        tabla.setSelectionForeground(TEXTO);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 36));
        tabla.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            /**
             * Devuelve el valor de table cell renderer component.
             * @param table valor de table que se utilizará en la operación.
             * @param valor valor de valor que se utilizará en la operación.
             * @param seleccionado valor de seleccionado que se utilizará en la operación.
             * @param foco valor de foco que se utilizará en la operación.
             * @param fila valor de fila que se utilizará en la operación.
             * @param columna valor de columna que se utilizará en la operación.
             * @return valor solicitado.
             */
            @Override
            public Component getTableCellRendererComponent(JTable table, Object valor,
                    boolean seleccionado, boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(table, valor, false, false, fila, columna);
                setHorizontalAlignment(JLabel.CENTER);
                setBackground(new Color(0x202020));
                setForeground(SECUNDARIO);
                setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(0x2A2A2A)));
                return this;
            }
        });
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            /**
             * Devuelve el valor de table cell renderer component.
             * @param table valor de table que se utilizará en la operación.
             * @param valor valor de valor que se utilizará en la operación.
             * @param seleccionado valor de seleccionado que se utilizará en la operación.
             * @param foco valor de foco que se utilizará en la operación.
             * @param fila valor de fila que se utilizará en la operación.
             * @param columna valor de columna que se utilizará en la operación.
             * @return valor solicitado.
             */
            @Override
            public Component getTableCellRendererComponent(JTable table, Object valor,
                    boolean seleccionado, boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(table, valor, seleccionado, foco, fila, columna);
                setHorizontalAlignment(columna == 1 ? JLabel.LEFT : JLabel.CENTER);
                setFont(columna == 3 ? tabla.getFont().deriveFont(12f) : tabla.getFont());
                if (!seleccionado) {
                    setBackground(tabla.getBackground());
                    setForeground(columna == 2 ? colorMembresia(getText()) : TEXTO);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
                setToolTipText(getText());
                return this;
            }
        });
        int[] anchos = {86, 133, 78, 153, 94, 65, 60, 103};
        for (int columna = 0; columna < anchos.length; columna++) {
            tabla.getColumnModel().getColumn(columna).setPreferredWidth(anchos[columna]);
        }
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(tabla.getBackground());
        return scroll;
    }

    /**
     * Genera reporte.
     */
    private void generarReporte() {
        LocalDate desde;
        LocalDate hasta;
        try {
            desde = leerFecha(inicio);
            hasta = leerFecha(fin);
        } catch (DateTimeParseException ex) {
            estado.setText("Ingresa fechas válidas con el formato dd/mm/aaaa.");
            return;
        }
        if (desde != null && hasta != null && desde.isAfter(hasta)) {
            estado.setText("La fecha inicial debe ser anterior o igual a la fecha fin.");
            return;
        }
        String id = usuario.getText().strip().replaceFirst("^#", "");
        String tipoElegido = seleccion(tipo);
        String metodoElegido = seleccion(metodo);
        String membresiaElegida = seleccion(membresia);
        generar.setEnabled(false);
        exportar.setEnabled(false);
        estado.setText("Consultando ventas…");

        new SwingWorker<List<FilaReporte>, Void>() {
            /**
             * Genera los datos del reporte en segundo plano.
             * @return lista con los resultados.
             * @throws Exception si ocurre un error durante la operación.
             */
            @Override
            protected List<FilaReporte> doInBackground() throws Exception {
                List<FilaReporte> filas = new ArrayList<>();
                List<gym.servicios.dto.VentaDTO> ventas = ventaServicios.consultarVentas();
                for (gym.servicios.dto.VentaDTO venta : ventas) {
                    if (venta.getPago() == null || venta.getPago().getEstado() == null
                            || venta.getPago().getEstado() == EstadoPago.COMPLETADO) {
                        filas.add(FilaReporte.deVenta(venta));
                    }
                }

                Collections.sort(filas, new Comparator<FilaReporte>() {
                    /**
                     * Compara dos filas del reporte según la columna seleccionada.
                     * @param primera valor de primera que se utilizará en la operación.
                     * @param segunda valor de segunda que se utilizará en la operación.
                     * @return valor calculado.
                     */
                    @Override
                    public int compare(FilaReporte primera, FilaReporte segunda) {
                        if (primera.fecha() == null && segunda.fecha() == null) {
                            return 0;
                        }
                        if (primera.fecha() == null) {
                            return 1;
                        }
                        if (segunda.fecha() == null) {
                            return -1;
                        }
                        return segunda.fecha().compareTo(primera.fecha());
                    }
                });
                return filas;
            }

            /**
             * Actualiza la interfaz cuando termina la tarea en segundo plano.
             */
            @Override
            protected void done() {
                try {
                    List<FilaReporte> ventas = get();
                    actualizarOpciones(tipo, "Todos", obtenerTipos(ventas));
                    actualizarOpciones(metodo, "Todos", obtenerMetodos(ventas));
                    actualizarOpciones(membresia, "Todas", obtenerMembresias(ventas));
                    mostrar(filtrarVentas(ventas, id, tipoElegido, metodoElegido,
                            membresiaElegida, desde, hasta));
                    estado.setText(resultados.isEmpty() ? "No hay ventas para los filtros seleccionados." : "");
                } catch (ExecutionException ex) {
                    estado.setText("No se pudieron consultar las ventas. Intenta generar el reporte de nuevo.");
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    estado.setText("Se interrumpió la consulta de ventas.");
                } finally {
                    generar.setEnabled(true);
                    exportar.setEnabled(!resultados.isEmpty());
                }
            }
        }.execute();
    }

    /**
     * Muestra la operación solicitada.
     * @param ventas valor de ventas que se utilizará en la operación.
     */
    private void mostrar(List<FilaReporte> ventas) {
        resultados = ventas;
        modelo.setRowCount(0);
        for (FilaReporte fila : ventas) {
            modelo.addRow(new Object[]{
                fila.usuario().isBlank() ? "—" : "#" + fila.usuario(),
                visible(fila.nombre()), visible(fila.membresia()),
                fila.fecha() == null ? "—" : FECHA_HORA.format(fila.fecha()),
                fila.tipo(), fila.cantidad(), "$" + importe(fila.total()), visible(fila.metodo())
            });
        }
        totalMembresias.setText(importe(total("Membresía")) + " MXN");
        totalVentas.setText(NumberFormat.getIntegerInstance(LOCALE).format(ventas.size()));
        totalTienda.setText(importe(total("Tienda")) + " MXN");
    }

    /**
     * Obtiene tipos.
     * @param ventas valor de ventas que se utilizará en la operación.
     * @return lista con los resultados.
     */
    private List<String> obtenerTipos(List<FilaReporte> ventas) {
        List<String> tipos = new ArrayList<>();
        for (FilaReporte fila : ventas) {
            tipos.add(fila.tipo());
        }
        return tipos;
    }

    /**
     * Obtiene metodos.
     * @param ventas valor de ventas que se utilizará en la operación.
     * @return lista con los resultados.
     */
    private List<String> obtenerMetodos(List<FilaReporte> ventas) {
        List<String> metodos = new ArrayList<>();
        for (FilaReporte fila : ventas) {
            metodos.add(fila.metodo());
        }
        return metodos;
    }

    /**
     * Obtiene membresias.
     * @param ventas valor de ventas que se utilizará en la operación.
     * @return lista con los resultados.
     */
    private List<String> obtenerMembresias(List<FilaReporte> ventas) {
        List<String> membresias = new ArrayList<>();
        for (FilaReporte fila : ventas) {
            membresias.add(fila.membresia());
        }
        return membresias;
    }

    /**
     * Filtra ventas.
     * @param ventas valor de ventas que se utilizará en la operación.
     * @param id valor de id que se utilizará en la operación.
     * @param tipoElegido valor de tipo elegido que se utilizará en la operación.
     * @param metodoElegido valor de metodo elegido que se utilizará en la operación.
     * @param membresiaElegida valor de membresia elegida que se utilizará en la operación.
     * @param desde fecha inicial del periodo.
     * @param hasta fecha final del periodo.
     * @return lista con los resultados.
     */
    private List<FilaReporte> filtrarVentas(List<FilaReporte> ventas, String id,
            String tipoElegido, String metodoElegido, String membresiaElegida,
            LocalDate desde, LocalDate hasta) {
        List<FilaReporte> filtradas = new ArrayList<>();
        for (FilaReporte fila : ventas) {
            boolean coincideUsuario = id.isEmpty() || id.equalsIgnoreCase("Todos")
                    || id.equalsIgnoreCase(fila.usuario());
            boolean coincideTipo = tipoElegido == null || tipoElegido.equals(fila.tipo());
            boolean coincideMetodo = metodoElegido == null
                    || metodoElegido.equalsIgnoreCase(fila.metodo());
            boolean coincideMembresia = membresiaElegida == null
                    || membresiaElegida.equalsIgnoreCase(fila.membresia());

            if (coincideUsuario && coincideTipo && coincideMetodo && coincideMembresia
                    && fila.enPeriodo(desde, hasta)) {
                filtradas.add(fila);
            }
        }
        return filtradas;
    }

    /**
     * Suma los importes de las ventas que coinciden con el tipo indicado.
     * @param tipoVenta valor de tipo venta que se utilizará en la operación.
     * @return valor calculado.
     */
    private double total(String tipoVenta) {
        double suma = 0;
        for (FilaReporte fila : resultados) {
            if (tipoVenta.equals(fila.tipo())) {
                suma += fila.total();
            }
        }
        return suma;
    }

    /**
     * Exporta reporte.
     */
    private void exportarReporte() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Exportar reporte de ventas");
        selector.setFileFilter(new FileNameExtensionFilter("Libro de Excel (*.xlsx)", "xlsx"));
        selector.setAcceptAllFileFilterUsed(false);
        selector.setSelectedFile(new java.io.File("reporte-ventas.xlsx"));
        if (selector.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path destino = selector.getSelectedFile().toPath();
        if (!destino.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".xlsx")) {
            destino = destino.resolveSibling(destino.getFileName() + ".xlsx");
        }
        if (Files.exists(destino) && JOptionPane.showConfirmDialog(this, "¿Quieres reemplazar el archivo existente?",
                "Exportar Excel", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            ExportadorReporte.guardar(destino, resultados);
            estado.setText("Reporte exportado a Excel.");
        } catch (IOException ex) {
            estado.setText("No se pudo guardar el reporte. Verifica la ubicación del archivo.");
        }
    }

    /**
     * Crea una tarjeta visual para mostrar un indicador del reporte.
     * @param titulo valor de titulo que se utilizará en la operación.
     * @param valor valor de valor que se utilizará en la operación.
     * @return componente visual creado.
     */
    private static JPanel tarjeta(String titulo, JLabel valor) {
        JPanel tarjeta = new JPanel(new GridBagLayout());
        tarjeta.setBackground(TARJETA);
        tarjeta.setBorder(BorderFactory.createLineBorder(BORDE));
        GridBagConstraints posicion = new GridBagConstraints();
        posicion.gridx = 0;
        posicion.gridy = 0;
        posicion.insets = new Insets(0, 0, 9, 0);
        tarjeta.add(etiqueta(titulo, 19, Font.BOLD, ACENTO), posicion);
        posicion.gridy++;
        posicion.weightx = 1;
        posicion.fill = GridBagConstraints.HORIZONTAL;
        posicion.insets = new Insets(0, 0, 0, 0);
        tarjeta.add(valor, posicion);
        return tarjeta;
    }

    /**
     * Crea una fila de filtro con su etiqueta y control.
     * @param titulo valor de titulo que se utilizará en la operación.
     * @param control valor de control que se utilizará en la operación.
     * @return componente visual creado.
     */
    private static JPanel filtro(String titulo, JComponent control) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        JLabel etiqueta = etiqueta(titulo, 14, Font.PLAIN, SECUNDARIO);
        etiqueta.setLabelFor(control);
        panel.add(etiqueta, BorderLayout.NORTH);
        panel.add(control, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Coloca el componente en el centro del panel.
     * @param control valor de control que se utilizará en la operación.
     * @return componente visual creado.
     */
    private static JPanel centrar(JComponent control) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.add(control);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, control.getPreferredSize().height));
        return panel;
    }

    /**
     * Crea una etiqueta con el texto y el estilo indicados.
     * @param texto texto que se va a procesar.
     * @param size valor de size que se utilizará en la operación.
     * @param estilo valor de estilo que se utilizará en la operación.
     * @param color valor de color que se utilizará en la operación.
     * @return componente visual creado.
     */
    private static JLabel etiqueta(String texto, int size, int estilo, Color color) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Segoe UI", estilo, size));
        etiqueta.setForeground(color);
        return etiqueta;
    }

    /**
     * Crea el indicador visual de carga.
     * @return componente visual creado.
     */
    private static JLabel indicador() {
        JLabel valor = new JLabel("", JLabel.CENTER);
        valor.setFont(new Font(Font.MONOSPACED, Font.BOLD, 23));
        valor.setForeground(TEXTO);
        valor.setPreferredSize(new Dimension(0, valor.getFontMetrics(valor.getFont()).getHeight()));
        return valor;
    }

    /**
     * Crea un botón con el estilo de la pantalla.
     * @param texto texto que se va a procesar.
     * @return componente visual creado.
     */
    private static JButton boton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(ROJO);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 17));
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(416, 43));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
    }

    /**
     * Crea un campo de texto con el texto de ayuda indicado.
     * @param ayuda valor de ayuda que se utilizará en la operación.
     * @return componente visual creado.
     */
    private static JTextField campo(String ayuda) {
        JTextField campo = new JTextField();
        campo.setHorizontalAlignment(JTextField.CENTER);
        campo.setCaretColor(TEXTO);
        campo.setToolTipText(ayuda);
        campo.getAccessibleContext().setAccessibleDescription(ayuda);
        estiloCampo(campo);
        return campo;
    }

    /**
     * Crea una lista desplegable con las opciones indicadas.
     * @param opciones valor de opciones que se utilizará en la operación.
     * @return componente visual creado.
     */
    private static JComboBox<String> selector(String... opciones) {
        JComboBox<String> selector = new JComboBox<>(opciones);
        selector.setUI(new BasicComboBoxUI() {
            /**
             * Dibuja el valor actual del selector con el estilo del reporte.
             * @param g valor de g que se utilizará en la operación.
             * @param bounds valor de bounds que se utilizará en la operación.
             * @param foco valor de foco que se utilizará en la operación.
             */
            @Override
            public void paintCurrentValue(Graphics g, Rectangle bounds, boolean foco) {
                super.paintCurrentValue(g, bounds, false);
            }

            /**
             * Dibuja el fondo del valor actual del selector.
             * @param g valor de g que se utilizará en la operación.
             * @param bounds valor de bounds que se utilizará en la operación.
             * @param foco valor de foco que se utilizará en la operación.
             */
            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean foco) {
                super.paintCurrentValueBackground(g, bounds, false);
            }

            /**
             * Crea arrow button.
             * @return componente visual creado.
             */
            @Override
            protected JButton createArrowButton() {
                JButton flecha = new BasicArrowButton(SwingConstants.SOUTH, CAMPO, CAMPO, SECUNDARIO, CAMPO) {
                    /**
                     * Dibuja el indicador de despliegue del selector.
                     * @param g valor de g que se utilizará en la operación.
                     * @param x valor de x que se utilizará en la operación.
                     * @param y valor de y que se utilizará en la operación.
                     * @param size valor de size que se utilizará en la operación.
                     * @param direccion valor de direccion que se utilizará en la operación.
                     * @param habilitado valor de habilitado que se utilizará en la operación.
                     */
                    @Override
                    public void paintTriangle(Graphics g, int x, int y, int size, int direccion, boolean habilitado) {
                        int margen = (size - 5) / 2;
                        super.paintTriangle(g, x + margen, y + margen, 5, direccion, habilitado);
                    }
                };
                flecha.setBorder(BorderFactory.createEmptyBorder());
                return flecha;
            }
        });
        ListCellRenderer<? super String> original = selector.getRenderer();
        selector.setRenderer(new ListCellRenderer<String>() {
            /**
             * Devuelve el valor de list cell renderer component.
             * @param lista valor de lista que se utilizará en la operación.
             * @param valor valor de valor que se utilizará en la operación.
             * @param indice valor de indice que se utilizará en la operación.
             * @param elegido valor de elegido que se utilizará en la operación.
             * @param foco valor de foco que se utilizará en la operación.
             * @return valor solicitado.
             */
            @Override
            public Component getListCellRendererComponent(JList<? extends String> lista,
                    String valor, int indice, boolean elegido, boolean foco) {
                Component item = original.getListCellRendererComponent(
                        lista, valor, indice, elegido, foco);
                if (elegido && indice >= 0) {
                    item.setBackground(new Color(0x572726));
                } else {
                    item.setBackground(CAMPO);
                }
                item.setForeground(TEXTO);
                return item;
            }
        });
        estiloCampo(selector);
        return selector;
    }

    /**
     * Aplica el estilo de la pantalla al campo indicado.
     * @param campo valor de campo que se utilizará en la operación.
     */
    private static void estiloCampo(JComponent campo) {
        campo.setBackground(CAMPO);
        campo.setForeground(TEXTO);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(0, 34));
        campo.setBorder(bordeCampo(BORDE));
        campo.addFocusListener(new FocusAdapter() {
            /**
             * Aplica el estilo del campo cuando recibe el foco.
             * @param evento evento que activa el método.
             */
            @Override
            public void focusGained(FocusEvent evento) {
                campo.setBorder(bordeCampo(new Color(0x727272)));
            }

            /**
             * Restaura el estilo del campo cuando pierde el foco.
             * @param evento evento que activa el método.
             */
            @Override
            public void focusLost(FocusEvent evento) {
                campo.setBorder(bordeCampo(BORDE));
            }
        });
    }

    /**
     * Crea el borde del campo con el color indicado.
     * @param color valor de color que se utilizará en la operación.
     * @return resultado de la operación.
     */
    private static javax.swing.border.Border bordeCampo(Color color) {
        return BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(color),
                BorderFactory.createEmptyBorder(0, 9, 0, 9));
    }

    /**
     * Devuelve el valor seleccionado en la lista.
     * @param selector valor de selector que se utilizará en la operación.
     * @return texto resultante.
     */
    private static String seleccion(JComboBox<String> selector) {
        return selector.getSelectedIndex() <= 0 ? null : (String) selector.getSelectedItem();
    }

    /**
     * Actualiza opciones.
     * @param selector valor de selector que se utilizará en la operación.
     * @param todos valor de todos que se utilizará en la operación.
     * @param opciones valor de opciones que se utilizará en la operación.
     */
    private static void actualizarOpciones(JComboBox<String> selector, String todos, List<String> opciones) {
        String anterior = seleccion(selector);
        selector.removeAllItems();
        selector.addItem(todos);
        // Conserva el filtro elegido aunque ya no aparezca en las ventas nuevas.
        TreeSet<String> valores = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (String opcion : opciones) {
            if (opcion != null && !opcion.isBlank()) {
                valores.add(opcion);
            }
        }
        if (anterior != null) {
            valores.add(anterior);
        }
        for (String valor : valores) {
            selector.addItem(valor);
        }
        if (anterior != null) {
            for (int i = 1; i < selector.getItemCount(); i++) {
                if (anterior.equalsIgnoreCase(selector.getItemAt(i))) {
                    selector.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    /**
     * Lee la fecha del campo y la convierte a una fecha del sistema.
     * @param campo valor de campo que se utilizará en la operación.
     * @return resultado de la operación.
     */
    private static LocalDate leerFecha(JTextField campo) {
        String texto = campo.getText().strip();
        return texto.isEmpty() ? null : LocalDate.parse(texto, FECHA);
    }

    /**
     * Formatea el importe con dos decimales.
     * @param valor valor de valor que se utilizará en la operación.
     * @return texto resultante.
     */
    private static String importe(double valor) {
        NumberFormat formato = NumberFormat.getNumberInstance(LOCALE);
        formato.setMinimumFractionDigits(valor == Math.rint(valor) ? 0 : 2);
        formato.setMaximumFractionDigits(2);
        return formato.format(valor);
    }

    /**
     * Devuelve un texto que puede mostrarse al usuario.
     * @param valor valor de valor que se utilizará en la operación.
     * @return texto resultante.
     */
    private static String visible(String valor) {
        return valor.isBlank() ? "—" : valor;
    }

    /**
     * Obtiene el color asociado al nombre de la membresía.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @return resultado de la operación.
     */
    private static Color colorMembresia(String nombre) {
        String valor = nombre.toLowerCase(Locale.ROOT);
        if (valor.equals("oro")) {
            return new Color(0xFFC433);
        }
        if (valor.equals("plata")) {
            return new Color(0xC2CFDC);
        }
        if (valor.equals("bronce")) {
            return new Color(0xFFA055);
        }
        return TEXTO;
    }
}
