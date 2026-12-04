package gym.cursos;

import javax.swing.BorderFactory;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gym.excepciones.NegocioException;
import gym.servicios.dto.CursoDTO;
import gym.servicios.dto.HorarioDTO;
import gym.servicios.interfaces.ICursoServicios;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.DateTimeException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.text.Normalizer;
import org.bson.types.ObjectId;

/**
 * Permite registrar un curso y configurar sus horarios.
 *
 * @author PC GAMER MASTER RACE
 */
public class pantalla_cursos_agregar extends JFrame {

    private final pantalla_cursos_principal pantallaAnterior;
    private final ICursoServicios cursoServicios;

    private final JTextField campoNombre = new JTextField();
    private final JTextField campoPrecio = new JTextField("150");
    private final JTextField campoCupo = new JTextField("20");
    private final JTextField campoFecha = new JTextField(LocalDate.now().plusDays(1).toString());
    private final JTextField campoHoraInicio = new JTextField("08:00");
    private final JTextField campoHoraFin = new JTextField("10:00");

    private final JComboBox<String> comboDisciplina = new JComboBox<>(new String[]{"Box", "Spinning", "Yoga", "Zumba"});
    private final JComboBox<String> comboDias = new JComboBox<>(new String[]{
        "Lunes a Viernes",
        "Lunes, Miércoles y Viernes",
        "Martes y Jueves",
        "Sábado y Domingo"
    });

    private String rutaImagen = "/gym/ventas/productos/accesorios.jpg";
    private JLabel etiquetaImagen;

    /**
     * Crea una instancia de pantalla cursos agregar.
     * @param pantallaAnterior valor de pantalla anterior que se utilizará en la operación.
     * @param cursoServicios valor de curso servicios que se utilizará en la operación.
     */
    public pantalla_cursos_agregar(pantalla_cursos_principal pantallaAnterior, ICursoServicios cursoServicios) {
        this.pantallaAnterior = pantallaAnterior;
        this.cursoServicios = cursoServicios;
        construirPantalla();
    }

