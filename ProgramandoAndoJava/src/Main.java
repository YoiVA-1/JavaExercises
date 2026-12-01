import Guia1.GuiaMain;
import Guia2.Guia2Main;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        String[] opciones = {
            "1. Ejercicio Guia 1",
            "2. Ejercicios Guia 2"
        };

        int opcion = JOptionPane.showOptionDialog(
                null,
                "Bienvenido A Programando Ando\n"
                + "Aqui Aprenderas Java\n"
                + "Seleccione una opcion para El Programa:",
                "Menu Principal",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (opcion == 0) {
            JOptionPane.showMessageDialog(null, "Ingresando A Ejercicios Guia 1");
            GuiaMain Guia1 = new GuiaMain();
            Guia1.Guia1();
        } else if (opcion == 1) {
            JOptionPane.showMessageDialog(null, "Ingresando A Ejercicios Guia 2");
            Guia2Main Guia2 = new Guia2Main();
            Guia2.Guia2();
        } else {
            JOptionPane.showMessageDialog(null, "Programa finalizado.");
        }
    }
}
