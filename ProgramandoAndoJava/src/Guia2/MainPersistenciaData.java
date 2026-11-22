package Guia2;

import ConexionDb.InicializarDB;
import Guia2.CatalogoVideojuegos.Vista.MainCatalogo;
import javax.swing.JOptionPane;

public class MainPersistenciaData {

    public void MenuBaseDeDatos() {
        try {
            String entrada = JOptionPane.showInputDialog(null, 
                    "Ingresando A Ejercicios Base De Datos\n" +
                    "1. Actividad 3.3 Guia 2 Crear Base de Ejemplo\n" +
                    "2. Actividad 3.4 Creando Sistema Con Login (Catalogo Videojuegos)");

            if (entrada == null) return; // Si presiona Cancelar, regresa sin dar error

            int opcion = Integer.parseInt(entrada);

            if (opcion == 1) {
                InicializarDB.crearTablas();
                JOptionPane.showMessageDialog(null, "Base de datos de ejemplo (Actividad 3.3) verificada/creada.");
            } else if (opcion == 2) {
                // Llama directamente a tu sistema completo de Login + CRUD de Videojuegos
                MainCatalogo.main(null);
            } else {
                JOptionPane.showMessageDialog(null, "Opción no válida. Elige 1 o 2.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingresa un número válido (1 o 2).");
        }
    }
}
