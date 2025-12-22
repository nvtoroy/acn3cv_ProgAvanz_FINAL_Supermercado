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
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import datos.AlmacenDatos;
import entidades.Producto;

// ventana eliminar producto
public class EliminarProducto extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> cmbProductos;
    
    private JFrame ventanaAnterior;

    // constructor
    public EliminarProducto(JFrame anterior) {
        this.ventanaAnterior = anterior;
        
        setTitle("Supermercado - Eliminar producto");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("Eliminar producto");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 15, 500, 35);
        contentPane.add(lblTitulo);
        
        // panel tabla
        JPanel panelTabla = new JPanel();
        panelTabla.setBackground(new Color(255, 255, 255));
        panelTabla.setBounds(50, 60, 500, 200);
        panelTabla.setLayout(null);
        contentPane.add(panelTabla);
        
        // tabla productos
        String[] columnas = {"ID", "Descripción", "Precio", "Stock"};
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
        scrollPane.setBounds(10, 10, 480, 180);
        panelTabla.add(scrollPane);
        
        // panel seleccion
        JPanel panelSeleccion = new JPanel();
        panelSeleccion.setBackground(new Color(255, 255, 255));
        panelSeleccion.setBounds(50, 280, 500, 80);
        panelSeleccion.setLayout(null);
        contentPane.add(panelSeleccion);
        
        JLabel lblSeleccionar = new JLabel("Producto:");
        lblSeleccionar.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblSeleccionar.setBounds(20, 25, 160, 25);
        panelSeleccion.add(lblSeleccionar);
        
        cmbProductos = new JComboBox<>();
        cmbProductos.setFont(new Font("Tahoma", Font.PLAIN, 13));
        cmbProductos.setBounds(180, 22, 300, 30);
        panelSeleccion.add(cmbProductos);
        
        // btn eliminar
        JButton btnEliminar = new JButton("eliminar");
        btnEliminar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnEliminar.setBackground(new Color(178, 34, 34));
        btnEliminar.setFocusPainted(false);
        btnEliminar.setBounds(200, 380, 200, 40);
        btnEliminar.setFocusPainted(false);
        contentPane.add(btnEliminar);
        
        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminarProducto();
            }
        });
        
        // btn volver
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 430, 130, 35);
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
    }
    
    // eliminar
    private void eliminarProducto() {
        if (cmbProductos.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, 
                "No hay productos para eliminar", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String seleccion = (String) cmbProductos.getSelectedItem();
        int id = Integer.parseInt(seleccion.split(" - ")[0]);
        
        Producto producto = AlmacenDatos.obtenerInstancia().buscarProductoPorId(id);
        
        if (producto == null) {
            JOptionPane.showMessageDialog(this, 
                "El producto no existe", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int opcion = JOptionPane.showConfirmDialog(this, 
            "Estás seguro?\n" + producto.getDescripcion(), 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (opcion == JOptionPane.YES_OPTION) {
            boolean eliminado = AlmacenDatos.obtenerInstancia().eliminarProducto(id);
            
            if (eliminado) {
                JOptionPane.showMessageDialog(this, 
                    "Producto eliminado", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se pudo eliminar el producto", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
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
