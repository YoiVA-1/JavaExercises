package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio25 {

    public static void NumeroMenor(){
        int[] numeros = {7, 5, 3, 6, 9, 32, 20, 2, 9, 10};
        int mayor = 0;
        String acumulador = "";

        for (int i = 0; i < 10; i++) {
            acumulador += numeros[i] + ",";
            
            if(mayor == 0){
                mayor = numeros[i];
            }
            if( mayor > numeros[i] ){
                mayor = numeros[i];
            }
        }
        JOptionPane.showMessageDialog(null, "El numero menor del Array: "+ acumulador + ". es: " + mayor);
    }
}