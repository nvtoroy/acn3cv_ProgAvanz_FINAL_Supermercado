package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import utilidades.ManejadorErrores;

// clase para conectar con la base de datos (patron Singleton)
public class Conexion {
    
    // Configuración de la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/supermercado_FINAL";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";
    
    // Instancia única de la conexión (Singleton)
    private static Connection conexion = null;
    
    // Flag para evitar mostrar el error múltiples veces
    private static boolean errorMostrado = false;
    
    // constructor privado
    private Conexion() {
    }
    
    // obtener conexion a la BD
    public static Connection obtenerConexion() {
        try {
            // Si la conexión no existe o está cerrada, crear una nueva
            if (conexion == null || conexion.isClosed()) {
                // Cargar el driver de MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Crear la conexión
                conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
                ManejadorErrores.logInfo("Conexión a la base de datos establecida.");
                errorMostrado = false; // resetear flag si la conexión fue exitosa
            }
        } catch (ClassNotFoundException e) {
            ManejadorErrores.logError("Conexion", "obtenerConexion", e);
            mostrarErrorUnaVez("driver", null);
        } catch (SQLException e) {
            ManejadorErrores.logError("Conexion", "obtenerConexion", e);
            mostrarErrorUnaVez("conexion", e.getMessage());
        }
        return conexion;
    }
    
    // mostrar error solo una vez (evitar spam de ventanas)
    private static void mostrarErrorUnaVez(String tipo, String detalle) {
        if (!errorMostrado) {
            if ("driver".equals(tipo)) {
                ManejadorErrores.mostrarErrorDriver();
            } else {
                ManejadorErrores.mostrarErrorConexion(detalle);
            }
            errorMostrado = true;
        }
    }
    
    // cerrar conexion
    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                conexion = null;
                ManejadorErrores.logInfo("Conexión a la base de datos cerrada.");
            }
        } catch (SQLException e) {
            ManejadorErrores.logError("Conexion", "cerrarConexion", e);
        }
    }
    
    // ver si hay conexion activa
    public static boolean hayConexion() {
        try {
            return conexion != null && !conexion.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
