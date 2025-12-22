package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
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

// ventana registro
public class Registro extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDni;
    private JTextField txtTelefono;
    private JComboBox<String> cmbCargo;
    private JPasswordField txtClave;
    private JPasswordField txtConfirmarClave;
    
    private JFrame ventanaAnterior;
    private Empleado empleadoAdmin; // administrador que registra

    // constructor (llamado desde MenuPrincipal por administrador)
    public Registro(JFrame anterior, Empleado admin) {
        this.ventanaAnterior = anterior;
        this.empleadoAdmin = admin;
        
        setTitle("Supermercado - Registro de empleado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 580);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("Registro de Empleado");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 20, 400, 35);
        contentPane.add(lblTitulo);
        
        // panel de formulario
        JPanel panelForm = new JPanel();
        panelForm.setBackground(new Color(255, 255, 255));
        panelForm.setBounds(50, 70, 400, 320);
        panelForm.setLayout(null);
        contentPane.add(panelForm);
        
        int labelX = 20;
        int fieldX = 130;
        int fieldWidth = 240;
        int fieldHeight = 28;
        int spacing = 45;
        int startY = 20;
        
        // nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNombre.setBounds(labelX, startY, 100, 25);
        panelForm.add(lblNombre);
        
        txtNombre = new JTextField();
        txtNombre.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtNombre.setBounds(fieldX, startY, fieldWidth, fieldHeight);
        panelForm.add(txtNombre);
        
        // apellido
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblApellido.setBounds(labelX, startY + spacing, 100, 25);
        panelForm.add(lblApellido);
        
        txtApellido = new JTextField();
        txtApellido.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtApellido.setBounds(fieldX, startY + spacing, fieldWidth, fieldHeight);
        panelForm.add(txtApellido);
        
        // DNI
        JLabel lblDni = new JLabel("DNI:");
        lblDni.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblDni.setBounds(labelX, startY + spacing * 2, 100, 25);
        panelForm.add(lblDni);
        
        txtDni = new JTextField();
        txtDni.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtDni.setBounds(fieldX, startY + spacing * 2, fieldWidth, fieldHeight);
        panelForm.add(txtDni);
        
        // telefono
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblTelefono.setBounds(labelX, startY + spacing * 3, 100, 25);
        panelForm.add(lblTelefono);
        
        txtTelefono = new JTextField();
        txtTelefono.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtTelefono.setBounds(fieldX, startY + spacing * 3, fieldWidth, fieldHeight);
        panelForm.add(txtTelefono);
        
        // cargo
        JLabel lblCargo = new JLabel("Cargo:");
        lblCargo.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblCargo.setBounds(labelX, startY + spacing * 4, 100, 25);
        panelForm.add(lblCargo);
        
        String[] cargos = {"Cajero", "Repositor", "Administrador"};
        cmbCargo = new JComboBox<>(cargos);
        cmbCargo.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cmbCargo.setBounds(fieldX, startY + spacing * 4, fieldWidth, fieldHeight);
        panelForm.add(cmbCargo);
        
        // clave
        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblClave.setBounds(labelX, startY + spacing * 5, 110, 25);
        panelForm.add(lblClave);
        
        txtClave = new JPasswordField();
        txtClave.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtClave.setBounds(fieldX, startY + spacing * 5, fieldWidth, fieldHeight);
        panelForm.add(txtClave);
        
        // confirmar clave
        JLabel lblConfirmar = new JLabel("Confirmar:");
        lblConfirmar.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblConfirmar.setBounds(labelX, startY + spacing * 6, 110, 25);
        panelForm.add(lblConfirmar);
        
        txtConfirmarClave = new JPasswordField();
        txtConfirmarClave.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtConfirmarClave.setBounds(fieldX, startY + spacing * 6, fieldWidth, fieldHeight);
        panelForm.add(txtConfirmarClave);
        
        // btn registrar
        JButton btnRegistrar = new JButton("registrar empleado");
        btnRegistrar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnRegistrar.setBackground(new Color(34, 139, 34));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setBounds(150, 410, 200, 35);
        contentPane.add(btnRegistrar);
        
        // accion registrar
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrarEmpleado();
            }
        });
        
        // btn volver
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 500, 150, 35);
        contentPane.add(btnVolver);
        
        // accion volver
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                volver();
            }
        });
    }
    
    // registrar
    private void registrarEmpleado() {
        // Obtener valores
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String dni = txtDni.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String cargo = (String) cmbCargo.getSelectedItem();
        String clave = new String(txtClave.getPassword());
        String confirmarClave = new String(txtConfirmarClave.getPassword());
        
        // validar
        if (!Validador.esValidoNombre(nombre)) {
            JOptionPane.showMessageDialog(this, 
                "El nombre debe contener solo letras (mínimo 2 caracteres)", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return;
        }
        
        if (!Validador.esValidoNombre(apellido)) {
            JOptionPane.showMessageDialog(this, 
                "El apellido debe contener solo letras (mínimo 2 caracteres)", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtApellido.requestFocus();
            return;
        }
        
        if (!Validador.esValidoDni(dni)) {
            JOptionPane.showMessageDialog(this, 
                "El DNI debe contener entre 7 y 8 números", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDni.requestFocus();
            return;
        }
        
        if (!Validador.esValidoTelefono(telefono)) {
            JOptionPane.showMessageDialog(this, 
                "El teléfono debe contener al menos 8 números", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtTelefono.requestFocus();
            return;
        }
        
        if (!Validador.esValidaClave(clave)) {
            JOptionPane.showMessageDialog(this, 
                "La contraseña debe tener al menos 4 caracteres", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtClave.requestFocus();
            return;
        }
        
        if (!clave.equals(confirmarClave)) {
            JOptionPane.showMessageDialog(this, 
                "Las contraseñas no coinciden", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtConfirmarClave.requestFocus();
            return;
        }
        
        // crear empleado
        Empleado nuevoEmpleado = new Empleado(nombre, apellido, dni, telefono, cargo, clave);
        
        // registrar
        boolean registrado = AlmacenDatos.obtenerInstancia().registrarEmpleado(nuevoEmpleado);
        
        if (registrado) {
            JOptionPane.showMessageDialog(this, 
                "Empleado registrado!\nYa podés iniciar sesión con tu DNI y contraseña.", 
                "Registro exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
            volver();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Ya existe un empleado con ese DNI", 
                "Error de registro", 
                JOptionPane.ERROR_MESSAGE);
            txtDni.requestFocus();
        }
    }
    
    /**
     * Vuelve a la ventana anterior (Login)
     */
    private void volver() {
        if (ventanaAnterior != null) {
            ventanaAnterior.setVisible(true);
        }
        this.dispose();
    }
}
