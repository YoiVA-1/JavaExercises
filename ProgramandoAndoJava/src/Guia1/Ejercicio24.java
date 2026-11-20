package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio24 {
    public void NumeroMayor(){
        int[] numeros = {1, 5, 3, 6, 9, 32, 20, 2, 9, 10};
        int mayor = 0;
        String acumulador = "";

        for (int i = 0; i < 10; i++) {
            acumulador += numeros[i] + ",";
            if(numeros[i] > mayor ){
                mayor = numeros[i];
            }
        }
        JOptionPane.showMessageDialog(null, "El numero mayor del Array: "+ acumulador + ". es: " + mayor);
    }
}
