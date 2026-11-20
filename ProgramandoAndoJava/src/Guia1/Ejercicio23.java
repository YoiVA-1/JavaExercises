package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio23 {
    public void SumaDiezNumeros(){
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int acumulador = 0;

        for (int i = 0; i < 10; i++) {
            acumulador += numeros[i] ;
        }
        JOptionPane.showMessageDialog(null, "La suma de los numeros dentro del array: " + acumulador);
    }
}