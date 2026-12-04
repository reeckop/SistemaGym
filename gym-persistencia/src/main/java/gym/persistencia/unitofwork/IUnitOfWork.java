/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gym.persistencia.unitofwork;

import gym.persistencia.interfaces.IAccesoDAO;
import gym.persistencia.interfaces.IBeneficioDAO;
import gym.persistencia.interfaces.IClienteDAO;
import gym.persistencia.interfaces.ICursoDAO;
import gym.persistencia.interfaces.IEmpleadoDAO;
import gym.persistencia.interfaces.IInscripcionDAO;
import gym.persistencia.interfaces.IMembresiaDAO;
import gym.persistencia.interfaces.IPagoDAO;
import gym.persistencia.interfaces.IProductoDAO;
import gym.persistencia.interfaces.IVentaDAO;

/**
 * Expone los DAO y el control transaccional de una unidad de trabajo.
 *
 * @author PC GAMER MASTER RACE
 */
public interface IUnitOfWork {
    /**
     * Devuelve el DAO de cliente asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IClienteDAO clienteDAO();

    /**
     * Devuelve el DAO de acceso asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IAccesoDAO accesoDAO();

    /**
     * Devuelve el DAO de curso asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    ICursoDAO cursoDAO();

    /**
     * Devuelve el DAO de inscripcion asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IInscripcionDAO inscripcionDAO();

    /**
     * Devuelve el DAO de membresia asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IMembresiaDAO membresiaDAO();

    /**
     * Devuelve el DAO de producto asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IProductoDAO productoDAO();

    /**
     * Devuelve el DAO de venta asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IVentaDAO ventaDAO();

    /**
     * Devuelve el DAO de pago asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IPagoDAO pagoDAO();

    /**
     * Devuelve el DAO de beneficio asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IBeneficioDAO beneficioDAO();
    
    /**
     * Devuelve el DAO de empleado asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    IEmpleadoDAO empleadoDAO();

    /**
     * Confirma la transacción y cierra la sesión de persistencia.
     */
    void commit();
    
    /**
     * Revierte la transacción y cierra la sesión de persistencia.
     */
    void rollback();

    /**
     * Indica que la confirmación asíncrona aún no está implementada.
     */
    void commitAsyc();
}
    
