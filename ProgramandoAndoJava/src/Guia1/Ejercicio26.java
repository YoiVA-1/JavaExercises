package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio26 {

    public void BuscarNumero() {
        int[] numeros = {7, 5, 3, 6, 3, 9, 32, 3, 20, 3};
        String acumulador = "";
        int contador = 0;
        for (int i = 0; i < 10; i++) {
            acumulador += numeros[i] + ",";
        }
        int entrada = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa El numero que quieres buscar dentro del array: " + acumulador));

        for (int i = 0; i < 10; i++) {
            if (entrada == numeros[i]) {
                contador += 1;
            }
        }
        JOptionPane.showMessageDialog(null, "Las veces que se repite " + entrada + " son: " + contador);
    }
}
