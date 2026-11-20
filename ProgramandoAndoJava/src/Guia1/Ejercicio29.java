package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio29 {
    public void ImprimirLetrasDeUnString() {
        String texto = JOptionPane.showInputDialog(null, "Ingrese un texto para imprimir letra por letra en un ciclo:");
        
        String resultado = "";

        for (int j = 0; j < texto.length(); j++) {
            char letra = texto.charAt(j);
            resultado += letra + "\n";
        }

        JOptionPane.showMessageDialog(null, resultado);
    }
}