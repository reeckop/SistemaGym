/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gym.cursos;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;

import gym.excepciones.NegocioException;
import gym.servicios.dto.ClienteDTO;
import gym.servicios.dto.CursoDTO;
import gym.servicios.dto.HorarioDTO;
import gym.servicios.dto.InscripcionDTO;
import gym.servicios.enums.EstadoInscripcion;
import gym.servicios.interfaces.IClienteServicios;
import gym.servicios.interfaces.IInscripcionServicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Permite elegir un horario e inscribir a un cliente en el curso.
 *
 * @author drago
 */
public class pantalla_cursos_individual extends JFrame {

    private CursoDTO curso;
    private IInscripcionServicios inscripcionServicios;
    private IClienteServicios clienteServicios;
    private JComboBox<ClienteDTO> clientes = new JComboBox<>();
    private List<HorarioDTO> horarios;
    private JFrame anterior;
    /**
     * Prepara la ventana con el curso y el horario seleccionado.
     */
    public pantalla_cursos_individual(JFrame anterior, CursoDTO curso, HorarioDTO horarioElegido, IInscripcionServicios inscripcionServicios, IClienteServicios clienteServicios) {
        this.anterior = anterior;
        this.curso = curso;
        this.inscripcionServicios = inscripcionServicios;
        this.clienteServicios = clienteServicios;

        initComponents();

        setTitle("Horarios | " + curso.getNombre());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(760, 500);
        setLocationRelativeTo(anterior);
        nombre_curso.setText(curso.getNombre().toUpperCase());
        if (horarioElegido == null) {
            horarios = new ArrayList<>();
        } else {
            horarios = new ArrayList<>();
            horarios.add(horarioElegido);
        }
        configurarHorario(0, campo_txt_fecha_hora1, btn_seleccionar1);
        configurarHorario(1, campo_txt_fecha_hora2, btn_seleccionar2);
        campo_txt_fecha_hora2.setVisible(false);
        btn_seleccionar2.setVisible(false);

        JPanel original = (JPanel) getContentPane().getComponent(0);
        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(Color.BLACK);
        raiz.add(crearSelectorCliente(), BorderLayout.NORTH);
        raiz.add(original, BorderLayout.CENTER);

        JButton volver = new JButton("Volver a cursos");
        volver.setBackground(new Color(205, 0, 0));
        volver.setForeground(Color.WHITE);
        volver.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_cursos_individual.this.dispose();
                if (anterior != null) {
                    anterior.setVisible(true);
                }
            }
        });
        JPanel pie = new JPanel();
        pie.setBackground(Color.BLACK);
        pie.add(volver);
        raiz.add(pie, BorderLayout.SOUTH);
        setContentPane(raiz);
        cargarClientes();
    }

    /**
     * Crea el selector para elegir al cliente de la inscripción.
     */
    private JPanel crearSelectorCliente() {
        JPanel panel = new JPanel(new BorderLayout(12, 0));
        panel.setBackground(Color.BLACK);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 24, 10, 24));

        JLabel etiqueta = new JLabel("Cliente para inscribir:");
        etiqueta.setForeground(Color.WHITE);
        panel.add(etiqueta, BorderLayout.WEST);

        clientes.setBackground(new Color(48, 48, 48));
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
            public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice, boolean seleccionado, boolean tieneFoco) {
                JLabel texto = (JLabel) super.getListCellRendererComponent(lista, valor, indice, seleccionado, tieneFoco);
                if (valor instanceof ClienteDTO) {
                    ClienteDTO cliente = (ClienteDTO) valor;
                    texto.setText(cliente.getNombre() + " " + cliente.getApellido() + " | " + cliente.getIdCliente());
                } else if (indice == -1) {
                    texto.setText("Selecciona un cliente");
                }
                return texto;
            }
        });
        panel.add(clientes, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Carga los clientes disponibles en el selector.
     */
    private void cargarClientes() {
        try {
            for (ClienteDTO cliente : clienteServicios.consultarTodosLosClientes()) {
                clientes.addItem(cliente);
            }
            clientes.setSelectedIndex(-1);
        } catch (NegocioException excepcion) {
            JOptionPane.showMessageDialog(this, "No se pudieron cargar los clientes: " + excepcion.getMessage(), "Clientes", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Muestra el horario y prepara su botón de inscripción.
     */
    private void configurarHorario(int indice, JTextField campo, JButton boton) {
        if (indice >= horarios.size()) {
            return;
        }
        HorarioDTO horario = horarios.get(indice);
        campo.setEditable(false);
        campo.setText(horario.getFecha().format(DateTimeFormatter.ofPattern("d 'de' MMMM", new Locale("es", "MX"))) + "   " + horario.getHoraInicio() + " - " + horario.getHoraFin());
        boton.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                inscribir(horario);
            }
        });
    }

    /**
     * Registra al cliente seleccionado en el horario indicado.
     */
    private void inscribir(HorarioDTO horario) {
        ClienteDTO clienteSeleccionado = (ClienteDTO) clientes.getSelectedItem();
        if (clienteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona al cliente que se inscribirá al curso.", "Inscripción", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            InscripcionDTO inscripcion = new InscripcionDTO(
                    null,
                    LocalDate.now(),
                    EstadoInscripcion.ACTIVA,
                    clienteSeleccionado.getIdCliente(),
                    horario);
            inscripcionServicios.registrarInscripcion(inscripcion);
            JOptionPane.showMessageDialog(this, "Inscripción registrada para " + curso.getNombre() + ".");
        } catch (NegocioException evento) {
            JOptionPane.showMessageDialog(this, evento.getMessage(), "No se pudo inscribir", JOptionPane.WARNING_MESSAGE);
        }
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
        nombre_curso = new JLabel();
        jSeparator1 = new JSeparator();
        campo_txt_fecha_hora1 = new JTextField();
        campo_txt_fecha_hora2 = new JTextField();
        btn_seleccionar1 = new JButton();
        btn_seleccionar2 = new JButton();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        nombre_curso.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        nombre_curso.setForeground(new java.awt.Color(255, 255, 255));
        nombre_curso.setText("YOGA");

        jSeparator1.setForeground(new java.awt.Color(255, 0, 0));

        campo_txt_fecha_hora1.setBackground(new java.awt.Color(51, 51, 51));
        campo_txt_fecha_hora1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        campo_txt_fecha_hora1.setForeground(new java.awt.Color(255, 255, 255));
        campo_txt_fecha_hora1.setHorizontalAlignment(JTextField.CENTER);
        campo_txt_fecha_hora1.setText("9 de septiembre  12:00 - 2:00 PM");

        campo_txt_fecha_hora2.setBackground(new java.awt.Color(51, 51, 51));
        campo_txt_fecha_hora2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        campo_txt_fecha_hora2.setForeground(new java.awt.Color(255, 255, 255));
        campo_txt_fecha_hora2.setHorizontalAlignment(JTextField.CENTER);
        campo_txt_fecha_hora2.setText("9 de septiembre  2:00 - 4:00 PM");
        campo_txt_fecha_hora2.addActionListener(new java.awt.event.ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evt evento que activa el método.
             */
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campo_txt_fecha_hora2ActionPerformed(evt);
            }
        });

        btn_seleccionar1.setBackground(new java.awt.Color(255, 0, 0));
        btn_seleccionar1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_seleccionar1.setForeground(new java.awt.Color(255, 255, 255));
        btn_seleccionar1.setText("SELECCIONAR");

        btn_seleccionar2.setBackground(new java.awt.Color(255, 0, 0));
        btn_seleccionar2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_seleccionar2.setForeground(new java.awt.Color(255, 255, 255));
        btn_seleccionar2.setText("SELECCIONAR");

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(300, 300, 300)
                        .addComponent(nombre_curso))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                            .addComponent(campo_txt_fecha_hora1, GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE)
                            .addComponent(campo_txt_fecha_hora2))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                            .addComponent(btn_seleccionar1, GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                            .addComponent(btn_seleccionar2, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(74, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nombre_curso)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, GroupLayout.PREFERRED_SIZE, 10, GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_seleccionar1, GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(campo_txt_fecha_hora1))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_seleccionar2, GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(campo_txt_fecha_hora2))
                .addContainerGap(129, Short.MAX_VALUE))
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

    /**
     * Atiende la acción del control fecha hora2.
     * @param evt evento que activa el método.
     */
    private void campo_txt_fecha_hora2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campo_txt_fecha_hora2ActionPerformed
    }//GEN-LAST:event_campo_txt_fecha_hora2ActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton btn_seleccionar1;
    private JButton btn_seleccionar2;
    private JTextField campo_txt_fecha_hora1;
    private JTextField campo_txt_fecha_hora2;
    private JPanel jPanel1;
    private JSeparator jSeparator1;
    private JLabel nombre_curso;
    // End of variables declaration//GEN-END:variables
}
