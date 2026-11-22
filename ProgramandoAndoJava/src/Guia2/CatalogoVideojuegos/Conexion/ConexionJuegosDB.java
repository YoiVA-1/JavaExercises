package Guia2.CatalogoVideojuegos.Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class ConexionJuegosDB {

    private static final String URL = "jdbc:sqlite:catalogo_juegos.db";

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar con SQLite: " + e.getMessage());
            return null;
        }
    }

    public static void inicializarDB() {
        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios ("
                + "id       INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "username TEXT NOT NULL UNIQUE,"
                + "password TEXT NOT NULL)";

        String sqlJuegos = "CREATE TABLE IF NOT EXISTS videojuegos ("
                + "id         INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "titulo     TEXT NOT NULL,"
                + "genero     TEXT NOT NULL,"
                + "plataforma TEXT NOT NULL,"
                + "precio     REAL NOT NULL)";

        try (Connection conn = conectar(); Statement stmt = conn.createStatement()) {
            if (conn == null) {
                return;
            }
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlJuegos);
            insertarDatosIniciales(conn);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error inicializando tablas: " + e.getMessage());
        }
    }

    private static void insertarDatosIniciales(Connection conn) throws SQLException {
        // 1. Insertar usuarios obligatorios si no existen
        String sqlUser = "INSERT OR IGNORE INTO usuarios (username, password) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sqlUser)) {
            ps.setString(1, "admin");
            ps.setString(2, "admin123");
            ps.executeUpdate();

            ps.setString(1, "empleado");
            ps.setString(2, "emp456");
            ps.executeUpdate();
        }

        // 2. Insertar 3 videojuegos iniciales solo si la tabla está vacía
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM videojuegos")) {
            if (rs.next() && rs.getInt(1) == 0) {
                String sqlJuego = "INSERT INTO videojuegos (titulo, genero, plataforma, precio) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sqlJuego)) {
                    insertarJuegoBase(ps, "Rain World", "Supervivencia / Plataformas", "PC", 45000);
                    insertarJuegoBase(ps, "The Binding of Isaac: Repentance", "Roguelike", "PC / Switch", 65000);
                    insertarJuegoBase(ps, "Hollow Knight", "Metroidvania", "Multiplataforma", 35000);
                }
            }
        }
    }

    private static void insertarJuegoBase(PreparedStatement ps, String titulo, String genero, String plat, double precio) throws SQLException {
        ps.setString(1, titulo);
        ps.setString(2, genero);
        ps.setString(3, plat);
        ps.setDouble(4, precio);
        ps.executeUpdate();
    }
}
