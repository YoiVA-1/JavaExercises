package Guia2;

import javax.swing.JOptionPane;

public class Ejercicio6 {
    public void Cancelacion() {
        try {
            String nombre = JOptionPane.showInputDialog("Escribe tu nombre:");

            if (nombre == null) {
                throw new NullPointerException("Cancelado"); // en caso de que el usuario haya cerrado la pestaña el try se detiene y se redirige al primer catch
            }

            if (nombre.isBlank()) {
                throw new IllegalArgumentException("Vacio"); // en caso de que el usuario deje vacio el texto el try se detiene y se redirige al segundo catch solo si no se cancelo o se cerro la ventana
            }

            JOptionPane.showMessageDialog(null, "Hola, " + nombre.trim().toUpperCase() + "!");
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(null,
                "Cancelaste la operacion. El nombre es requerido."); 
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null,
                "El nombre no puede estar vacio.");
        }
    }
}

