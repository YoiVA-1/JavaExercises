package Guia2;
import javax.swing.JOptionPane;

public class Guia2Main {
    public void Guia2() {

        int opcion= Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresando a los Ejercicios De la guia 2 \n"+
        "1.Ejercicios Try Catchn\n"+
        "2.Ingresando A Ejercicios Con Base De Datos"));


    if (opcion==1){
        int opcion2= Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresando a los Ejercicios TryCatch \n"+
        "1.Ejercicio Division\n"+
        "2.Ejercicio temperatura\n"+
        "3.Ejercicio Calcular IMC\n"+
        "4.Acceso a arreglo por índice\n"+
        "5.Validación con bucle\n"+
        "6.Cancelación del diálogo\n"));
        if (opcion2==1) {
        Ejercicio1 Ejercicio1 = new Ejercicio1();
        Ejercicio1.Division();
        }
        if (opcion2==2) {
        Ejercicio2 Ejercicio2 = new Ejercicio2();
        Ejercicio2.Temperatura();
        }
        if (opcion2==3) {
        Ejercicio3 Ejercicio3 = new Ejercicio3();
        Ejercicio3.CalcularIMC();
        }
        if (opcion2==4) {
        Ejercicio4 Ejercicio4 = new Ejercicio4();
        Ejercicio4.ArrayIndice();
        }
        if (opcion2==5) {
        Ejercicio5 Ejercicio5 = new Ejercicio5();
        Ejercicio5.BucleValidacion();
        }
        if (opcion2==6) {
        Ejercicio6 Ejercicio6 = new Ejercicio6();
        Ejercicio6.Cancelacion();
        }

    }
    if (opcion==2){
        MainPersistenciaData BaseDatos =new MainPersistenciaData();
        BaseDatos.MenuBaseDeDatos();
    }
    
    }
}
