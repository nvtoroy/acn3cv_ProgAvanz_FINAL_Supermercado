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
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import datos.AlmacenDatos;
import entidades.Producto;
import utilidades.Validador;

// ventana cargar producto
public class CargarProducto extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtDescripcion;
    private JTextField txtPrecio;
    private JTextField txtStock;
    
    private JFrame ventanaAnterior;

    // constructor
    public CargarProducto(JFrame anterior) {
        this.ventanaAnterior = anterior;
        
        setTitle("Supermercado - Cargar producto");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 450);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("Cargar nuevo producto");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 20, 400, 35);
        contentPane.add(lblTitulo);
        
        // Panel de formulario
        JPanel panelForm = new JPanel();
        panelForm.setBackground(new Color(255, 255, 255));
        panelForm.setBounds(75, 70, 350, 220);
        panelForm.setLayout(null);
        contentPane.add(panelForm);
        
        int labelX = 20;
        int fieldX = 130;
        int fieldWidth = 190;
        int fieldHeight = 30;
        int spacing = 55;
        int startY = 25;
        
        // descripcion
        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblDescripcion.setBounds(labelX, startY, 100, 25);
        panelForm.add(lblDescripcion);
        
        txtDescripcion = new JTextField();
        txtDescripcion.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtDescripcion.setBounds(fieldX, startY, fieldWidth, fieldHeight);
        panelForm.add(txtDescripcion);
        
        // precio
        JLabel lblPrecio = new JLabel("Precio ($):");
        lblPrecio.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblPrecio.setBounds(labelX, startY + spacing, 100, 25);
        panelForm.add(lblPrecio);
        
        txtPrecio = new JTextField();
        txtPrecio.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtPrecio.setBounds(fieldX, startY + spacing, fieldWidth, fieldHeight);
        panelForm.add(txtPrecio);
        
        // stock inicial
        JLabel lblStock = new JLabel("Stock inicial:");
        lblStock.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblStock.setBounds(labelX, startY + spacing * 2, 110, 25);
        panelForm.add(lblStock);
        
        txtStock = new JTextField();
        txtStock.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtStock.setBounds(fieldX, startY + spacing * 2, fieldWidth, fieldHeight);
        panelForm.add(txtStock);
        
        // Botón Agregar (centrado)
        JButton btnAgregar = new JButton("＋ agregar");
        btnAgregar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnAgregar.setBackground(new Color(34, 139, 34));
        btnAgregar.setFocusPainted(false);
        btnAgregar.setBounds(150, 300, 200, 40);
        contentPane.add(btnAgregar);
        
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarProducto();
            }
        });
        
        // btn volver
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 355, 130, 35);
        contentPane.add(btnVolver);
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                volver();
            }
        });
    }
    
    // agregar producto
    private void agregarProducto() {
        String descripcion = txtDescripcion.getText().trim();
        String precioStr = txtPrecio.getText().trim();
        String stockStr = txtStock.getText().trim();
        
        // validar
        if (!Validador.esValidaDescripcion(descripcion)) {
            JOptionPane.showMessageDialog(this, 
                "La descripción debe tener al menos 3 caracteres sin caracteres especiales", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDescripcion.requestFocus();
            return;
        }
        
        if (!Validador.esNumeroDecimal(precioStr)) {
            JOptionPane.showMessageDialog(this, 
                "El precio debe ser un número", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtPrecio.requestFocus();
            return;
        }
        
        double precio = Validador.parsearDecimal(precioStr);
        if (!Validador.esPositivo(precio)) {
            JOptionPane.showMessageDialog(this, 
                "El precio debe ser > 0", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtPrecio.requestFocus();
            return;
        }
        
        if (!Validador.esNumeroEntero(stockStr)) {
            JOptionPane.showMessageDialog(this, 
                "El stock debe ser un número entero válido", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtStock.requestFocus();
            return;
        }
        
        int stock = Validador.parsearEntero(stockStr);
        if (!Validador.esNoNegativo(stock)) {
            JOptionPane.showMessageDialog(this, 
                "El stock no puede ser negativo", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtStock.requestFocus();
            return;
        }
        
        // crear y agregar
        Producto nuevoProducto = new Producto(0, descripcion, precio, stock);
        int idAsignado = AlmacenDatos.obtenerInstancia().agregarProducto(nuevoProducto);
        
        JOptionPane.showMessageDialog(this, 
            "Producto agregado", 
            "Producto agregado", 
            JOptionPane.INFORMATION_MESSAGE);
        
        // Limpiar campos
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtDescripcion.requestFocus();
    }
    
    /**
     * Vuelve al menú principal
     */
    private void volver() {
        if (ventanaAnterior != null) {
            ventanaAnterior.setVisible(true);
        }
        this.dispose();
    }
}
