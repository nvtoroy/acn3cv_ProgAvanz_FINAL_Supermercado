package utilidades;

import javax.swing.JOptionPane;

// clase para mostrar mensajes de error
public class ManejadorErrores {
    
    // mostrar error generico
    public static void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
            null,
            mensaje,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    // mostrar error de conexion a la BD
    public static void mostrarErrorConexion() {
        JOptionPane.showMessageDialog(
            null,
            "Imposible conectar con la BD\n\n" +
            "Verificá que:\n" +
            "• MySQL funciona (XAMPP activo)\n" +
            "• La BD 'supermercado_FINAL' exista",
            "Error de conexión",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    // mostrar error de conexion con detalle tecnico
    public static void mostrarErrorConexion(String detalle) {
        JOptionPane.showMessageDialog(
            null,
            "Imposible conectar con la BD\n\n" +
            "Verificá que:\n" +
            "• MySQL funciona (XAMPP activo)\n" +
            "• La BD 'supermercado_FINAL' exista\n\n" +
            "Error: " + detalle,
            "Error de conexión",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    // mostrar error de driver no encontrado
    public static void mostrarErrorDriver() {
        JOptionPane.showMessageDialog(
            null,
            "No se encontró el driver de MySQL\n" +
            "Asegurate de tener el conector en el classpath",
            "Error de driver",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    // mostrar error de operacion en BD
    public static void mostrarErrorOperacion(String operacion) {
        JOptionPane.showMessageDialog(
            null,
            "Error al " + operacion + ".\n" +
            "Por favor, intentá de nuevo",
            "Error de operación",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    // mostrar error de validacion de campo
    public static void mostrarErrorValidacion(String campo, String mensaje) {
        JOptionPane.showMessageDialog(
            null,
            campo + ": " + mensaje,
            "Error de validación",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    // mostrar error en consola para debug
    public static void logError(String clase, String metodo, Exception e) {
        System.err.println("═══════════════════════════════════════════");
        System.err.println("ERROR en " + clase + "." + metodo + "()");
        System.err.println("Mensaje: " + e.getMessage());
        System.err.println("═══════════════════════════════════════════");
        e.printStackTrace();
    }
    
    // mostrar info en consola para debug
    public static void logInfo(String mensaje) {
        System.out.println("[INFO] " + mensaje);
    }
    
    // mostrar advertencia
    public static void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(
            null,
            mensaje,
            "Advertencia",
            JOptionPane.WARNING_MESSAGE
        );
    }
    
    // mostrar mensaje informativo
    public static void mostrarInfo(String titulo, String mensaje) {
        JOptionPane.showMessageDialog(
            null,
            mensaje,
            titulo,
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
