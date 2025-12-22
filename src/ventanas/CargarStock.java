package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import datos.AlmacenDatos;
import entidades.Producto;
import utilidades.Validador;

// ventana cargar stock
public class CargarStock extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> cmbProductos;
    private JTextField txtCantidad;
    private JLabel lblStockActual;
    
    private JFrame ventanaAnterior;

    // constructor
    public CargarStock(JFrame anterior) {
        this.ventanaAnterior = anterior;
        
        setTitle("Supermercado - Cargar stock");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("Cargar stock de Producto");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 15, 500, 35);
        contentPane.add(lblTitulo);
        
        // panel tabla
        JPanel panelTabla = new JPanel();
        panelTabla.setBackground(new Color(255, 255, 255));
        panelTabla.setBounds(50, 60, 500, 180);
        panelTabla.setLayout(null);
        contentPane.add(panelTabla);
        
        // tabla productos
        String[] columnas = {"ID", "Descripción", "Precio", "Stock Actual"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tablaProductos.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(tablaProductos);
        scrollPane.setBounds(10, 10, 480, 160);
        panelTabla.add(scrollPane);
        
        // panel stock
        JPanel panelStock = new JPanel();
        panelStock.setBackground(new Color(255, 255, 255));
        panelStock.setBounds(50, 260, 500, 140);
        panelStock.setLayout(null);
        contentPane.add(panelStock);
        
        JLabel lblSeleccionar = new JLabel("Producto:");
        lblSeleccionar.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblSeleccionar.setBounds(20, 20, 160, 25);
        panelStock.add(lblSeleccionar);
        
        cmbProductos = new JComboBox<>();
        cmbProductos.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cmbProductos.setBounds(180, 17, 300, 30);
        panelStock.add(cmbProductos);
        
        // listener stock actual
        cmbProductos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarStockActual();
            }
        });
        
        JLabel lblActual = new JLabel("Stock actual:");
        lblActual.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblActual.setBounds(20, 60, 120, 25);
        panelStock.add(lblActual);
        
        lblStockActual = new JLabel("0 unidades");
        lblStockActual.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblStockActual.setForeground(new Color(0, 100, 0));
        lblStockActual.setBounds(150, 60, 120, 25);
        panelStock.add(lblStockActual);
        
        JLabel lblCantidad = new JLabel("Cantidad a agregar:");
        lblCantidad.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblCantidad.setBounds(20, 100, 150, 25);
        panelStock.add(lblCantidad);
        
        txtCantidad = new JTextField();
        txtCantidad.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtCantidad.setBounds(180, 97, 100, 30);
        panelStock.add(txtCantidad);
        
        // btn agregar
        JButton btnAgregar = new JButton("＋ agregar");
        btnAgregar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnAgregar.setBackground(new Color(70, 130, 180));
        btnAgregar.setFocusPainted(false);
        btnAgregar.setBounds(200, 420, 200, 40);
        btnAgregar.setFocusPainted(false);
        contentPane.add(btnAgregar);
        
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarStock();
            }
        });
        
        // btn volver
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 470, 130, 35);
        btnVolver.setFocusPainted(false);
        contentPane.add(btnVolver);
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                volver();
            }
        });
        
        // cargar
        cargarProductos();
    }
    
    // cargar productos
    private void cargarProductos() {
        // Limpiar tabla y combo
        modeloTabla.setRowCount(0);
        cmbProductos.removeAllItems();
        
        ArrayList<Producto> productos = AlmacenDatos.obtenerInstancia().obtenerProductos();
        
        for (Producto p : productos) {
            // Agregar a tabla
            Object[] fila = {p.getId(), p.getDescripcion(), String.format("$%.2f", p.getPrecio()), p.getStock()};
            modeloTabla.addRow(fila);
            
            // Agregar a combo
            cmbProductos.addItem(p.getId() + " - " + p.getDescripcion());
        }
        
        if (cmbProductos.getItemCount() > 0) {
            mostrarStockActual();
        }
    }
    
    // mostrar stock
    private void mostrarStockActual() {
        if (cmbProductos.getSelectedItem() == null) {
            lblStockActual.setText("0 unidades");
            return;
        }
        
        String seleccion = (String) cmbProductos.getSelectedItem();
        int id = Integer.parseInt(seleccion.split(" - ")[0]);
        
        Producto producto = AlmacenDatos.obtenerInstancia().buscarProductoPorId(id);
        
        if (producto != null) {
            lblStockActual.setText(producto.getStock() + " unidades");
        }
    }
    
    /**
     * Agrega stock al producto seleccionado
     */
    private void agregarStock() {
        if (cmbProductos.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, 
                "No hay productos disponibles", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String cantidadStr = txtCantidad.getText().trim();
        
        if (!Validador.esNumeroEntero(cantidadStr)) {
            JOptionPane.showMessageDialog(this, 
                "La cantidad debe ser un número entero válido", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtCantidad.requestFocus();
            return;
        }
        
        int cantidad = Validador.parsearEntero(cantidadStr);
        
        if (!Validador.esPositivo(cantidad)) {
            JOptionPane.showMessageDialog(this, 
                "La cantidad debe ser > 0", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtCantidad.requestFocus();
            return;
        }
        
        String seleccion = (String) cmbProductos.getSelectedItem();
        int id = Integer.parseInt(seleccion.split(" - ")[0]);
        
        boolean agregado = AlmacenDatos.obtenerInstancia().agregarStock(id, cantidad);
        
        if (agregado) {
            Producto producto = AlmacenDatos.obtenerInstancia().buscarProductoPorId(id);
            JOptionPane.showMessageDialog(this, 
                "Stock agregado.\nNuevo stock: " + producto.getStock() + " unidades", 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE);
            txtCantidad.setText("");
            cargarProductos();
        } else {
            JOptionPane.showMessageDialog(this, 
                "No se pudo agregar el stock", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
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
