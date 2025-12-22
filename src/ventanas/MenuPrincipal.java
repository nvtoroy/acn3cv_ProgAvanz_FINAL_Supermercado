package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import entidades.Empleado;

// menu principal
public class MenuPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private Empleado empleadoActual;

    // constructor
    public MenuPrincipal(Empleado empleado) {
        this.empleadoActual = empleado;
        
        setTitle("Supermercado - Menú principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 460);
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
        panelBotones.setBounds(100, 100, 400, 250);
        panelBotones.setLayout(null);
        contentPane.add(panelBotones);
        
        int buttonWidth = 300;
        int buttonHeight = 40;
        int startX = 50;
        int startY = 20;
        int spacing = 50;
        
        // btn gestion de productos (reemplaza: cargar producto, eliminar, modificar precio, cargar stock)
        JButton btnGestionProductos = crearBoton("Gestión de productos", new Color(34, 139, 34));
        btnGestionProductos.setBounds(startX, startY, buttonWidth, buttonHeight);
        panelBotones.add(btnGestionProductos);
        
        btnGestionProductos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirGestionProductos();
            }
        });
        
        // btn compra
        JButton btnCompra = crearBoton("Realizar compra", new Color(75, 0, 130));
        btnCompra.setBounds(startX, startY + spacing, buttonWidth, buttonHeight);
        panelBotones.add(btnCompra);
        
        btnCompra.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirCompra();
            }
        });
        
        // btn cerrar tienda
        JButton btnCerrarTienda = crearBoton("Cerrar tienda", new Color(128, 0, 0));
        btnCerrarTienda.setBounds(startX, startY + spacing * 2, buttonWidth, buttonHeight);
        panelBotones.add(btnCerrarTienda);
        
        btnCerrarTienda.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirCerrarTienda();
            }
        });
        
        // btn registrar empleado (solo administrador)
        if (empleado.getCargo().equalsIgnoreCase("administrador")) {
            JButton btnRegistrarEmpleado = crearBoton("Registrar empleado", new Color(0, 100, 0));
            btnRegistrarEmpleado.setBounds(startX, startY + spacing * 3, buttonWidth, buttonHeight);
            panelBotones.add(btnRegistrarEmpleado);
            
            btnRegistrarEmpleado.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    abrirRegistroEmpleado();
                }
            });
        }
        
        // btn cerrar sesion
        JButton btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnCerrarSesion.setBackground(new Color(128, 128, 128));
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBounds(225, 370, 150, 35);
        btnCerrarSesion.setFocusPainted(false);
        contentPane.add(btnCerrarSesion);
        
        btnCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
    }
    
    // crear boton
    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Tahoma", Font.BOLD, 14));
        boton.setBackground(color);
        boton.setFocusPainted(false);
        return boton;
    }
    
    private void abrirGestionProductos() {
        GestionProductos ventana = new GestionProductos(this);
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
    
    /**
     * Obtiene el empleado actual
     */
    public Empleado getEmpleadoActual() {
        return empleadoActual;
    }
}