    /**
     * Construye la interfaz y configura la pantalla.
     */
    private void construirPantalla() {
        setTitle("Agregar curso");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(760, 600);
        setLocationRelativeTo(pantallaAnterior);

        configurarSelectorDisciplina();

        JPanel fondo = new JPanel(new BorderLayout(16, 16));
        fondo.setBackground(new Color(16, 16, 16));
        fondo.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
        setContentPane(fondo);

        JLabel titulo = new JLabel("AGREGAR CURSO", JLabel.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        fondo.add(titulo, BorderLayout.NORTH);

        JPanel campos = new JPanel(new GridLayout(0, 2, 12, 12));
        campos.setOpaque(false);
        agregarCampo(campos, "Nombre del curso", campoNombre);
        agregarCampo(campos, "Disciplina (elige o escribe una nueva)", comboDisciplina);
        agregarCampo(campos, "Precio ($)", campoPrecio);
        agregarCampo(campos, "Cupo", campoCupo);
        agregarCampo(campos, "Días", comboDias);
        agregarCampo(campos, "Fecha inicial (AAAA-MM-DD)", campoFecha);
        agregarCampo(campos, "Hora de inicio (HH:mm)", campoHoraInicio);
        agregarCampo(campos, "Hora de fin (HH:mm)", campoHoraFin);

        JButton botonImagen = new JButton("Seleccionar imagen");
        etiquetaImagen = new JLabel("Imagen local del proyecto", JLabel.CENTER);
        etiquetaImagen.setForeground(Color.LIGHT_GRAY);
        botonImagen.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                seleccionarImagen();
            }
        });
        campos.add(botonImagen);
        campos.add(etiquetaImagen);
        fondo.add(campos, BorderLayout.CENTER);

        JPanel acciones = new JPanel();
        acciones.setOpaque(false);
        JButton botonAceptar = crearBoton("+ Aceptar");
        JButton botonVolver = crearBoton("Volver");
        botonAceptar.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                guardarCurso();
            }
        });
        botonVolver.addActionListener(new ActionListener() {
            /**
             * Procesa la acción realizada en el componente.
             * @param evento evento que activa el método.
             */
            @Override
            public void actionPerformed(ActionEvent evento) {
                pantalla_cursos_agregar.this.dispose();
                if (pantallaAnterior != null) {
                    pantallaAnterior.setVisible(true);
                }
            }
        });
        acciones.add(botonAceptar);
        acciones.add(botonVolver);
        fondo.add(acciones, BorderLayout.SOUTH);
    }

    /**
     * Configura selector disciplina.
     */
    private void configurarSelectorDisciplina() {
        comboDisciplina.setEditable(true);
        comboDisciplina.setBackground(new Color(40, 40, 40));
        comboDisciplina.setForeground(Color.WHITE);
        comboDisciplina.setSelectedItem("Box");

        Component editor = comboDisciplina.getEditor().getEditorComponent();
        if (editor instanceof JTextField) {
            editor.setBackground(new Color(40, 40, 40));
            editor.setForeground(Color.WHITE);
        }

        cargarDisciplinasGuardadas();
    }

    /**
     * Carga disciplinas guardadas.
     */
    private void cargarDisciplinasGuardadas() {
        try {
            List<CursoDTO> cursos = cursoServicios.consultarTodosLosCursos();
            if (cursos == null) {
                return;
            }
            for (CursoDTO curso : cursos) {
                if (curso != null && curso.getNombre() != null) {
                    agregarDisciplinaSiNoExiste(extraerDisciplina(curso.getNombre()));
                }
            }
        } catch (NegocioException evento) {
            mostrarError("No se pudieron cargar las disciplinas guardadas: " + evento.getMessage());
        }
    }

    /**
     * Obtiene la disciplina indicada antes del separador del curso.
     * @param nombreCurso valor de nombre curso que se utilizará en la operación.
     * @return texto resultante.
     */
    private String extraerDisciplina(String nombreCurso) {
        int separador = nombreCurso.indexOf(" - ");
        if (separador > 0) {
            return nombreCurso.substring(0, separador).trim();
        }
        return nombreCurso.trim();
    }

    /**
     * Agrega disciplina si no existe.
     * @param disciplina valor de disciplina que se utilizará en la operación.
     */
    private void agregarDisciplinaSiNoExiste(String disciplina) {
        if (disciplina == null || disciplina.trim().isEmpty()) {
            return;
        }
        String nombreNormalizado = normalizarTexto(disciplina);
        for (int indice = 0; indice < comboDisciplina.getItemCount(); indice++) {
            if (nombreNormalizado.equals(normalizarTexto(comboDisciplina.getItemAt(indice)))) {
                return;
            }
        }
        comboDisciplina.addItem(disciplina.trim());
    }

    /**
     * Obtiene disciplina.
     * @return texto resultante.
     */
    private String obtenerDisciplina() {
        Object valor = comboDisciplina.getEditor().getItem();
        if (valor == null) {
            return "";
        }
        String disciplina = valor.toString().trim().replaceAll("\\s+", " ");
        for (int indice = 0; indice < comboDisciplina.getItemCount(); indice++) {
            String opcion = comboDisciplina.getItemAt(indice);
            if (normalizarTexto(opcion).equals(normalizarTexto(disciplina))) {
                return opcion;
            }
        }
        return disciplina;
    }

    /**
     * Normaliza texto.
     * @param texto texto que se va a procesar.
     * @return texto resultante.
     */
    private String normalizarTexto(String texto) {
        if (texto == null) {
            return "";
        }
        String sinAcentos = Normalizer.normalize(
                texto.trim().replaceAll("\\s+", " "),
                Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sinAcentos.toLowerCase(Locale.ROOT);
    }

    /**
     * Agrega campo.
     * @param panel valor de panel que se utilizará en la operación.
     * @param texto texto que se va a procesar.
     * @param campo valor de campo que se utilizará en la operación.
     */
    private void agregarCampo(JPanel panel, String texto, Component campo) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setForeground(Color.WHITE);
        panel.add(etiqueta);
        if (campo instanceof JTextField) {
            campo.setBackground(new Color(40, 40, 40));
            campo.setForeground(Color.WHITE);
        }
        panel.add(campo);
    }

    /**
     * Crea boton.
     * @param texto texto que se va a procesar.
     * @return componente visual creado.
     */
    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(new Color(205, 0, 0));
        boton.setForeground(Color.WHITE);
        return boton;
    }

    /**
     * Selecciona imagen.
     */
    private void seleccionarImagen() {
        JFileChooser selector = new JFileChooser();
        selector.setFileFilter(new FileNameExtensionFilter("Imágenes (PNG, JPG, GIF)", "png", "jpg", "jpeg", "gif"));
        int resultado = selector.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            rutaImagen = selector.getSelectedFile().getAbsolutePath();
            etiquetaImagen.setText(selector.getSelectedFile().getName());
        }
    }

    /**
     * Guarda curso.
     */
    private void guardarCurso() {
        try {
            String nombre = campoNombre.getText().trim();
            if (nombre.isEmpty()) {
                throw new IllegalArgumentException("Escribe el nombre del curso.");
            }
            nombre = nombre.replaceAll("\\s+", " ");
            if (nombre.length() > 60) {
                throw new IllegalArgumentException("El nombre del curso no puede superar 60 caracteres.");
            }

            String disciplina = obtenerDisciplina();
            if (disciplina.isEmpty()) {
                throw new IllegalArgumentException("Selecciona o escribe una disciplina.");
            }
            if (disciplina.length() > 40) {
                throw new IllegalArgumentException("La disciplina no puede superar 40 caracteres.");
            }

            double precio = Double.parseDouble(campoPrecio.getText().trim());
            int cupo = Integer.parseInt(campoCupo.getText().trim());
            LocalDate fechaInicial = LocalDate.parse(campoFecha.getText().trim());
            LocalTime horaInicio = LocalTime.parse(campoHoraInicio.getText().trim());
            LocalTime horaFin = LocalTime.parse(campoHoraFin.getText().trim());

            validarDatos(precio, cupo, fechaInicial, horaInicio, horaFin);

            List<HorarioDTO> horarios = crearHorarios(fechaInicial, horaInicio, horaFin);
            if (horarios.isEmpty()) {
                throw new IllegalArgumentException("La fecha no coincide con los días seleccionados.");
            }

            CursoDTO curso = new CursoDTO(
                    new ObjectId().toHexString(),
                    disciplina + " - " + nombre,
                    precio,
                    cupo,
                    guardarImagenLocal(),
                    horarios);
            cursoServicios.registrarCurso(curso);
            agregarDisciplinaSiNoExiste(disciplina);

            JOptionPane.showMessageDialog(this, "Curso guardado correctamente.");
            if (pantallaAnterior != null) {
                pantallaAnterior.recargarCursos();
                pantallaAnterior.setVisible(true);
            }
            this.dispose();
        } catch (NumberFormatException evento) {
            mostrarError("Precio y cupo deben ser números válidos.");
        } catch (DateTimeException evento) {
            mostrarError("Usa una fecha AAAA-MM-DD y horas HH:mm.");
        } catch (IllegalArgumentException evento) {
            mostrarError(evento.getMessage());
        } catch (NegocioException evento) {
            mostrarError(evento.getMessage());
        }
    }

    /**
     * Valida datos.
     * @param precio valor de precio que se utilizará en la operación.
     * @param cupo valor de cupo que se utilizará en la operación.
     * @param fecha valor de fecha que se utilizará en la operación.
     * @param horaInicio valor de hora inicio que se utilizará en la operación.
     * @param horaFin valor de hora fin que se utilizará en la operación.
     */
    private void validarDatos(double precio, int cupo, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        if (precio <= 0 || cupo <= 0) {
            throw new IllegalArgumentException("Precio y cupo deben ser mayores que cero.");
        }
        if (!horaInicio.isBefore(horaFin)) {
            throw new IllegalArgumentException("La hora de inicio debe ser anterior a la hora final.");
        }
        if (fecha.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha debe ser hoy o posterior.");
        }
        if (fecha.equals(LocalDate.now()) && !horaInicio.isAfter(LocalTime.now())) {
            throw new IllegalArgumentException("La hora de inicio debe ser posterior a la hora actual.");
        }
    }


    /**
     * Crea horarios.
     * @param fechaInicial valor de fecha inicial que se utilizará en la operación.
     * @param horaInicio valor de hora inicio que se utilizará en la operación.
     * @param horaFin valor de hora fin que se utilizará en la operación.
     * @return lista con los resultados.
     */
    private List<HorarioDTO> crearHorarios(LocalDate fechaInicial, LocalTime horaInicio, LocalTime horaFin) {
        List<HorarioDTO> horarios = new ArrayList<>();
        String diasSeleccionados = (String) comboDias.getSelectedItem();

        for (int desplazamiento = 0; desplazamiento < 7; desplazamiento++) {
            LocalDate fecha = fechaInicial.plusDays(desplazamiento);
            int diaSemana = fecha.getDayOfWeek().getValue();
            if (coincideDia(diasSeleccionados, diaSemana)) {
                HorarioDTO horario = new HorarioDTO(
                        new ObjectId().toHexString(), fecha, horaInicio, horaFin);
                horarios.add(horario);
            }
        }
        return horarios;
    }

    /**
     * Comprueba dia.
     * @param seleccion valor de seleccion que se utilizará en la operación.
     * @param diaSemana valor de dia semana que se utilizará en la operación.
     * @return true si se cumple la condición; de lo contrario, false.
     */
    private boolean coincideDia(String seleccion, int diaSemana) {
        if ("Lunes a Viernes".equals(seleccion)) {
            return diaSemana <= 5;
        }
        if ("Lunes, Miércoles y Viernes".equals(seleccion)) {
            return diaSemana == 1 || diaSemana == 3 || diaSemana == 5;
        }
        if ("Martes y Jueves".equals(seleccion)) {
            return diaSemana == 2 || diaSemana == 4;
        }
        return "Sábado y Domingo".equals(seleccion) && diaSemana >= 6;
    }

    /**
     * Guarda imagen local.
     * @return texto resultante.
     */
    private String guardarImagenLocal() {
        if (rutaImagen.startsWith("/gym/")) {
            return rutaImagen;
        }

        try {
            Path origen = Path.of(rutaImagen);
            String nombreArchivo = origen.getFileName().toString();
            int puntoExtension = nombreArchivo.lastIndexOf('.');
            String extension = ".png";
            if (puntoExtension >= 0) {
                extension = nombreArchivo.substring(puntoExtension).toLowerCase(Locale.ROOT);
            }
            String nuevoNombre = "curso-" + new ObjectId().toHexString() + extension;
            Path destino = Path.of("gym-presentacion", "src", "main", "resources", "gym", "cursos", nuevoNombre);

            Files.createDirectories(destino.getParent());
            Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
            return "/gym/cursos/" + nuevoNombre;
        } catch (IOException | RuntimeException evento) {
            return rutaImagen;
        }
    }

    /**
     * Muestra error.
     * @param mensaje texto que se va a procesar.
     */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "No se guardó el curso", JOptionPane.WARNING_MESSAGE);
    }
}
