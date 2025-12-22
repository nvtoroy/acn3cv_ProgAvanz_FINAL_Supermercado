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

// ventana modificar precio
public class ModificarPrecio extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> cmbProductos;
    private JTextField txtNuevoPrecio;
    private JLabel lblPrecioActual;
    
    private JFrame ventanaAnterior;

    // constructor
    public ModificarPrecio(JFrame anterior) {
        this.ventanaAnterior = anterior;
        
        setTitle("Supermercado - Modificar precio");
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
        JLabel lblTitulo = new JLabel("Modificar precio de Producto");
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
        String[] columnas = {"ID", "Descripción", "Precio Actual", "Stock"};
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
        
        // panel modificar
        JPanel panelMod = new JPanel();
        panelMod.setBackground(new Color(255, 255, 255));
        panelMod.setBounds(50, 260, 500, 140);
        panelMod.setLayout(null);
        contentPane.add(panelMod);
        
        JLabel lblSeleccionar = new JLabel("Producto:");
        lblSeleccionar.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblSeleccionar.setBounds(20, 20, 160, 25);
        panelMod.add(lblSeleccionar);
        
        cmbProductos = new JComboBox<>();
        cmbProductos.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cmbProductos.setBounds(180, 17, 300, 30);
        panelMod.add(cmbProductos);
        
        // listener precio actual
        cmbProductos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarPrecioActual();
            }
        });
        
        JLabel lblActual = new JLabel("Precio actual:");
        lblActual.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblActual.setBounds(20, 60, 120, 25);
        panelMod.add(lblActual);
        
        lblPrecioActual = new JLabel("$0.00");
        lblPrecioActual.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblPrecioActual.setForeground(new Color(0, 100, 0));
        lblPrecioActual.setBounds(150, 60, 100, 25);
        panelMod.add(lblPrecioActual);
        
        JLabel lblNuevo = new JLabel("Nuevo precio ($):");
        lblNuevo.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNuevo.setBounds(20, 100, 140, 25);
        panelMod.add(lblNuevo);
        
        txtNuevoPrecio = new JTextField();
        txtNuevoPrecio.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtNuevoPrecio.setBounds(160, 97, 150, 30);
        panelMod.add(txtNuevoPrecio);
        
        // btn modificar
        JButton btnModificar = new JButton("modificar");
        btnModificar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnModificar.setBackground(new Color(255, 140, 0));
        btnModificar.setFocusPainted(false);
        btnModificar.setBounds(200, 420, 200, 40);
        btnModificar.setFocusPainted(false);
        contentPane.add(btnModificar);
        
        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modificarPrecio();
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
        // limpiar
        modeloTabla.setRowCount(0);
        cmbProductos.removeAllItems();
        
        ArrayList<Producto> productos = AlmacenDatos.obtenerInstancia().obtenerProductos();
        
        for (Producto p : productos) {
            // agregar tabla
            Object[] fila = {p.getId(), p.getDescripcion(), String.format("$%.2f", p.getPrecio()), p.getStock()};
            modeloTabla.addRow(fila);
            
            // agregar combo
            cmbProductos.addItem(p.getId() + " - " + p.getDescripcion());
        }
        
        if (cmbProductos.getItemCount() > 0) {
            mostrarPrecioActual();
        }
    }
    
    // mostrar precio
    private void mostrarPrecioActual() {
        if (cmbProductos.getSelectedItem() == null) {
            lblPrecioActual.setText("$0.00");
            return;
        }
        
        String seleccion = (String) cmbProductos.getSelectedItem();
        int id = Integer.parseInt(seleccion.split(" - ")[0]);
        
        Producto producto = AlmacenDatos.obtenerInstancia().buscarProductoPorId(id);
        
        if (producto != null) {
            lblPrecioActual.setText(String.format("$%.2f", producto.getPrecio()));
        }
    }
    
    /**
     * Modifica el precio del producto seleccionado
     */
    private void modificarPrecio() {
        if (cmbProductos.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, 
                "No hay productos para modificar", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String nuevoPrecioStr = txtNuevoPrecio.getText().trim();
        
        if (!Validador.esNumeroDecimal(nuevoPrecioStr)) {
            JOptionPane.showMessageDialog(this, 
                "El precio debe ser un número", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtNuevoPrecio.requestFocus();
            return;
        }
        
        double nuevoPrecio = Validador.parsearDecimal(nuevoPrecioStr);
        
        if (!Validador.esPositivo(nuevoPrecio)) {
            JOptionPane.showMessageDialog(this, 
                "El precio debe ser > 0", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtNuevoPrecio.requestFocus();
            return;
        }
        
        String seleccion = (String) cmbProductos.getSelectedItem();
        int id = Integer.parseInt(seleccion.split(" - ")[0]);
        
        boolean modificado = AlmacenDatos.obtenerInstancia().modificarPrecioProducto(id, nuevoPrecio);
        
        if (modificado) {
            JOptionPane.showMessageDialog(this, 
                "Precio modificado", 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE);
            txtNuevoPrecio.setText("");
            cargarProductos();
        } else {
            JOptionPane.showMessageDialog(this, 
                "No se pudo modificar el precio", 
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
