package Guia1;

import javax.swing.JOptionPane;

public class Ejercicio21 {
    public void FactorialDeUnNumero() {
        String entrada = JOptionPane.showInputDialog(null, "Ingrese el numero para sacar su factorial:");
        int numeroFactorial = Integer.parseInt(entrada);

        if (numeroFactorial < 0) {
            JOptionPane.showMessageDialog(null, "No existe factorial para numeros negativos.");
        } else {
            long resultado = 1;
            for (int j = 1; j <= numeroFactorial; j++) {
                resultado *= j;
            }
            JOptionPane.showMessageDialog(null, "El factorial de " + numeroFactorial + " es: " + resultado);
        }
    }
}
