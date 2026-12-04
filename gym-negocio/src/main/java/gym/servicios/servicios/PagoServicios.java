/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.servicios;

import gym.excepciones.NegocioException;
import gym.persistencia.entidades.Pago;
import gym.persistencia.excepciones.PersistenciaException;
import gym.persistencia.unitofwork.IUnitOfWork;
import gym.persistencia.unitofwork.IUnitOfWorkFactory;
import gym.persistencia.unitofwork.UnitOfWorkFactory;
import gym.servicios.dto.PagoDTO;
import gym.servicios.interfaces.IPagoServicios;
import gym.servicios.mappers.Mappers;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona las reglas de negocio de pago.
 *
 * @author PC GAMER MASTER RACE
 */
public class PagoServicios implements IPagoServicios {
    private final IUnitOfWorkFactory unidadDeTrabajoFactory;

    /**
     * Crea una instancia de pago servicios.
     */
    public PagoServicios() {
        this(UnitOfWorkFactory.obtenerInstancia());
    }

    /**
     * Crea una instancia de pago servicios.
     * @param unidadDeTrabajoFactory valor de unidad de trabajo factory que se utilizará en la operación.
     */
    public PagoServicios(IUnitOfWorkFactory unidadDeTrabajoFactory) {
        this.unidadDeTrabajoFactory = java.util.Objects.requireNonNull(unidadDeTrabajoFactory);
    }

    /**
     * Registra pago.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void registrarPago(PagoDTO pago) throws NegocioException {
        validarPago(pago);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            unitOfWork.pagoDAO().guardar(Mappers.convertirAEntidad(pago));
            unitOfWork.commit();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible registrar el pago.", e);
        }
    }

    /**
     * Actualiza pago.
     * @param pago valor de pago que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void actualizarPago(PagoDTO pago) throws NegocioException {
        validarPago(pago);
        validarId(pago.getIdPago());

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            if (unitOfWork.pagoDAO().obtenerPorId(pago.getIdPago()) == null) {
                throw new NegocioException("El pago no existe.");
            }

            unitOfWork.pagoDAO().actualizar(Mappers.convertirAEntidad(pago));
            unitOfWork.commit();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible actualizar el pago.", e);
        }
    }

    /**
     * Consulta pago.
     * @param id valor de id que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public PagoDTO consultarPago(String id) throws NegocioException {
        validarId(id);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Pago pago = unitOfWork.pagoDAO().obtenerPorId(id);

            if (pago == null) {
                throw new NegocioException("El pago no existe.");
            }

            PagoDTO resultado = Mappers.convertirADTO(pago);
            unitOfWork.commit();

            return resultado;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible consultar el pago.", e);
        }
    }

    /**
     * Consulta todos los pagos.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public List<PagoDTO> consultarTodosLosPagos() throws NegocioException {
        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            List<PagoDTO> resultado = new ArrayList<>();
            List<Pago> pagos = unitOfWork.pagoDAO().obtenerTodos();

            if (pagos != null) {
                for (Pago pago : pagos) {
                    if (pago != null) {
                        resultado.add(Mappers.convertirADTO(pago));
                    }
                }
            }

            unitOfWork.commit();
            return resultado;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible consultar los pagos.", e);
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

        if (pago.getMonto() < 0) {
            throw new NegocioException("El monto no puede ser negativo.");
        }

        if (pago.getFechaHora() == null) {
            throw new NegocioException("La fecha del pago es obligatoria.");
        }

        if (pago.getEstado() == null) {
            throw new NegocioException("El estado del pago es obligatorio.");
        }

        if (pago.getMetodoPago() == null || pago.getMetodoPago().getNombre() == null
                || pago.getMetodoPago().getNombre().isBlank()) {
            throw new NegocioException("El metodo de pago es obligatorio.");
        }
    }

    /**
     * Valida id.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarId(String id) throws NegocioException {
        if (id == null || id.isBlank()) {
            throw new NegocioException("El ID de pago es obligatorio.");
        }
    }
}
