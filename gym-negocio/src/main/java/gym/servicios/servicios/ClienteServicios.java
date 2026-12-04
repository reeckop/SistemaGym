/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.servicios;

import gym.excepciones.NegocioException;
import gym.persistencia.entidades.Cliente;
import gym.persistencia.entidades.CompraMembresia;
import gym.persistencia.entidades.Membresia;
import gym.persistencia.entidades.MetodoPago;
import gym.persistencia.entidades.Pago;
import gym.persistencia.enums.EstadoMembresia;
import gym.persistencia.enums.EstadoPago;
import gym.persistencia.excepciones.PersistenciaException;
import gym.persistencia.unitofwork.IUnitOfWork;
import gym.persistencia.unitofwork.IUnitOfWorkFactory;
import gym.persistencia.unitofwork.UnitOfWorkFactory;
import gym.servicios.dto.ClienteDTO;
import gym.servicios.mappers.Mappers;
import java.util.ArrayList;
import java.util.List;
import gym.servicios.interfaces.IClienteServicios;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.regex.Pattern;
import org.bson.types.ObjectId;

/**
 * Gestiona las reglas de negocio de cliente.
 *
 * @author PC GAMER MASTER RACE
 */
public class ClienteServicios implements IClienteServicios {
    private final IUnitOfWorkFactory unidadDeTrabajoFactory;

    /**
     * Crea una instancia de cliente servicios.
     */
    public ClienteServicios() {
        this(UnitOfWorkFactory.obtenerInstancia());
    }

    /**
     * Crea una instancia de cliente servicios.
     * @param unidadDeTrabajoFactory valor de unidad de trabajo factory que se utilizará en la operación.
     */
    public ClienteServicios(IUnitOfWorkFactory unidadDeTrabajoFactory) {
        this.unidadDeTrabajoFactory = java.util.Objects.requireNonNull(unidadDeTrabajoFactory);
    }

