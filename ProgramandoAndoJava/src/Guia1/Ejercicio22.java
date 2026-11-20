package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio22 {
    public void DiezNumeros(){
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        String acumulador = "";

        for (int i = 0; i < 10; i++) {
            acumulador += "\n" + numeros[i] ;
        }
        JOptionPane.showMessageDialog(null, "numeros dentro del array: " + acumulador);
    }
}
