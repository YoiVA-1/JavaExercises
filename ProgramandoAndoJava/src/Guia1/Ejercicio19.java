package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio19 {

    public void NumerosMultiplosCien() {
        String acumulador = "";

        for (int i = 1; i <= 200; i++) {
            if (i % 10 == 0) {
                acumulador += i + " ";
            }
        }

        JOptionPane.showMessageDialog(null, "numeros multiplos de 10 del 1 al 200: " + acumulador);
    }
}