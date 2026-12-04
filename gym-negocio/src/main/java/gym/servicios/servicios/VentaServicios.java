/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.servicios;

import gym.excepciones.NegocioException;
import gym.persistencia.entidades.Cliente;
import gym.persistencia.entidades.ClienteConComprasMembresia;
import gym.persistencia.entidades.CompraMembresia;
import gym.persistencia.entidades.DetalleVenta;
import gym.persistencia.entidades.Pago;
import gym.persistencia.entidades.Producto;
import gym.persistencia.entidades.Venta;
import gym.persistencia.excepciones.PersistenciaException;
import gym.persistencia.unitofwork.IUnitOfWork;
import gym.persistencia.unitofwork.IUnitOfWorkFactory;
import gym.persistencia.unitofwork.UnitOfWorkFactory;
import gym.servicios.dto.PagoDTO;
import gym.servicios.dto.DetalleVentaDTO;
import gym.servicios.dto.VentaDTO;
import gym.servicios.interfaces.IVentaServicios;
import gym.servicios.mappers.Mappers;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 * Gestiona las reglas de negocio de venta.
 *
 * @author PC GAMER MASTER RACE
 */
public class VentaServicios implements IVentaServicios {
    private final IUnitOfWorkFactory unidadDeTrabajoFactory;

    /**
     * Crea una instancia de venta servicios.
     */
    public VentaServicios() {
        this(UnitOfWorkFactory.obtenerInstancia());
    }

    /**
     * Crea una instancia de venta servicios.
     * @param unidadDeTrabajoFactory valor de unidad de trabajo factory que se utilizará en la operación.
     */
    public VentaServicios(IUnitOfWorkFactory unidadDeTrabajoFactory) {
        this.unidadDeTrabajoFactory = java.util.Objects.requireNonNull(unidadDeTrabajoFactory);
    }

