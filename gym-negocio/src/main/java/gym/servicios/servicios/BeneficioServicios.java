/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.servicios.servicios;

import gym.excepciones.NegocioException;
import gym.persistencia.entidades.Beneficio;
import gym.persistencia.excepciones.PersistenciaException;
import gym.persistencia.unitofwork.IUnitOfWork;
import gym.persistencia.unitofwork.IUnitOfWorkFactory;
import gym.persistencia.unitofwork.UnitOfWorkFactory;
import gym.servicios.dto.BeneficioDTO;
import gym.servicios.interfaces.IBeneficioServicios;
import gym.servicios.mappers.Mappers;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona las reglas de negocio de beneficio.
 *
 * @author PC GAMER MASTER RACE
 */
public class BeneficioServicios implements IBeneficioServicios {
    private final IUnitOfWorkFactory unidadDeTrabajoFactory;

    /**
     * Crea una instancia de beneficio servicios.
     */
    public BeneficioServicios() {
        this(UnitOfWorkFactory.obtenerInstancia());
    }

    /**
     * Crea una instancia de beneficio servicios.
     * @param unidadDeTrabajoFactory valor de unidad de trabajo factory que se utilizará en la operación.
     */
    public BeneficioServicios(IUnitOfWorkFactory unidadDeTrabajoFactory) {
        this.unidadDeTrabajoFactory = java.util.Objects.requireNonNull(unidadDeTrabajoFactory);
    }

    /**
     * Registra beneficio.
     * @param beneficio valor de beneficio que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void registrarBeneficio(BeneficioDTO beneficio) throws NegocioException {
        validarBeneficio(beneficio);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            unitOfWork.beneficioDAO().guardar(Mappers.convertirAEntidad(beneficio));
            unitOfWork.commit();
        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible registrar el beneficio.", e);
        }
    }

    /**
     * Actualiza beneficio.
     * @param beneficio valor de beneficio que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void actualizarBeneficio(BeneficioDTO beneficio) throws NegocioException {
        validarBeneficio(beneficio);
        validarId(beneficio.getIdBeneficio());

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            if (unitOfWork.beneficioDAO().obtenerPorId(beneficio.getIdBeneficio()) == null) {
                throw new NegocioException("El beneficio no existe.");
            }

            unitOfWork.beneficioDAO().actualizar(Mappers.convertirAEntidad(beneficio));
            unitOfWork.commit();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible actualizar el beneficio.", e);
        }
    }

    /**
     * Elimina beneficio.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public void eliminarBeneficio(String id) throws NegocioException {
        validarId(id);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            if (unitOfWork.beneficioDAO().obtenerPorId(id) == null) {
                throw new NegocioException("El beneficio no existe.");
            }

            unitOfWork.beneficioDAO().eliminar(id);
            unitOfWork.commit();

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible eliminar el beneficio.", e);
        }
    }

    /**
     * Consulta beneficio.
     * @param id valor de id que se utilizará en la operación.
     * @return objeto con los datos obtenidos.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public BeneficioDTO consultarBeneficio(String id) throws NegocioException {
        validarId(id);

        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            Beneficio beneficio = unitOfWork.beneficioDAO().obtenerPorId(id);

            if (beneficio == null) {
                throw new NegocioException("El beneficio no existe.");
            }

            BeneficioDTO resultado = Mappers.convertirADTO(beneficio);
            unitOfWork.commit();

            return resultado;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible consultar el beneficio.", e);
        }
    }

    /**
     * Consulta todos los beneficios.
     * @return lista con los resultados.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    @Override
    public List<BeneficioDTO> consultarTodosLosBeneficios() throws NegocioException {
        IUnitOfWork unitOfWork = unidadDeTrabajoFactory.crear();

        try {
            List<BeneficioDTO> resultado = new ArrayList<>();
            List<Beneficio> beneficios = unitOfWork.beneficioDAO().obtenerTodos();

            if (beneficios != null) {
                for (Beneficio beneficio : beneficios) {
                    if (beneficio != null) {
                        resultado.add(Mappers.convertirADTO(beneficio));
                    }
                }
            }

            unitOfWork.commit();
            return resultado;

        } catch (PersistenciaException e) {
            unitOfWork.rollback();
            throw new NegocioException("No fue posible consultar los beneficios.", e);
        }
    }

    /**
     * Valida beneficio.
     * @param beneficio valor de beneficio que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarBeneficio(BeneficioDTO beneficio) throws NegocioException {
        if (beneficio == null) {
            throw new NegocioException("Los datos del beneficio son obligatorios.");
        }

        if (beneficio.getNombre() == null || beneficio.getNombre().isBlank()) {
            throw new NegocioException("El nombre del beneficio es obligatorio.");
        }

        if (beneficio.getValor() < 0) {
            throw new NegocioException("El valor no puede ser negativo.");
        }

        if (beneficio.getUnidad() == null || beneficio.getUnidad().isBlank()) {
            throw new NegocioException("La unidad del beneficio es obligatoria.");
        }
    }

    /**
     * Valida id.
     * @param id valor de id que se utilizará en la operación.
     * @throws NegocioException si ocurre un error durante la operación.
     */
    private void validarId(String id) throws NegocioException {
        if (id == null || id.isBlank()) {
            throw new NegocioException("El ID de beneficio es obligatorio.");
        }
    }
}
