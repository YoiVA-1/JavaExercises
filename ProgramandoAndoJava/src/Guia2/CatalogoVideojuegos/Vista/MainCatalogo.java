package Guia2.CatalogoVideojuegos.Vista;

import Guia2.CatalogoVideojuegos.Conexion.ConexionJuegosDB;
import Guia2.CatalogoVideojuegos.Dao.VideojuegoDAO;
import Guia2.CatalogoVideojuegos.Modelo.Usuario;

import javax.swing.JOptionPane;

public class MainCatalogo {

    public static void main(String[] args) {
        ConexionJuegosDB.inicializarDB();
        VideojuegoDAO dao = new VideojuegoDAO();
        boolean sistemaActivo = true;

        while (sistemaActivo) {
            Usuario usuarioActivo = iniciarSesion(dao);

            if (usuarioActivo == null) {
                // Falló 3 veces o canceló el login -> cierra el programa
                sistemaActivo = false;
                break;
            }

            // Menú principal mientras la sesión esté abierta
            boolean sesionAbierta = true;
            while (sesionAbierta) {
                String menu = "=== CATÁLOGO DE VIDEOJUEGOS ===\n"
                        + "Usuario activo: " + usuarioActivo.getUsername() + "\n\n"
                        + "1. Agregar videojuego (Create)\n"
                        + "2. Ver todos los videojuegos (Read)\n"
                        + "3. Actualizar videojuego (Update)\n"
                        + "4. Eliminar videojuego (Delete)\n"
                        + "5. Cerrar sesión\n"
                        + "0. Salir del programa\n\n"
                        + "Seleccione una opción:";

                String opcion = JOptionPane.showInputDialog(menu);

                if (opcion == null || opcion.equals("0")) {
                    sesionAbierta = false;
                    sistemaActivo = false;
                } else {
                    switch (opcion) {
                        case "1":
                            dao.agregar();
                            break;
                        case "2":
                            dao.verTodos();
                            break;
                        case "3":
                            dao.actualizar();
                            break;
                        case "4":
                            dao.eliminar();
                            break;
                        case "5":
                            usuarioActivo = null; // Limpia sesión en memoria
                            sesionAbierta = false; // Regresa al login
                            JOptionPane.showMessageDialog(null, "Sesión cerrada correctamente.");
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Opción no válida.");
                    }
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Sistema finalizado.");
    }

    private static Usuario iniciarSesion(VideojuegoDAO dao) {
        int intentos = 0;
        final int MAX_INTENTOS = 3;

        while (intentos < MAX_INTENTOS) {
            String user = JOptionPane.showInputDialog("LOGIN (" + (intentos + 1) + "/" + MAX_INTENTOS + ")\nUsuario:");
            if (user == null) {
                return null;
            }

            String pass = JOptionPane.showInputDialog("LOGIN (" + (intentos + 1) + "/" + MAX_INTENTOS + ")\nContraseña:");
            if (pass == null) {
                return null;
            }

            Usuario validado = dao.autenticar(user, pass);
            if (validado != null) {
                JOptionPane.showMessageDialog(null, "¡Bienvenido, " + validado.getUsername() + "!");
                return validado;
            } else {
                intentos++;
                int restantes = MAX_INTENTOS - intentos;
                if (restantes > 0) {
                    JOptionPane.showMessageDialog(null, "Credenciales incorrectas. Intentos restantes: " + restantes);
                } else {
                    JOptionPane.showMessageDialog(null, "Has superado el máximo de 3 intentos. El programa se cerrará.");
                }
            }
        }
        return null;
    }
}
