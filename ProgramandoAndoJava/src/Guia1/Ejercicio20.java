package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio20 {
    public void NumerosMultiplosTresCinco() {
        String acumulador = "";

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                acumulador += i + " ";
            }
        }

        JOptionPane.showMessageDialog(null, "numeros multiplos de 3 y 5 del 1 al 100: " + acumulador);
    }
}