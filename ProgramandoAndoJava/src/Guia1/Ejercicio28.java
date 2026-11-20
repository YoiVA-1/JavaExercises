package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio28 {
    public void MostrarRaizCubica() {
        String acumulador = "";
        int cubo = 0; 

        for (int i = 1; i < 21; i++) {
            cubo = (i * i * i);
            acumulador += i + "^" + "3" + " = " + cubo + "\n";
        }
        JOptionPane.showMessageDialog(null,"Raices cubicas del 1 al 20: \n" + acumulador);
    }
}
