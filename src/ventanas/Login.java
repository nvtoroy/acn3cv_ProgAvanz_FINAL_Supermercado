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
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import datos.AlmacenDatos;
import entidades.Empleado;
import utilidades.Validador;

// ventana login
public class Login extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtDni;
    private JPasswordField txtClave;
    private JFrame ventanaAnterior;

    // constructor
    public Login(JFrame anterior) {
        this.ventanaAnterior = anterior;
        
        setTitle("Supermercado - Iniciar sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("SUPERMERCADO");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 30, 400, 40);
        contentPane.add(lblTitulo);
        
        // subtitulo
        JLabel lblSubtitulo = new JLabel("Sistema de Gestión");
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblSubtitulo.setForeground(new Color(70, 70, 70));
        lblSubtitulo.setBounds(50, 70, 400, 25);
        contentPane.add(lblSubtitulo);
        
        // panel login
        JPanel panelLogin = new JPanel();
        panelLogin.setBackground(new Color(255, 255, 255));
        panelLogin.setBounds(75, 110, 350, 200);
        panelLogin.setLayout(null);
        contentPane.add(panelLogin);
        
        // label dni
        JLabel lblDni = new JLabel("DNI:");
        lblDni.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblDni.setBounds(30, 30, 80, 25);
        panelLogin.add(lblDni);
        
        // campo dni
        txtDni = new JTextField();
        txtDni.setFont(new Font("Tahoma", Font.PLAIN, 14));
        txtDni.setBounds(120, 30, 200, 30);
        panelLogin.add(txtDni);
        
        // label clave
        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblClave.setBounds(30, 80, 90, 25);
        panelLogin.add(lblClave);
        
        // campo clave
        txtClave = new JPasswordField();
        txtClave.setFont(new Font("Tahoma", Font.PLAIN, 14));
        txtClave.setBounds(120, 80, 200, 30);
        panelLogin.add(txtClave);
        
        // btn ingresar
        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnIngresar.setBackground(new Color(70, 130, 180));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setBounds(120, 140, 120, 35);
        btnIngresar.setFocusPainted(false);
        panelLogin.add(btnIngresar);
        
        // accion ingresar
        btnIngresar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });
        
        // boton volver (para volver a seleccion tipo usuario)
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(75, 325, 100, 35);
        contentPane.add(btnVolver);
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (ventanaAnterior != null) {
                    ventanaAnterior.setVisible(true);
                }
                dispose();
            }
        });
        
        // enter para login
        txtClave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });
    }
    
    // iniciar sesion
    private void iniciarSesion() {
        String dni = txtDni.getText().trim();
        String clave = new String(txtClave.getPassword());
        
        // validar
        if (Validador.estaVacio(dni)) {
            JOptionPane.showMessageDialog(this, 
                "DNI es un campo obligatorio!", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDni.requestFocus();
            return;
        }
        
        if (!Validador.esSoloNumeros(dni)) {
            JOptionPane.showMessageDialog(this, 
                "El DNI solo puede contener números", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDni.requestFocus();
            return;
        }
        
        if (Validador.estaVacio(clave)) {
            JOptionPane.showMessageDialog(this, 
                "Contraseña no puede estar vacío", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtClave.requestFocus();
            return;
        }
        
        // autenticar
        Empleado empleado = AlmacenDatos.obtenerInstancia().validarCredenciales(dni, clave);
        
        if (empleado != null) {
            JOptionPane.showMessageDialog(this, 
                "Bienvenido, " + empleado.getNombre(), 
                "Inicio de sesión exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // abrir menu
            MenuPrincipal menu = new MenuPrincipal(empleado);
            menu.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                "DNI o contraseña incorrectos", 
                "Error de autenticación", 
                JOptionPane.ERROR_MESSAGE);
            txtClave.setText("");
            txtClave.requestFocus();
        }
    }
}
