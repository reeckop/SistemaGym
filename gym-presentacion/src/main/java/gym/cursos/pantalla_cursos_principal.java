/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gym.cursos;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;

import gym.excepciones.NegocioException;
import gym.servicios.dto.CursoDTO;
import gym.servicios.dto.HorarioDTO;
import gym.servicios.interfaces.IClienteServicios;
import gym.servicios.interfaces.ICursoServicios;
import gym.servicios.interfaces.IInscripcionServicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Muestra el catálogo de cursos y sus horarios disponibles.
 *
 * @author drago
 */
public class pantalla_cursos_principal extends JFrame {

    private final JFrame pantallaAnterior;
    private final ICursoServicios cursoServicios;
    private final IInscripcionServicios inscripcionServicios;
    private final IClienteServicios clienteServicios;
    private List<CursoDTO> cursos;
    private String filtro = "Todos";
    private JPanel contenidoCursos;
    private JPanel tarjetasCursos;

    /**
     * Prepara la pantalla y carga los cursos disponibles.
     */
    public pantalla_cursos_principal(JFrame pantallaAnterior, ICursoServicios cursoServicios, IInscripcionServicios inscripcionServicios, IClienteServicios clienteServicios) {
        this.pantallaAnterior = pantallaAnterior;
        this.cursoServicios = cursoServicios;
        this.inscripcionServicios = inscripcionServicios;
        this.clienteServicios = clienteServicios;
        initComponents();
        setTitle("Sistema Gym | Cursos");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(900, 620));
        setSize(1180, 760);
        JScrollPane.getViewport().setBackground(new Color(16, 16, 16));
        JScrollPane.setBorder(BorderFactory.createEmptyBorder());
        jLabel1.setText("SISTEMA GYM / MÓDULO CLASES");
        btn_cursos_volver.setText("Volver");
        btn_cursos_agregar.setText("+ Agregar curso");
        organizarPantalla();
        btn_cursos_volver.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_cursos_principal.this.dispose();
                if (pantallaAnterior != null) {
                    pantallaAnterior.setVisible(true);
                }
            }
        });
        btn_cursos_agregar.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                abrirFormulario();
            }
        });
        contenidoCursos = new JPanel(new BorderLayout(10, 12));
        contenidoCursos.setBackground(new Color(16, 16, 16));
        contenidoCursos.add(filtros(), BorderLayout.NORTH);
        tarjetasCursos = new JPanel(new GridLayout(0, 2, 16, 16));
        tarjetasCursos.setBackground(new Color(16, 16, 16));
        contenidoCursos.add(tarjetasCursos, BorderLayout.CENTER);
        JScrollPane.getViewport().setBackground(new Color(16, 16, 16));
        JScrollPane.setBorder(BorderFactory.createEmptyBorder());
        JScrollPane.setViewportView(contenidoCursos);
        cargarCursos();
    }

    /**
     * Coloca el encabezado, los cursos y los botones en la ventana.
     */
    private void organizarPantalla() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(new Color(16, 16, 16));
        encabezado.add(jLabel1, BorderLayout.CENTER);
        encabezado.add(jSeparator1, BorderLayout.SOUTH);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 12));
        acciones.setBackground(new Color(16, 16, 16));
        acciones.add(btn_cursos_agregar);
        acciones.add(btn_cursos_volver);

        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(new Color(16, 16, 16));
        contenido.add(encabezado, BorderLayout.NORTH);
        contenido.add(JScrollPane, BorderLayout.CENTER);
        contenido.add(acciones, BorderLayout.SOUTH);
        setContentPane(contenido);
    }

    /**
     * Crea los botones para filtrar los cursos por disciplina.
     */
    private JPanel filtros() {
        JPanel panel = new JPanel(new GridLayout(1, 5, 10, 0));
        panel.setOpaque(false);
        String[] nombres = {"Todos", "Box", "Spinning", "Yoga", "Zumba"};

        for (String nombre : nombres) {
            JButton boton = new JButton(nombre);
            boton.setBackground(new Color(48, 48, 48));
            boton.setForeground(Color.WHITE);
            boton.setFocusPainted(false);
            boton.addActionListener(new ActionListener() {
                /**
                 * Procesa la acción realizada en el componente.
                 * @param evento evento que activa el método.
                 */
                @Override
                public void actionPerformed(ActionEvent evento) {
                    filtro = nombre;
                    mostrarTarjetas();
                }
            });
            panel.add(boton);
        }
        return panel;
    }

    /**
     * Obtiene los cursos del servicio y actualiza la lista.
     */
    private void cargarCursos() {
        try {
            cursos = cursoServicios.consultarTodosLosCursos();
            mostrarTarjetas();
        } catch (NegocioException evento) {
            JOptionPane.showMessageDialog(this, evento.getMessage(), "Cursos", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Muestra las tarjetas que coinciden con el filtro seleccionado.
     */
    private void mostrarTarjetas() {
        tarjetasCursos.removeAll();
        tarjetasCursos.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        if (cursos == null) {
            cursos = new ArrayList<>();
        }

        for (CursoDTO curso : cursos) {
            if (curso == null) {
                continue;
            }
            if (curso.getNombre() == null) {
                continue;
            }

            String nombreCurso = curso.getNombre().toLowerCase(Locale.ROOT);
            String filtroSeleccionado = filtro.toLowerCase(Locale.ROOT);
            if ("Todos".equals(filtro) || nombreCurso.contains(filtroSeleccionado)) {
                tarjetasCursos.add(crearTarjeta(curso));
            }
        }

        if (tarjetasCursos.getComponentCount() == 0) {
            JLabel vacio = new JLabel("No hay cursos en esta categoría.", JLabel.CENTER);
            vacio.setForeground(Color.WHITE);
            tarjetasCursos.add(vacio);
        }
        contenidoCursos.revalidate();
        contenidoCursos.repaint();
    }

    /**
     * Crea una tarjeta con la imagen y los horarios disponibles del curso.
     */
    private JPanel crearTarjeta(CursoDTO curso) {
        JPanel tarjeta = new JPanel(new BorderLayout(8, 8));
        tarjeta.setBackground(new Color(27, 27, 27));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(68, 68, 68)), BorderFactory.createEmptyBorder(12, 12, 12, 12)));

        JLabel nombre = new JLabel(curso.getNombre().toUpperCase(), JLabel.CENTER);
        nombre.setForeground(Color.WHITE);
        nombre.setFont(new Font("Arial", Font.BOLD, 19));

        JPanel foto = crearPanelImagen(imagenCurso(curso));

        JPanel horarios = new JPanel(new GridLayout(0, 1, 5, 5));
        horarios.setOpaque(false);
        List<HorarioDTO> listaHorarios = curso.getHorarios();
        if (listaHorarios != null) {
            for (HorarioDTO horario : listaHorarios) {
                if (horario == null) {
                    continue;
                }
                if (horario.getFecha() == null || horario.getHoraInicio() == null
                        || horario.getHoraFin() == null) {
                    continue;
                }
                if (horario.getFecha().isBefore(LocalDate.now())) {
                    continue;
                }
                if (!horario.getHoraInicio().isBefore(horario.getHoraFin())) {
                    continue;
                }
                horarios.add(crearBotonHorario(curso, horario));
            }
        }
        if (horarios.getComponentCount() == 0) {
            JLabel sinHorarios = new JLabel("No hay horarios proximos disponibles.", JLabel.CENTER);
            sinHorarios.setForeground(Color.LIGHT_GRAY);
            horarios.add(sinHorarios);
        }

        tarjeta.add(nombre, BorderLayout.NORTH);
        tarjeta.add(foto, BorderLayout.CENTER);
        tarjeta.add(horarios, BorderLayout.SOUTH);
        tarjeta.setPreferredSize(new Dimension(500, 350));
        return tarjeta;
    }

    /**
     * Crea el botón que abre la inscripción para un horario.
     */
    private JButton crearBotonHorario(CursoDTO curso, HorarioDTO horario) {
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("d 'de' MMMM", new Locale("es", "MX"));
        String texto = horario.getFecha().format(formatoFecha)
                + ": " + horario.getHoraInicio() + " - " + horario.getHoraFin();
        JButton elegir = new JButton(texto + "   |   Seleccionar");
        elegir.setBackground(new Color(205, 0, 0));
        elegir.setForeground(Color.WHITE);
        elegir.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_cursos_individual pantalla = new pantalla_cursos_individual(pantalla_cursos_principal.this, curso, horario, inscripcionServicios, clienteServicios);
                pantalla_cursos_principal.this.setVisible(false);
                pantalla.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                pantalla.addWindowListener(new WindowAdapter() {
                    /**
                     * Maneja el cierre de la ventana.
                     * @param evento evento que activa el método.
                     */
                    @Override
                    public void windowClosing(WindowEvent evento) {
                        pantalla_cursos_principal.this.setVisible(true);
                    }
                });
                pantalla.setLocationRelativeTo(pantalla_cursos_principal.this);
                pantalla.setVisible(true);
            }
        });
        return elegir;
    }

    /**
     * Carga la imagen del curso y muestra un texto si no está disponible.
     */
    private JPanel crearPanelImagen(String ruta) {
        URL recurso = null;
        if (ruta != null) {
            recurso = getClass().getResource(ruta);
        }
        if (recurso == null) {
            recurso = getClass().getResource("/gym/ventas/productos/accesorios.jpg");
        }

        JPanel panel = new JPanel(new BorderLayout());
        JLabel imagen = new JLabel();
        imagen.setHorizontalAlignment(JLabel.CENTER);
        if (recurso != null) {
            ImageIcon icono = ajustarImagen(new ImageIcon(recurso), 480, 210);
            imagen.setIcon(icono);
        } else {
            imagen.setText("Sin imagen");
            imagen.setForeground(Color.WHITE);
        }
        panel.add(imagen, BorderLayout.CENTER);
        panel.setBackground(new Color(24, 24, 24));
        panel.setPreferredSize(new Dimension(480, 210));
        return panel;
    }

    /**
     * Ajusta la imagen para que quepa en la tarjeta.
     */
    private ImageIcon ajustarImagen(ImageIcon iconoOriginal, int anchoMaximo, int altoMaximo) {
        int anchoOriginal = iconoOriginal.getIconWidth();
        int altoOriginal = iconoOriginal.getIconHeight();
        double proporcion = Math.min((double) anchoMaximo / anchoOriginal, (double) altoMaximo / altoOriginal);
        int ancho = (int) (anchoOriginal * proporcion);
        int alto = (int) (altoOriginal * proporcion);
        Image imagen = iconoOriginal.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        return new ImageIcon(imagen);
    }

    /**
     * Busca una imagen conocida según el nombre del curso.
     */
    private String imagenCurso(CursoDTO curso) {
        String nombre = "";
        if (curso.getNombre() != null) {
            nombre = curso.getNombre().toLowerCase(Locale.ROOT);
        }

        if (nombre.contains("spinning")) {
            return "/gym/cursos/spinning.png";
        }
        if (nombre.contains("yoga")) {
            return "/gym/cursos/yoga.png";
        }
        if (nombre.contains("zumba")) {
            return "/gym/cursos/zumba.png";
        }
        if (nombre.contains("box") || nombre.contains("boxeo")) {
            return "/gym/cursos/box.png";
        }
        return curso.getImagen();
    }

    /**
     * Abre el formulario para agregar un curso.
     */
    private void abrirFormulario() {
        pantalla_cursos_agregar formulario = new pantalla_cursos_agregar(this, cursoServicios);
        this.setVisible(false);
        formulario.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        formulario.addWindowListener(new WindowAdapter() {
            /**
             * Maneja el cierre de la ventana.
             * @param evento evento que activa el método.
             */
            @Override
            public void windowClosing(WindowEvent evento) {
                pantalla_cursos_principal.this.setVisible(true);
            }
        });
        formulario.setLocationRelativeTo(this);
        formulario.setVisible(true);
    }

    /**
     * Vuelve a consultar y muestra los cursos disponibles.
     */
    void recargarCursos() {
        cargarCursos();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        jSeparator1 = new JSeparator();
        btn_cursos_agregar = new JButton();
        btn_cursos_volver = new JButton();
        JScrollPane = new JScrollPane();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("CURSOS");

        jSeparator1.setForeground(new java.awt.Color(255, 0, 0));

        btn_cursos_agregar.setBackground(new java.awt.Color(255, 0, 0));
        btn_cursos_agregar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_cursos_agregar.setForeground(new java.awt.Color(255, 255, 255));
        btn_cursos_agregar.setText("+ Agregar Cursos");

        btn_cursos_volver.setBackground(new java.awt.Color(255, 0, 0));
        btn_cursos_volver.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_cursos_volver.setForeground(new java.awt.Color(255, 255, 255));
        btn_cursos_volver.setText("Volver");

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 266, Short.MAX_VALUE)
                        .addComponent(btn_cursos_agregar, GroupLayout.PREFERRED_SIZE, 173, GroupLayout.PREFERRED_SIZE)
                        .addGap(121, 121, 121)
                        .addComponent(btn_cursos_volver, GroupLayout.PREFERRED_SIZE, 131, GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(268, 268, 268)
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(JScrollPane)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, GroupLayout.PREFERRED_SIZE, 10, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JScrollPane, GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_cursos_volver, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_cursos_agregar, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
        );

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JScrollPane JScrollPane;
    private JButton btn_cursos_agregar;
    private JButton btn_cursos_volver;
    private JLabel jLabel1;
    private JPanel jPanel1;
    private JSeparator jSeparator1;
    // End of variables declaration//GEN-END:variables
}
