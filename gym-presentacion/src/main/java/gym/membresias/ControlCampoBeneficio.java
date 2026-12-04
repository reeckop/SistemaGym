package gym.membresias;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JCheckBox;
import javax.swing.JTextField;
/**
 * Valida los campos utilizados para capturar beneficios.
 *
 * @author drago
 */
final class ControlCampoBeneficio implements ItemListener {

    private final JCheckBox casilla;
    private final JTextField campo;

    /**
     * Crea una instancia de control campo beneficio.
     * @param casilla valor de casilla que se utilizará en la operación.
     * @param campo valor de campo que se utilizará en la operación.
     */
    ControlCampoBeneficio(JCheckBox casilla, JTextField campo) {
        this.casilla = casilla;
        this.campo = campo;
    }

    /**
     * Actualiza el componente cuando cambia su selección.
     * @param evento evento que activa el método.
     */
    @Override
    public void itemStateChanged(ItemEvent evento) {
        campo.setEnabled(casilla.isSelected());
    }
}
