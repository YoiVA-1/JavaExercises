package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio27 {
    public void MostraFiguraCuadrada() {
        String entrada = JOptionPane.showInputDialog(null, "Ingrese de cuanto va a ser el cuadrado:");
        int tamanoCuadrado = Integer.parseInt(entrada);

        String figura = "";

        for (int g = 1; g <= tamanoCuadrado; g++) {
            for (int z = 1; z <= tamanoCuadrado; z++) {
                figura += "*  ";
            }
            figura += "\n"; 
        }

        JOptionPane.showMessageDialog(null, figura);
    }
}
