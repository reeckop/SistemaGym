/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.persistencia.unitofwork;

import com.mongodb.MongoException;
import com.mongodb.client.ClientSession;
import gym.persistencia.dao.AccesoDAO;
import gym.persistencia.dao.BaseDAO;
import gym.persistencia.dao.BeneficioDAO;
import gym.persistencia.dao.ClienteDAO;
import gym.persistencia.dao.CursoDAO;
import gym.persistencia.dao.EmpleadoDAO;
import gym.persistencia.dao.InscripcionDAO;
import gym.persistencia.dao.MembresiaDAO;
import gym.persistencia.dao.PagoDAO;
import gym.persistencia.dao.ProductosDAO;
import gym.persistencia.dao.VentasDAO;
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
 * Agrupa los DAO y la sesión de MongoDB de una operación.
 *
 * @author PC GAMER MASTER RACE
 */
public class UnitOfWork implements IUnitOfWork {

    private final ClientSession sesion;

    private final IClienteDAO clienteDAO;
    private final IAccesoDAO accesoDAO;
    private final ICursoDAO cursoDAO;
    private final IInscripcionDAO inscripcionDAO;
    private final IMembresiaDAO membresiaDAO;
    private final IProductoDAO productoDAO;
    private final IVentaDAO ventaDAO;
    private final IPagoDAO pagoDAO;
    private final IBeneficioDAO beneficioDAO;
    private final IEmpleadoDAO empleadoDAO;

    /**
     * Crea una instancia de unit of work.
     */
    public UnitOfWork() {
        sesion = BaseDAO.iniciarSesion();

        clienteDAO = new ClienteDAO(sesion);
        accesoDAO = new AccesoDAO(sesion);
        cursoDAO = new CursoDAO(sesion);
        inscripcionDAO = new InscripcionDAO(sesion);
        membresiaDAO = new MembresiaDAO(sesion);
        productoDAO = new ProductosDAO(sesion);
        ventaDAO = new VentasDAO(sesion);
        pagoDAO = new PagoDAO(sesion);
        beneficioDAO = new BeneficioDAO(sesion);
        empleadoDAO = new EmpleadoDAO(sesion);
    }

    /**
     * Devuelve el DAO de cliente asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IClienteDAO clienteDAO() {
        return clienteDAO;
    }

    /**
     * Devuelve el DAO de acceso asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IAccesoDAO accesoDAO() {
        return accesoDAO;
    }

    /**
     * Devuelve el DAO de curso asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public ICursoDAO cursoDAO() {
        return cursoDAO;
    }

    /**
     * Devuelve el DAO de inscripcion asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IInscripcionDAO inscripcionDAO() {
        return inscripcionDAO;
    }

    /**
     * Devuelve el DAO de membresia asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IMembresiaDAO membresiaDAO() {
        return membresiaDAO;
    }

    /**
     * Devuelve el DAO de producto asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IProductoDAO productoDAO() {
        return productoDAO;
    }

    /**
     * Devuelve el DAO de venta asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IVentaDAO ventaDAO() {
        return ventaDAO;
    }

    /**
     * Devuelve el DAO de pago asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IPagoDAO pagoDAO() {
        return pagoDAO;
    }

    /**
     * Devuelve el DAO de beneficio asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IBeneficioDAO beneficioDAO() {
        return beneficioDAO;
    }
    
    /**
     * Devuelve el DAO de empleado asociado a la unidad de trabajo.
     * @return resultado de la operación.
     */
    @Override
    public IEmpleadoDAO empleadoDAO() {
        return empleadoDAO;
    }

    /**
     * Confirma la transacción y cierra la sesión de persistencia.
     */
    @Override
    public void commit() {
        try {
            if (sesion.hasActiveTransaction()) {
                sesion.commitTransaction();
            }
        } finally {
            sesion.close();
        }
    }

    /**
     * Revierte la transacción y cierra la sesión de persistencia.
     */
    @Override
    public void rollback() {
        try {
            if (sesion.hasActiveTransaction()) {
                sesion.abortTransaction();
            }
        } finally {
            sesion.close();
        }
    }

    /**
     * Indica que la confirmación asíncrona aún no está implementada.
     */
    @Override
    public void commitAsyc() {
        throw new UnsupportedOperationException("Operacion no implementada");
    }

    
}
