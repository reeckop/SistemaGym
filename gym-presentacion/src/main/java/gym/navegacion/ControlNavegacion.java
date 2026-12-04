package gym.navegacion;

import gym.cursos.pantalla_cursos_agregar;
import gym.cursos.pantalla_cursos_individual;
import gym.cursos.pantalla_cursos_principal;
import gym.excepciones.NegocioException;
import gym.servicios.dto.ClienteDTO;
import gym.servicios.dto.CursoDTO;
import gym.servicios.dto.DetalleVentaDTO;
import gym.servicios.dto.HorarioDTO;
import gym.servicios.dto.InscripcionDTO;
import gym.servicios.dto.PagoDTO;
import gym.servicios.dto.ProductoDTO;
import gym.servicios.interfaces.IClienteServicios;
import gym.servicios.interfaces.ICursoServicios;
import gym.servicios.interfaces.IInscripcionServicios;
import gym.servicios.interfaces.IProductoServicios;
import gym.servicios.interfaces.IVentaServicios;
import gym.ventas.CarritoVentas;
import gym.ventas.pantalla_metodos_pago;
import gym.ventas.pantalla_ventas_accesorios;
import gym.ventas.pantalla_ventas_carrito;
import gym.ventas.pantalla_ventas_principal;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Coordina la navegación y las operaciones de cursos y ventas.
 */
public class ControlNavegacion {

    private final ICursoServicios cursoServicios;
    private final IInscripcionServicios inscripcionServicios;
    private final IClienteServicios clienteServicios;
    private final IProductoServicios productoServicios;
    private final IVentaServicios ventaServicios;

    /**
     * Recibe los servicios que usan los flujos de cursos y ventas.
     * @param cursoServicios servicio de cursos
     * @param inscripcionServicios servicio de inscripciones
     * @param clienteServicios servicio de clientes
     * @param productoServicios servicio de productos
     * @param ventaServicios servicio de ventas
     */
    public ControlNavegacion(ICursoServicios cursoServicios, IInscripcionServicios inscripcionServicios, IClienteServicios clienteServicios, IProductoServicios productoServicios, IVentaServicios ventaServicios) {
        this.cursoServicios = cursoServicios;
        this.inscripcionServicios = inscripcionServicios;
        this.clienteServicios = clienteServicios;
        this.productoServicios = productoServicios;
        this.ventaServicios = ventaServicios;
    }

    /**
     * Consulta los cursos registrados.
     * @return cursos registrados
     * @throws NegocioException si ocurre un error al consultar
     */
    public List<CursoDTO> cargarCursos() throws NegocioException {
        return cursoServicios.consultarTodosLosCursos();
    }

    /**
     * Guarda un curso.
     * @param curso curso que se guardará
     * @throws NegocioException si ocurre un error al guardar
     */
    public void registrarCurso(CursoDTO curso) throws NegocioException {
        cursoServicios.registrarCurso(curso);
    }

    /**
     * Consulta los clientes registrados.
     * @return clientes registrados
     * @throws NegocioException si ocurre un error al consultar
     */
    public List<ClienteDTO> cargarClientes() throws NegocioException {
        return clienteServicios.consultarTodosLosClientes();
    }

    /**
     * Registra una inscripción a un curso.
     * @param inscripcion inscripción que se guardará
     * @throws NegocioException si ocurre un error al guardar
     */
    public void inscribirCliente(InscripcionDTO inscripcion) throws NegocioException {
        inscripcionServicios.registrarInscripcion(inscripcion);
    }

    /**
     * Consulta los productos disponibles.
     * @return productos registrados
     * @throws NegocioException si ocurre un error al consultar
     */
    public List<ProductoDTO> cargarProductos() throws NegocioException {
        return productoServicios.consultarTodosLosProductos();
    }

    /**
     * Registra una venta.
     * @param idCliente cliente asociado o null
     * @param detalles productos y cantidades de la venta
     * @param pago datos del pago
     * @throws NegocioException si ocurre un error al registrar
     */
    public void procesarVenta(String idCliente, List<DetalleVentaDTO> detalles,
            PagoDTO pago) throws NegocioException {
        ventaServicios.procesarVenta(idCliente, detalles, pago);
    }

