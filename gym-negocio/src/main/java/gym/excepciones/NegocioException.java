/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gym.excepciones;

/**
 * Representa un error ocurrido durante una operación del sistema.
 *
 * @author PC GAMER MASTER RACE
 */
public class NegocioException extends Exception{

    /**
     * Crea una instancia de negocio exception.
     */
    public NegocioException() {
    }

    /**
     * Crea una instancia de negocio exception.
     * @param message valor de message que se utilizará en la operación.
     */
    public NegocioException(String message) {
        super(message);
    }

    /**
     * Crea una instancia de negocio exception.
     * @param message valor de message que se utilizará en la operación.
     * @param cause valor de cause que se utilizará en la operación.
     */
    public NegocioException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Crea una instancia de negocio exception.
     * @param cause valor de cause que se utilizará en la operación.
     */
    public NegocioException(Throwable cause) {
        super(cause);
    }

    /**
     * Crea una instancia de negocio exception.
     * @param message valor de message que se utilizará en la operación.
     * @param cause valor de cause que se utilizará en la operación.
     * @param enableSuppression valor de enable suppression que se utilizará en la operación.
     * @param writableStackTrace valor de writable stack trace que se utilizará en la operación.
     */
    public NegocioException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
    
    
    
}