    /**
     * Registra cliente.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void registrarCliente(ClienteDTO cliente) throws NegocioException {
        validarCliente(cliente);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Cliente existente = unitOfWork.clienteDAO().obtenerPorId(cliente.getIdCliente());

            if (existente != null) {
                throw new NegocioException("El cliente ya está registrado.");
            }

            Membresia membresia = obtenerMembresia(unitOfWork, cliente.getIdMembresia());

            Cliente entidad = Mappers.convertirAEntidad(cliente, membresia);
            
            if (membresia != null) {
                entidad.setFechaInicioMembresia(java.time.LocalDate.now());
                entidad.setFechaFinMembresia(entidad.getFechaInicioMembresia().plusMonths(1));
            }

            unitOfWork.clienteDAO().guardar(entidad);

            unitOfWork.commit();

        } catch (NegocioException e) {
            unitOfWork.rollback();
            throw e;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("Error al registrar el cliente.", e);
        }
    }

    /**
     * Actualiza cliente.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void actualizarCliente(ClienteDTO cliente) throws NegocioException {
        validarCliente(cliente);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Cliente existente = unitOfWork.clienteDAO().obtenerPorId(cliente.getIdCliente());

            if (existente == null) {
                throw new NegocioException("El cliente no existe.");
            }

            Membresia membresia = obtenerMembresia(unitOfWork, cliente.getIdMembresia());

            Cliente entidad = Mappers.convertirAEntidad(cliente, membresia);

            String idMembresiaAnterior = existente.getMembresia() == null ? null : existente.getMembresia().getIdMembresia();

            String idMembresiaNueva = membresia == null ? null : membresia.getIdMembresia();

            if (Objects.equals(idMembresiaAnterior, idMembresiaNueva)) {
                entidad.setFechaInicioMembresia(existente.getFechaInicioMembresia());
                entidad.setFechaFinMembresia(existente.getFechaFinMembresia());
            } else if (membresia != null) {
                entidad.setFechaInicioMembresia(LocalDate.now());
                entidad.setFechaFinMembresia(entidad.getFechaInicioMembresia().plusMonths(1));
            } else {
                entidad.setFechaInicioMembresia(null);
                entidad.setFechaFinMembresia(null);
            }

            unitOfWork.clienteDAO().actualizar(entidad);

            unitOfWork.commit();

        } catch (NegocioException e) {
            unitOfWork.rollback();
            throw e;
        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("Error al actualizar el cliente.", e);
        }
    }

    /**
     * Confirma la compra de una membresía para el cliente indicado.
     * @param idCliente identificador de cliente.
     * @param idMembresia identificador de membresia.
     * @param idCompra identificador de compra.
     * @param monto valor de monto que se utilizará en la operación.
     * @param metodo valor de metodo que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void confirmarCompraMembresia(String idCliente, String idMembresia, String idCompra, double monto, String metodo)
            throws NegocioException {
        if (idCliente == null || !ObjectId.isValid(idCliente)
                || idMembresia == null || idMembresia.isBlank() || idCompra == null || idCompra.isBlank()
                || !Double.isFinite(monto) || monto <= 0 || metodo == null || metodo.isBlank()) {
            throw new NegocioException("Los datos de la compra de membresía no son válidos.");
        }

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();
        try {
            Membresia membresia = obtenerMembresia(unitOfWork, idMembresia);
            if (membresia.getEstado() != EstadoMembresia.ACTIVA || Double.compare(membresia.getPrecio(), monto) != 0) {
                throw new NegocioException("El plan o el precio cambió. Vuelve a seleccionar la membresía.");
            }
            LocalDateTime fecha = LocalDateTime.now();
            Pago pago = new Pago(null, monto, fecha, EstadoPago.COMPLETADO, new MetodoPago(null, metodo));
            var compra = new CompraMembresia(idCompra, membresia.getNombre(), pago);
            unitOfWork.clienteDAO().guardarCompraMembresia(idCliente, membresia, fecha.toLocalDate(), compra);
            unitOfWork.commit();
        } catch (NegocioException e) {
            unitOfWork.rollback();
            throw e;
        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible registrar la compra de membresía.", e);
        }
    }

    /**
     * Consulta cliente.
     * @param id valor de id que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public ClienteDTO consultarCliente(String id) throws NegocioException {

        if (id == null || id.isBlank()) {
            throw new NegocioException("El ID del cliente es obligatorio.");
        }

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Cliente cliente = unitOfWork.clienteDAO().obtenerPorId(id);

            if (cliente == null) {
                throw new NegocioException("No se encontro el cliente.");
            }

            ClienteDTO clienteDTO = Mappers.convertirADTO(cliente);

            unitOfWork.commit();

            return clienteDTO;

        } catch (NegocioException e) {
            unitOfWork.rollback();
            throw e;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("Error al consultar el cliente.", e);
        }
    }

    /**
     * Consulta todos los clientes.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public List<ClienteDTO> consultarTodosLosClientes() throws NegocioException {

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            List<Cliente> clientes = unitOfWork.clienteDAO().obtenerTodos();

            List<ClienteDTO> clientesDTO = new ArrayList<>();

            if (clientes != null) {
                for (Cliente cliente : clientes) {
                    if (cliente != null) {
                        clientesDTO.add(Mappers.convertirADTO(cliente));
                    }
                }
            }

            unitOfWork.commit();

            return clientesDTO;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("Error al consultar los clientes.", e);
        }
    }

    /**
     * Valida cliente.
     * @param cliente valor de cliente que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarCliente(ClienteDTO cliente) throws NegocioException {

        if (cliente == null) {
            throw new NegocioException("Los datos del cliente son obligatorios.");
        }

        if (cliente.getIdCliente() == null || cliente.getIdCliente().isBlank()) {
            throw new NegocioException("El ID del cliente es obligatorio.");
        }

        if (cliente.getNombre() == null || cliente.getNombre().isBlank()) {
            throw new NegocioException("El nombre del cliente es obligatorio.");
        }

        if (cliente.getApellido() == null || cliente.getApellido().isBlank()) {
            throw new NegocioException("El apellido del cliente es obligatorio.");
        }

        if (cliente.getTelefono() == null || !Pattern.matches("[0-9]{10}", cliente.getTelefono())) {
            throw new NegocioException("El teléfono debe contener 10 dígitos.");
        }
    }

    /**
     * Obtiene membresia.
     * @param unitOfWork valor de unit of work que se utilizará en la operación.
     * @param idMembresia identificador de membresia.
     * @return valor solicitado.
     * @throws PersistenciaException si ocurre un error durante la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private Membresia obtenerMembresia(IUnitOfWork unitOfWork, String idMembresia) throws PersistenciaException, NegocioException {
        if (idMembresia == null || idMembresia.isBlank()) {
            return null;
        }

        List<Membresia> membresias = unitOfWork.membresiaDAO().obtenerTodos();

        if (membresias != null) {
            for (Membresia membresia : membresias) {
                if (membresia != null && idMembresia.equals(membresia.getIdMembresia())) {
                    return membresia;
                }
            }
        }
        throw new NegocioException("No se encontro la membresia indicada.");
    }
}