    /**
     * Procesa venta.
     * @param idCliente identificador de cliente.
     * @param detalles valor de detalles que se utilizará en la operación.
     * @param pago valor de pago que se utilizará en la operación.
     * @return texto resultante.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public String procesarVenta(String idCliente, List<DetalleVentaDTO> detalles, PagoDTO pago) throws NegocioException {
        if (idCliente != null && !idCliente.isBlank() && !ObjectId.isValid(idCliente)) {
            throw new NegocioException("El identificador del cliente no es válido.");
        }
        if (detalles == null || detalles.isEmpty()) {
            throw new NegocioException("Agrega al menos un producto al carrito.");
        }
        validarPago(pago);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();
        try {
            Cliente cliente = null;
            if (idCliente != null && !idCliente.isBlank()) {
                cliente = unitOfWork.clienteDAO().obtenerPorId(idCliente);
                if (cliente == null) throw new NegocioException("No se encontró el cliente indicado.");
            }

            String idVenta = new ObjectId().toHexString();
            Venta venta = new Venta(idVenta, cliente);
            List<DetalleVenta> detallesEntidad = new ArrayList<>();
            double subtotal = 0;
            for (DetalleVentaDTO detalleDTO : detalles) {
                if (detalleDTO == null || detalleDTO.getProducto() == null
                        || detalleDTO.getProducto().getIdProducto() == null
                        || detalleDTO.getCantidad() <= 0) {
                    throw new NegocioException("Hay un producto o una cantidad no válida en el carrito.");
                }
                Producto producto = unitOfWork.productoDAO().obtenerPorId(detalleDTO.getProducto().getIdProducto());
                if (producto == null) throw new NegocioException("Uno de los productos ya no está disponible.");
                if (producto.getStock() < detalleDTO.getCantidad()) {
                    throw new NegocioException("Stock insuficiente para " + producto.getNombre() + ".");
                }
                double precioUnitario = producto.getPrecio();
                double importe = precioUnitario * detalleDTO.getCantidad();
                detallesEntidad.add(new DetalleVenta(producto, detalleDTO.getCantidad(), precioUnitario, importe));
                subtotal += importe;
                producto.setStock(producto.getStock() - detalleDTO.getCantidad());
                unitOfWork.productoDAO().actualizar(producto);
            }

            venta.setDetalles(detallesEntidad);
            venta.setSubtotal(subtotal);
            venta.setDescuento(0);
            venta.setTotal(subtotal);
            if (pago.getMonto() < subtotal) {
                throw new NegocioException("El monto del pago es insuficiente.");
            }
            venta.setPago(Mappers.convertirAEntidad(pago));
            unitOfWork.ventaDAO().guardar(venta);
            unitOfWork.commit();
            return idVenta;
        } catch (NegocioException e) {
            unitOfWork.rollback();
            throw e;
        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible procesar la venta.", e);
        }
    }

    /**
     * Agrega producto.
     * @param idVenta identificador de venta.
     * @param idProducto identificador de producto.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void agregarProducto(String idVenta, String idProducto, int cantidad) throws NegocioException {
        validarId(idVenta);
        validarIdProducto(idProducto);
        validarCantidad(cantidad);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Venta venta = obtenerVenta(unitOfWork, idVenta);
            Producto producto = unitOfWork.productoDAO().obtenerPorId(idProducto);

            if (producto == null) {
                throw new NegocioException("El producto no existe.");
            }

            if (producto.getStock() < cantidad) {
                throw new NegocioException("No hay suficiente stock del producto.");
            }

            double subtotal = producto.getPrecio() * cantidad;

            DetalleVenta detalle = new DetalleVenta(producto, cantidad, producto.getPrecio(), subtotal);

            if (venta.getDetalles() == null) {
                venta.setDetalles(new ArrayList<>());
            }

            venta.getDetalles().add(detalle);

            calcularImportes(venta);

            unitOfWork.ventaDAO().actualizarVenta(venta);
            unitOfWork.commit();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible agregar el producto a la venta.", e);
        }
    }

    /**
     * Calcula total.
     * @param idVenta identificador de venta.
     * @return valor calculado.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public double calcularTotal(String idVenta) throws NegocioException {
        validarId(idVenta);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Venta venta = obtenerVenta(unitOfWork, idVenta);

            calcularImportes(venta);

            unitOfWork.ventaDAO().actualizarVenta(venta);
            unitOfWork.commit();

            return venta.getTotal();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible calcular el total de la venta.", e);
        }
    }

    /**
     * Calcula el descuento aplicable a la venta del cliente.
     * @param idVenta identificador de venta.
     * @param idCliente identificador de cliente.
     * @return valor calculado.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public double aplicarDescuento(String idVenta, String idCliente) throws NegocioException {
        validarId(idVenta);
        validarIdCliente(idCliente);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Venta venta = obtenerVenta(unitOfWork, idVenta);
            Cliente cliente = unitOfWork.clienteDAO().obtenerPorId(idCliente);

            if (cliente == null) {
                throw new NegocioException("El cliente no existe.");
            }

            calcularImportes(venta);

            unitOfWork.ventaDAO().actualizarVenta(venta);
            unitOfWork.commit();

            return venta.getDescuento();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible aplicar el descuento.", e);
        }
    }

    /**
     * Confirma la venta y actualiza su estado.
     * @param idVenta identificador de venta.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void confirmarVenta(String idVenta) throws NegocioException {
        validarId(idVenta);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Venta venta = obtenerVenta(unitOfWork, idVenta);

            if (venta.getDetalles() == null || venta.getDetalles().isEmpty()) {
                throw new NegocioException("La venta debe contener al menos un producto.");
            }

            calcularImportes(venta);

            for (DetalleVenta detalle : venta.getDetalles()) {
                Producto producto = detalle.getProducto();

                if (producto.getStock() < detalle.getCantidad()) {
                    throw new NegocioException("No hay suficiente stock del producto: " + producto.getNombre());
                }

                producto.setStock(producto.getStock() - detalle.getCantidad());

                unitOfWork.productoDAO().actualizar(producto);
            }

            unitOfWork.ventaDAO().actualizarVenta(venta);
            unitOfWork.commit();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible confirmar la venta.", e);
        }
    }

    /**
     * Registra pago.
     * @param idVenta identificador de venta.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void registrarPago(String idVenta, PagoDTO pago) throws NegocioException {
        validarId(idVenta);
        validarPago(pago);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Venta venta = obtenerVenta(unitOfWork, idVenta);

            if (pago.getMonto() < venta.getTotal()) {
                throw new NegocioException("El monto del pago es insuficiente.");
            }

            Pago pagoEntidad = Mappers.convertirAEntidad(pago);

            venta.setPago(pagoEntidad);

            unitOfWork.ventaDAO().actualizarVenta(venta);
            unitOfWork.commit();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible registrar el pago.", e);
        }
    }

    /**
     * Consulta ventas.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public List<VentaDTO> consultarVentas() throws NegocioException {
        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            List<VentaDTO> ventasDTO = new ArrayList<>();
            List<Venta> ventas = unitOfWork.ventaDAO().obtenerTodas();

            if (ventas != null) {
                for (Venta venta : ventas) {
                    if (venta != null) {
                        ventasDTO.add(Mappers.convertirADTO(venta));
                    }
                }
            }

            for (ClienteConComprasMembresia cliente : unitOfWork.clienteDAO().obtenerClientesConComprasMembresia()) {
                for (CompraMembresia compra : cliente.getComprasMembresia()) {
                    if (compra != null && compra.getPago() != null) {
                        ventasDTO.add(Mappers.convertirADTO(compra, cliente));
                    }
                }
            }
            unitOfWork.commit();
            return ventasDTO;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible consultar las ventas.", e);
        }
    }

    /**
     * Calcula importes.
     * @param venta valor de venta que se utilizará en la operación.
     */
    private void calcularImportes(Venta venta) {
        double subtotal = 0;

        if (venta.getDetalles() != null) {
            for (DetalleVenta detalle : venta.getDetalles()) {
                subtotal += detalle.getSubtotal();
            }
        }

        venta.setSubtotal(subtotal);
        venta.setTotal(subtotal - venta.getDescuento());
    }

