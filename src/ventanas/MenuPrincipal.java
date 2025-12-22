package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import entidades.Empleado;
import utilidades.ConfiguracionRoles;

// menu principal
public class MenuPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private Empleado empleadoActual;
    
    // Constantes de diseño
    private static final int BUTTON_WIDTH = 300;
    private static final int BUTTON_HEIGHT = 40;
    private static final int BUTTON_SPACING = 50;
    private static final int PANEL_PADDING = 20;
    private static final int BASE_WINDOW_HEIGHT = 210; // altura base sin botones
    private static final int PANEL_START_X = 100;
    private static final int BUTTON_START_X = 50;

    // constructor
    public MenuPrincipal(Empleado empleado) {
        this.empleadoActual = empleado;
        
        // Obtener opciones de menú según el rol
        List<String> opcionesMenu = ConfiguracionRoles.obtenerOpcionesMenu(empleado.getCargo());
        int cantidadBotones = opcionesMenu.size();
        
        // Calcular dimensiones dinámicas
        int panelHeight = PANEL_PADDING * 2 + (cantidadBotones * BUTTON_SPACING);
        int windowHeight = BASE_WINDOW_HEIGHT + panelHeight;
        
        setTitle("Supermercado - Menú principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, windowHeight);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("MENÚ PRINCIPAL");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 20, 500, 40);
        contentPane.add(lblTitulo);
        
        // info empleado
        JLabel lblEmpleado = new JLabel("Usuario: " + empleado.getNombreCompleto() + " (" + empleado.getCargo() + ")");
        lblEmpleado.setHorizontalAlignment(SwingConstants.CENTER);
        lblEmpleado.setFont(new Font("Tahoma", Font.ITALIC, 14));
        lblEmpleado.setForeground(new Color(70, 70, 70));
        lblEmpleado.setBounds(50, 60, 500, 25);
        contentPane.add(lblEmpleado);
        
        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(255, 255, 255));
        panelBotones.setBounds(PANEL_START_X, 100, 400, panelHeight);
        panelBotones.setLayout(null);
        contentPane.add(panelBotones);
        
        // Crear botones dinámicamente según las opciones del rol
        int botonIndex = 0;
        for (String opcion : opcionesMenu) {
            JButton btn = crearBotonMenu(opcion);
            btn.setBounds(BUTTON_START_X, PANEL_PADDING + (botonIndex * BUTTON_SPACING), BUTTON_WIDTH, BUTTON_HEIGHT);
            panelBotones.add(btn);
            configurarAccionBoton(btn, opcion);
            botonIndex++;
        }
        
        // btn cerrar sesion
        int posYCerrarSesion = 100 + panelHeight + 20;
        JButton btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnCerrarSesion.setBackground(new Color(128, 128, 128));
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBounds(225, posYCerrarSesion, 150, 35);
        contentPane.add(btnCerrarSesion);
        
        btnCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
    }
    
    // Crear botón de menú
    private JButton crearBotonMenu(String opcion) {
        JButton boton = new JButton(opcion);
        boton.setFont(new Font("Tahoma", Font.BOLD, 14));
        boton.setBackground(new Color(70, 130, 180));
        boton.setFocusPainted(false);
        return boton;
    }
    
    // Configurar acción del botón según opción
    private void configurarAccionBoton(JButton btn, String opcion) {
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                switch (opcion) {
                    case ConfiguracionRoles.MENU_GESTION_PRODUCTOS:
                        abrirGestionProductos();
                        break;
                    case ConfiguracionRoles.MENU_REALIZAR_COMPRA:
                        abrirCompra();
                        break;
                    case ConfiguracionRoles.MENU_CERRAR_TIENDA:
                        abrirCerrarTienda();
                        break;
                    case ConfiguracionRoles.MENU_REGISTRAR_EMPLEADO:
                        abrirRegistroEmpleado();
                        break;
                    case ConfiguracionRoles.MENU_COMPRAS_DEL_DIA:
                        abrirComprasDelDia();
                        break;
                }
            }
        });
    }
    
    private void abrirGestionProductos() {
        // Revisor solo puede ver (solo lectura)
        boolean soloLectura = !ConfiguracionRoles.puedeEditarProductos(empleadoActual.getCargo());
        GestionProductos ventana = new GestionProductos(this, soloLectura);
        ventana.setVisible(true);
        this.setVisible(false);
    }
    
    private void abrirCompra() {
        Compra ventana = new Compra(this, empleadoActual);
        ventana.setVisible(true);
        this.setVisible(false);
    }
    
    private void abrirCerrarTienda() {
        CerrarTienda ventana = new CerrarTienda(this);
        ventana.setVisible(true);
        this.setVisible(false);
    }
    
    private void abrirRegistroEmpleado() {
        Registro ventana = new Registro(this, empleadoActual);
        ventana.setVisible(true);
        this.setVisible(false);
    }
    
    private void abrirComprasDelDia() {
        ComprasDelDia ventana = new ComprasDelDia(this, empleadoActual);
        ventana.setVisible(true);
        this.setVisible(false);
    }
    
    private void cerrarSesion() {
        int opcion = JOptionPane.showConfirmDialog(this, 
            "Estás seguro?", 
            "Confirmar cierre de sesión", 
            JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            SeleccionTipoUsuario ventanaSeleccion = new SeleccionTipoUsuario();
            ventanaSeleccion.setVisible(true);
            this.dispose();
        }
    }
    
    // Obtiene el empleado actual
    public Empleado getEmpleadoActual() {
        return empleadoActual;
    }
}
