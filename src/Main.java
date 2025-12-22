import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import ventanas.SeleccionTipoUsuario;


public class Main {

    // metodo principal
    public static void main(String[] args) {
        
        // estilo visual del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // si falla usa el default
        }
        
        // textos
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        UIManager.put("OptionPane.okButtonText", "Aceptar");
        
        // iniciar app
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // ventana seleccion tipo usuario
                SeleccionTipoUsuario ventanaSeleccion = new SeleccionTipoUsuario();
                ventanaSeleccion.setVisible(true);
                
                System.out.println("═══════════════════════════════════════════");
                System.out.println("   SUPERMERCADO - Sistema de Gestión");
                System.out.println("═══════════════════════════════════════════");
                System.out.println("   Aplicación iniciada correctamente");
                System.out.println("───────────────────────────────────────────");
                System.out.println("   Usuario de prueba:");
                System.out.println("   DNI: 12345678");
                System.out.println("   Contraseña: admin123");
                System.out.println("═══════════════════════════════════════════");
            }
        });
    }
}