    /**
     * Obtiene venta.
     * @param unitOfWork valor de unit of work que se utilizará en la operación.
     * @param idVenta identificador de venta.
     * @return valor solicitado.
     * @throws NegocioException si ocurre un error durante la operación.
     * @throws PersistenciaException si ocurre un error durante la operación.
     */
    private Venta obtenerVenta(IUnitOfWork unitOfWork, String idVenta) throws NegocioException, PersistenciaException {
        validarId(idVenta);

        Venta venta = unitOfWork.ventaDAO().obtenerPorId(idVenta);

        if (venta == null) {
            throw new NegocioException("La venta no existe.");
        }

        return venta;
    }

    /**
     * Valida id.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarId(String id) throws NegocioException {
        if (id == null || id.isBlank()) {
            throw new NegocioException("El ID de la venta es obligatorio.");
        }
    }

    /**
     * Valida id producto.
     * @param idProducto identificador de producto.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarIdProducto(String idProducto) throws NegocioException {
        if (idProducto == null || idProducto.isBlank()) {
            throw new NegocioException("El ID del producto es obligatorio.");
        }
    }

    /**
     * Valida id cliente.
     * @param idCliente identificador de cliente.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarIdCliente(String idCliente) throws NegocioException {
        if (idCliente == null || idCliente.isBlank()) {
            throw new NegocioException("El ID del cliente es obligatorio.");
        }
    }

    /**
     * Valida cantidad.
     * @param cantidad valor de cantidad que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarCantidad(int cantidad) throws NegocioException {
        if (cantidad <= 0) {
            throw new NegocioException("La cantidad debe ser mayor a cero.");
        }
    }

    /**
     * Valida pago.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarPago(PagoDTO pago) throws NegocioException {
        if (pago == null) {
            throw new NegocioException("Los datos del pago son obligatorios.");
        }

        if (pago.getMonto() <= 0) {
            throw new NegocioException("El monto del pago debe ser mayor a cero.");
        }

        if (pago.getFechaHora() == null) {
            throw new NegocioException("La fecha y hora del pago son obligatorias.");
        }

        if (pago.getEstado() == null) {
            throw new NegocioException("El estado del pago es obligatorio.");
        }

        if (pago.getMetodoPago() == null) {
            throw new NegocioException("El método de pago es obligatorio.");
        }
    }
}
