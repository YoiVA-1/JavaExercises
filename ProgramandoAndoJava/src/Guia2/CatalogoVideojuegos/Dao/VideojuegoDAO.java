package Guia2.CatalogoVideojuegos.Dao;

import Guia2.CatalogoVideojuegos.Conexion.ConexionJuegosDB;
import Guia2.CatalogoVideojuegos.Modelo.Usuario;
import Guia2.CatalogoVideojuegos.Modelo.Videojuego;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class VideojuegoDAO {

    public Usuario autenticar(String username, String password) {
        String sql = "SELECT id, username, password FROM usuarios WHERE username = ? AND password = ?";
        try (Connection conn = ConexionJuegosDB.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(rs.getInt("id"), rs.getString("username"), rs.getString("password"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error en login: " + e.getMessage());
        }
        return null;
    }

    // CREATE
    public void agregar() {
        try {
            String titulo = JOptionPane.showInputDialog("Título del videojuego:");
            if (titulo == null || titulo.isBlank()) {
                return;
            }

            String genero = JOptionPane.showInputDialog("Género (ej. Acción, RPG, Roguelike):");
            if (genero == null || genero.isBlank()) {
                return;
            }

            String plataforma = JOptionPane.showInputDialog("Plataforma (ej. PC, PS5, Switch):");
            if (plataforma == null || plataforma.isBlank()) {
                return;
            }

            String precioStr = JOptionPane.showInputDialog("Precio ($):");
            if (precioStr == null) {
                return;
            }
            double precio = Double.parseDouble(precioStr);

            Videojuego juego = new Videojuego(titulo, genero, plataforma, precio);
            String sql = "INSERT INTO videojuegos (titulo, genero, plataforma, precio) VALUES (?, ?, ?, ?)";

            try (Connection conn = ConexionJuegosDB.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, juego.getTitulo());
                ps.setString(2, juego.getGenero());
                ps.setString(3, juego.getPlataforma());
                ps.setDouble(4, juego.getPrecio());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Videojuego agregado correctamente.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: El precio debe ser un valor numérico.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar en BD: " + e.getMessage());
        }
    }

    // READ
    public void verTodos() {
        String sql = "SELECT * FROM videojuegos";
        StringBuilder lista = new StringBuilder("=== CATÁLOGO DE VIDEOJUEGOS ===\n\n");
        boolean hayDatos = false;

        try (Connection conn = ConexionJuegosDB.conectar(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                hayDatos = true;
                lista.append("ID: ").append(rs.getInt("id"))
                        .append(" | Título: ").append(rs.getString("titulo"))
                        .append(" | Género: ").append(rs.getString("genero"))
                        .append(" | Plataforma: ").append(rs.getString("plataforma"))
                        .append(" | Precio: $").append(String.format("%.2f", rs.getDouble("precio")))
                        .append("\n");
            }

            if (!hayDatos) {
                JOptionPane.showMessageDialog(null, "No hay videojuegos registrados en el catálogo.");
            } else {
                JOptionPane.showMessageDialog(null, lista.toString());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al consultar catálogo: " + e.getMessage());
        }
    }

    // UPDATE
    public void actualizar() {
        try {
            String idStr = JOptionPane.showInputDialog("Ingrese el ID del videojuego a actualizar:");
            if (idStr == null) {
                return;
            }
            int id = Integer.parseInt(idStr);

            String nuevoTitulo = JOptionPane.showInputDialog("Nuevo título:");
            if (nuevoTitulo == null || nuevoTitulo.isBlank()) {
                return;
            }

            String nuevoGenero = JOptionPane.showInputDialog("Nuevo género:");
            if (nuevoGenero == null || nuevoGenero.isBlank()) {
                return;
            }

            String nuevaPlataforma = JOptionPane.showInputDialog("Nueva plataforma:");
            if (nuevaPlataforma == null || nuevaPlataforma.isBlank()) {
                return;
            }

            String nuevoPrecioStr = JOptionPane.showInputDialog("Nuevo precio ($):");
            if (nuevoPrecioStr == null) {
                return;
            }
            double nuevoPrecio = Double.parseDouble(nuevoPrecioStr);

            String sql = "UPDATE videojuegos SET titulo = ?, genero = ?, plataforma = ?, precio = ? WHERE id = ?";

            try (Connection conn = ConexionJuegosDB.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nuevoTitulo);
                ps.setString(2, nuevoGenero);
                ps.setString(3, nuevaPlataforma);
                ps.setDouble(4, nuevoPrecio);
                ps.setInt(5, id);

                int filas = ps.executeUpdate();
                if (filas > 0) {
                    JOptionPane.showMessageDialog(null, "Videojuego actualizado con éxito.");
                } else {
                    JOptionPane.showMessageDialog(null, "No se encontró ningún videojuego con el ID " + id);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: ID y precio deben ser números válidos.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminar() {
        try {
            String idStr = JOptionPane.showInputDialog("Ingrese el ID del videojuego a eliminar:");
            if (idStr == null) {
                return;
            }
            int id = Integer.parseInt(idStr);

            int confirmacion = JOptionPane.showConfirmDialog(
                    null,
                    "¿Está seguro de eliminar el videojuego con ID " + id + "?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }

            String sql = "DELETE FROM videojuegos WHERE id = ?";
            try (Connection conn = ConexionJuegosDB.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int filas = ps.executeUpdate();
                if (filas > 0) {
                    JOptionPane.showMessageDialog(null, "Videojuego eliminado correctamente.");
                } else {
                    JOptionPane.showMessageDialog(null, "No existe un videojuego con el ID " + id);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: El ID debe ser un número entero.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }
}