    /**
     * Abre la pantalla principal de cursos.
     * @param anterior pantalla que se mostrará al volver
     */
    public void abrirCursos(JFrame anterior) {
        abrir(anterior, new pantalla_cursos_principal(anterior, this));
    }

    /**
     * Abre el formulario para registrar un curso.
     * @param anterior pantalla de cursos
     */
    public void abrirFormularioCurso(pantalla_cursos_principal anterior) {
        abrir(anterior, new pantalla_cursos_agregar(anterior, this));
    }

    /**
     * Abre la pantalla para inscribir un cliente.
     * @param anterior pantalla de cursos
     * @param curso curso seleccionado
     * @param horario horario seleccionado
     */
    public void abrirInscripcion(JFrame anterior, CursoDTO curso, HorarioDTO horario) {
        abrir(anterior, new pantalla_cursos_individual(anterior, curso, horario, this));
    }

    /**
     * Abre la pantalla principal de ventas.
     * @param anterior pantalla que se mostrará al volver
     */
    public void abrirVentas(JFrame anterior) {
        abrir(anterior, new pantalla_ventas_principal(anterior, this));
    }

    /**
     * Abre el catálogo de una categoría.
     * @param anterior pantalla principal de ventas
     * @param categoria categoría seleccionada
     * @param carrito carrito actual
     */
    public void abrirProductos(pantalla_ventas_principal anterior,
            String categoria, CarritoVentas carrito) {
        abrir(anterior, new pantalla_ventas_accesorios(anterior, categoria, this, carrito));
    }

    /**
     * Abre el carrito de compra.
     * @param anterior pantalla de ventas
     * @param carrito carrito actual
     */
    public void abrirCarrito(pantalla_ventas_principal anterior, CarritoVentas carrito) {
        abrir(anterior, new pantalla_ventas_carrito(anterior, carrito, this));
    }

    /**
     * Abre la selección del método de pago.
     * @param anterior pantalla del carrito
     * @param principal pantalla principal de ventas
     * @param carrito carrito actual
     * @param idCliente cliente asociado o null
     */
    public void abrirPago(pantalla_ventas_carrito anterior, pantalla_ventas_principal principal, CarritoVentas carrito, String idCliente) {
        abrir(anterior, new pantalla_metodos_pago(anterior, principal, this, carrito, idCliente));
    }

    /**
     * Cierra el flujo de pago y vuelve al menú principal.
     * @param pago ventana del método de pago
     * @param carrito ventana del carrito
     * @param ventas ventana principal de ventas
     * @param principal menú principal
     */
    public void finalizarVenta(JFrame pago, JFrame carrito, JFrame ventas, JFrame principal) {
        pago.dispose();
        carrito.dispose();
        ventas.dispose();
        if (principal != null) {
            principal.setVisible(true);
        }
    }

    /**
     * Cierra la ventana actual y vuelve a la anterior.
     * @param actual ventana que se cierra
     * @param anterior ventana que se vuelve a mostrar
     */
    public void regresar(JFrame actual, JFrame anterior) {
        actual.dispose();
        if (anterior != null) {
            anterior.setVisible(true);
        }
    }

    /**
     * Muestra una ventana nueva y oculta la anterior.
     * @param anterior ventana actual
     * @param nueva ventana que se abrirá
     */
    private void abrir(JFrame anterior, JFrame nueva) {
        nueva.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        nueva.setLocationRelativeTo(anterior);
        nueva.addWindowListener(new WindowAdapter() {
            /**
             * Vuelve a mostrar la pantalla anterior al cerrar la actual.
             * @param evento cierre de ventana
             */
            @Override
            public void windowClosing(WindowEvent evento) {
                if (anterior != null) {
                    anterior.setVisible(true);
                }
            }
        });
        if (anterior != null) {
            anterior.setVisible(false);
        }
        nueva.setVisible(true);
    }
}
