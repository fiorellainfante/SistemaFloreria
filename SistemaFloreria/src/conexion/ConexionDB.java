package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionDB {

    public static Connection conectar() {
        try {
        	Connection conexion = DriverManager.getConnection("jdbc:sqlite:floreria.db");

            try (Statement stmt = conexion.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON");
            }

            return conexion;

        } catch (SQLException e) {
            System.out.println("Error al conectar a SQLite: " + e.getMessage());
            return null;
        }
    }

    public static void inicializarBaseDeDatos() {

        String sqlProductos = "CREATE TABLE IF NOT EXISTS productos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, "
                + "categoria TEXT NOT NULL, "
                + "precio REAL NOT NULL, "
                + "stock INTEGER NOT NULL, "
                + "stock_minimo INTEGER NOT NULL"
                + ")";

        String sqlMovimientos = "CREATE TABLE IF NOT EXISTS movimientos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "id_producto INTEGER NOT NULL, "
                + "tipo_movimiento TEXT NOT NULL, "
                + "cantidad INTEGER NOT NULL, "
                + "fecha_hora TEXT NOT NULL, "
                + "observacion TEXT, "
                + "precio_unitario REAL NOT NULL DEFAULT 0, "
                + "FOREIGN KEY(id_producto) REFERENCES productos(id)"
                + ")";

        try (Connection conexion = conectar()) {

            if (conexion == null) {
                return;
            }

            try (Statement stmt = conexion.createStatement()) {
                stmt.execute(sqlProductos);
                stmt.execute(sqlMovimientos);
            }

            System.out.println("Base de datos inicializada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al inicializar la base de datos: "
                    + e.getMessage());
        }
    }
}