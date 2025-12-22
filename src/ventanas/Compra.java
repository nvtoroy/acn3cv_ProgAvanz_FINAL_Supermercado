package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import datos.AlmacenDatos;
import entidades.Cliente;
import entidades.DetalleTicket;
import entidades.Producto;
import entidades.Ticket;
import utilidades.Validador;

// ventana compra
public class Compra extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaProductos;
    private DefaultTableModel modeloTablaProductos;
    private JTable tablaCarrito;
    private DefaultTableModel modeloTablaCarrito;
    private JTextField txtDniCliente;
    private JTextField txtNombreCliente;
    private JTextField txtApellidoCliente;
    private JTextField txtTelefonoCliente;
    private JTextField txtBuscar;
    private JRadioButton rbDebito;
    private JRadioButton rbEfectivo;
    private JLabel lblTotal;
    
    private JFrame ventanaAnterior;
    
    private ArrayList<Producto> productosDisponibles;
    private ArrayList<Producto> todosProductos;
    private Map<Integer, Integer> carrito; // productoId -> cantidad

    // constructor
    public Compra(JFrame anterior) {
        this.ventanaAnterior = anterior;
        this.carrito = new HashMap<>();
        
        setTitle("Supermercado - Realizar compra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 850, 815);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("Realizar compra");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 10, 750, 35);
        contentPane.add(lblTitulo);
        
        // ============ Panel datos del cliente ============
        JPanel panelCliente = new JPanel();
        panelCliente.setBackground(new Color(255, 255, 255));
        panelCliente.setBounds(50, 50, 750, 100);
        panelCliente.setLayout(null);
        contentPane.add(panelCliente);
        
        JLabel lblDatosCliente = new JLabel("Datos del cliente");
        lblDatosCliente.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblDatosCliente.setBounds(15, 10, 150, 20);
        panelCliente.add(lblDatosCliente);
        
        // boton limpiar en el encabezado
        JButton btnLimpiarCliente = new JButton("🔄");
        btnLimpiarCliente.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnLimpiarCliente.setBackground(new Color(255, 165, 0));
        btnLimpiarCliente.setFocusPainted(false);
        btnLimpiarCliente.setToolTipText("Limpiar datos del cliente");
        btnLimpiarCliente.setBounds(680, 8, 50, 25);
        panelCliente.add(btnLimpiarCliente);
        
        btnLimpiarCliente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarDatosCliente();
            }
        });
        
        // COLUMNA 1 - izquierda
        // DNI
        JLabel lblDni = new JLabel("DNI*:");
        lblDni.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblDni.setBounds(40, 45, 70, 20);
        panelCliente.add(lblDni);
        
        txtDniCliente = new JTextField();
        txtDniCliente.setFont(new Font("Tahoma", Font.PLAIN, 12));
        txtDniCliente.setBounds(110, 43, 230, 25);
        panelCliente.add(txtDniCliente);
        
        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNombre.setBounds(40, 73, 70, 20);
        panelCliente.add(lblNombre);
        
        txtNombreCliente = new JTextField();
        txtNombreCliente.setFont(new Font("Tahoma", Font.PLAIN, 12));
        txtNombreCliente.setBounds(110, 71, 230, 25);
        panelCliente.add(txtNombreCliente);
        
        // COLUMNA 2 - derecha
        // Teléfono
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblTelefono.setBounds(400, 45, 70, 20);
        panelCliente.add(lblTelefono);
        
        txtTelefonoCliente = new JTextField();
        txtTelefonoCliente.setFont(new Font("Tahoma", Font.PLAIN, 12));
        txtTelefonoCliente.setBounds(470, 43, 230, 25);
        panelCliente.add(txtTelefonoCliente);
        
        // Apellido
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblApellido.setBounds(400, 73, 70, 20);
        panelCliente.add(lblApellido);
        
        txtApellidoCliente = new JTextField();
        txtApellidoCliente.setFont(new Font("Tahoma", Font.PLAIN, 12));
        txtApellidoCliente.setBounds(470, 71, 230, 25);
        panelCliente.add(txtApellidoCliente);
        
        // ============ Panel buscar producto ============
        JPanel panelBuscar = new JPanel();
        panelBuscar.setBackground(new Color(255, 255, 255));
        panelBuscar.setBounds(50, 160, 750, 60);
        panelBuscar.setLayout(null);
        contentPane.add(panelBuscar);
        
        JLabel lblBuscar = new JLabel("Buscar producto:");
        lblBuscar.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblBuscar.setBounds(15, 18, 130, 25);
        panelBuscar.add(lblBuscar);
        
        txtBuscar = new JTextField();
        txtBuscar.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtBuscar.setBounds(145, 18, 460, 25);
        panelBuscar.add(txtBuscar);
        
        // boton buscar
        JButton btnBuscar = new JButton("🔎");
        btnBuscar.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnBuscar.setBackground(new Color(70, 130, 180));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBounds(625, 18, 50, 25);
        panelBuscar.add(btnBuscar);
        
        // boton actualizar lista
        JButton btnActualizar = new JButton("🔄");
        btnActualizar.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnActualizar.setBackground(new Color(255, 165, 0));
        btnActualizar.setFocusPainted(false);
        btnActualizar.setToolTipText("Actualizar lista");
        btnActualizar.setBounds(680, 18, 50, 25);
        panelBuscar.add(btnActualizar);
        
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cargarProductos();
                txtBuscar.setText("");
            }
        });
        
        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarProductos();
            }
        });
        
        // enter para buscar
        txtBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarProductos();
            }
        });
        
        // ============ Panel de productos disponibles ============
        JPanel panelProductos = new JPanel();
        panelProductos.setBackground(new Color(255, 255, 255));
        panelProductos.setBounds(50, 230, 750, 220);
        panelProductos.setLayout(null);
        contentPane.add(panelProductos);
        
        JLabel lblProductos = new JLabel("Productos disponibles");
        lblProductos.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblProductos.setBounds(15, 10, 300, 20);
        panelProductos.add(lblProductos);
        
        // tabla productos
        String[] columnasProductos = {"ID", "Descripción", "Precio", "Stock", "Agregar"};
        modeloTablaProductos = new DefaultTableModel(columnasProductos, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaProductos = new JTable(modeloTablaProductos);
        tablaProductos.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tablaProductos.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        tablaProductos.setRowHeight(30);
        
        // configurar ancho de columnas
        tablaProductos.getColumnModel().getColumn(0).setPreferredWidth(40);
        tablaProductos.getColumnModel().getColumn(0).setMaxWidth(60);
        tablaProductos.getColumnModel().getColumn(1).setPreferredWidth(300);
        tablaProductos.getColumnModel().getColumn(2).setPreferredWidth(80);
        tablaProductos.getColumnModel().getColumn(3).setPreferredWidth(60);
        tablaProductos.getColumnModel().getColumn(4).setPreferredWidth(80);
        
        JScrollPane scrollPaneProductos = new JScrollPane(tablaProductos);
        scrollPaneProductos.setBounds(15, 35, 720, 170);
        panelProductos.add(scrollPaneProductos);
        
        // ============ Panel carrito de compras ============
        JPanel panelCarrito = new JPanel();
        panelCarrito.setBackground(new Color(255, 255, 255));
        panelCarrito.setBounds(50, 460, 750, 180);
        panelCarrito.setLayout(null);
        contentPane.add(panelCarrito);
        
        JLabel lblCarrito = new JLabel("Carrito de compras");
        lblCarrito.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblCarrito.setBounds(15, 10, 300, 20);
        panelCarrito.add(lblCarrito);
        
        // boton limpiar carrito
        JButton btnLimpiarCarrito = new JButton("❌");
        btnLimpiarCarrito.setFont(new Font("Tahoma", Font.BOLD, 16));
        btnLimpiarCarrito.setBackground(new Color(255, 140, 0));
        btnLimpiarCarrito.setFocusPainted(false);
        btnLimpiarCarrito.setBounds(680, 8, 50, 25);
        panelCarrito.add(btnLimpiarCarrito);
        
        btnLimpiarCarrito.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarCarrito();
            }
        });
        
        // tabla carrito
        String[] columnasCarrito = {"ID", "Descripción", "Precio", "Cantidad", "Eliminar"};
        modeloTablaCarrito = new DefaultTableModel(columnasCarrito, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaCarrito = new JTable(modeloTablaCarrito);
        tablaCarrito.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tablaCarrito.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        tablaCarrito.setRowHeight(30);
        
        // configurar ancho de columnas
        tablaCarrito.getColumnModel().getColumn(0).setPreferredWidth(40);
        tablaCarrito.getColumnModel().getColumn(0).setMaxWidth(60);
        tablaCarrito.getColumnModel().getColumn(1).setPreferredWidth(300);
        tablaCarrito.getColumnModel().getColumn(2).setPreferredWidth(80);
        tablaCarrito.getColumnModel().getColumn(3).setPreferredWidth(80);
        tablaCarrito.getColumnModel().getColumn(4).setPreferredWidth(80);
        
        JScrollPane scrollPaneCarrito = new JScrollPane(tablaCarrito);
        scrollPaneCarrito.setBounds(15, 38, 720, 130);
        panelCarrito.add(scrollPaneCarrito);
        
        // ============ Panel de pago y total ============
        JPanel panelPago = new JPanel();
        panelPago.setBackground(new Color(255, 255, 255));
        panelPago.setBounds(50, 650, 750, 60);
        panelPago.setLayout(null);
        contentPane.add(panelPago);
        
        JLabel lblFormaPago = new JLabel("Forma de pago:");
        lblFormaPago.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblFormaPago.setBounds(15, 18, 130, 25);
        panelPago.add(lblFormaPago);
        
        rbDebito = new JRadioButton("Débito");
        rbDebito.setFont(new Font("Tahoma", Font.PLAIN, 14));
        rbDebito.setBackground(new Color(255, 255, 255));
        rbDebito.setBounds(150, 18, 80, 25);
        panelPago.add(rbDebito);
        
        rbEfectivo = new JRadioButton("Efectivo (10% desc.)");
        rbEfectivo.setFont(new Font("Tahoma", Font.PLAIN, 14));
        rbEfectivo.setBackground(new Color(255, 255, 255));
        rbEfectivo.setBounds(240, 18, 180, 25);
        panelPago.add(rbEfectivo);
        
        ButtonGroup grupoPago = new ButtonGroup();
        grupoPago.add(rbDebito);
        grupoPago.add(rbEfectivo);
        rbDebito.setSelected(true);
        
        // listener forma pago
        rbDebito.addActionListener(e -> calcularTotal());
        rbEfectivo.addActionListener(e -> calcularTotal());
        
        JLabel lblTotalTexto = new JLabel("TOTAL:");
        lblTotalTexto.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblTotalTexto.setBounds(530, 15, 80, 30);
        panelPago.add(lblTotalTexto);
        
        lblTotal = new JLabel("$0.00");
        lblTotal.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTotal.setForeground(new Color(25, 25, 112));
        lblTotal.setBounds(620, 15, 120, 30);
        panelPago.add(lblTotal);
        
        // ============ Botones ============
        JButton btnComprar = new JButton("REALIZAR COMPRA");
        btnComprar.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnComprar.setBackground(new Color(70, 130, 180));
        btnComprar.setFocusPainted(false);
        btnComprar.setBounds(325, 725, 200, 40);
        contentPane.add(btnComprar);
        
        btnComprar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                realizarCompra();
            }
        });
        
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 725, 100, 35);
        contentPane.add(btnVolver);
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                volver();
            }
        });
        
        // listeners para tablas
        configurarListenersTablas();
        
        // cargar productos
        cargarProductos();
    }
    
    // configurar listeners
    private void configurarListenersTablas() {
        // click en productos disponibles para agregar
        tablaProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = tablaProductos.getSelectedRow();
                int columna = tablaProductos.getSelectedColumn();
                
                // solo si click en columna Agregar (columna 4) o en cualquier otra celda
                if (fila >= 0 && fila < productosDisponibles.size()) {
                    agregarAlCarrito(fila);
                }
            }
        });
        
        // click en carrito para modificar/eliminar
        tablaCarrito.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = tablaCarrito.getSelectedRow();
                int columna = tablaCarrito.getSelectedColumn();
                
                if (fila >= 0) {
                    // si click en columna accion (eliminar)
                    if (columna == 4) {
                        eliminarDelCarrito(fila);
                    } else {
                        // modificar cantidad
                        modificarCantidadCarrito(fila);
                    }
                }
            }
        });
    }
    
    // cargar todos los productos
    private void cargarProductos() {
        todosProductos = AlmacenDatos.obtenerInstancia().obtenerProductosConStock();
        productosDisponibles = new ArrayList<>(todosProductos);
        actualizarTablaProductos();
    }
    
    // actualizar tabla productos
    private void actualizarTablaProductos() {
        modeloTablaProductos.setRowCount(0);
        
        for (Producto p : productosDisponibles) {
            Object[] fila = {
                p.getId(), 
                p.getDescripcion(), 
                String.format("$%.2f", p.getPrecio()), 
                p.getStock(),
                "➕"
            };
            modeloTablaProductos.addRow(fila);
        }
    }
    
    // buscar productos
    private void buscarProductos() {
        String termino = txtBuscar.getText().trim();
        
        if (termino.isEmpty()) {
            // mostrar todos
            productosDisponibles = new ArrayList<>(todosProductos);
        } else {
            // normalizar termino (sin acentos, minusculas)
            String terminoNormalizado = normalizarTexto(termino);
            
            productosDisponibles = new ArrayList<>();
            for (Producto p : todosProductos) {
                String descripcionNormalizada = normalizarTexto(p.getDescripcion());
                if (descripcionNormalizada.contains(terminoNormalizado)) {
                    productosDisponibles.add(p);
                }
            }
        }
        
        actualizarTablaProductos();
    }
    
    // normalizar texto (sin acentos, minusculas)
    private String normalizarTexto(String texto) {
        String normalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);
        normalizado = normalizado.replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
        return normalizado.toLowerCase();
    }
    
    // agregar producto al carrito
    private void agregarAlCarrito(int fila) {
        Producto producto = productosDisponibles.get(fila);
        
        // obtener cantidad actual en carrito
        int cantidadActual = carrito.getOrDefault(producto.getId(), 0);
        
        String input = JOptionPane.showInputDialog(
            this,
            "Ingresá cantidad:\nDisponible: " + producto.getStock() + 
            (cantidadActual > 0 ? "\nEn carrito: " + cantidadActual : ""),
            "Seleccionar cantidad",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input != null && !input.trim().isEmpty()) {
            try {
                int cantidad = Integer.parseInt(input.trim());
                if (cantidad < 0) {
                    JOptionPane.showMessageDialog(this, 
                        "La cantidad no puede ser negativa", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } else if (cantidad == 0) {
                    // eliminar del carrito
                    carrito.remove(producto.getId());
                } else if (cantidad > producto.getStock()) {
                    JOptionPane.showMessageDialog(this, 
                        "Stock insuficiente. Máximo disponible: " + producto.getStock(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    carrito.put(producto.getId(), cantidad);
                }
                actualizarTablaCarrito();
                calcularTotal();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Ingresá un número", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // modificar cantidad en carrito
    private void modificarCantidadCarrito(int fila) {
        // obtener id del producto de la fila
        int productoid = (Integer) modeloTablaCarrito.getValueAt(fila, 0);
        
        // buscar producto
        Producto producto = null;
        for (Producto p : todosProductos) {
            if (p.getId() == productoid) {
                producto = p;
                break;
            }
        }
        
        if (producto != null) {
            int cantidadActual = carrito.get(producto.getId());
            
            String input = JOptionPane.showInputDialog(
                this,
                "Modificar cantidad:\nDisponible: " + producto.getStock() + 
                "\nActual: " + cantidadActual,
                "Modificar cantidad",
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (input != null && !input.trim().isEmpty()) {
                try {
                    int cantidad = Integer.parseInt(input.trim());
                    if (cantidad < 0) {
                        JOptionPane.showMessageDialog(this, 
                            "La cantidad no puede ser negativa", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    } else if (cantidad == 0) {
                        // eliminar
                        carrito.remove(producto.getId());
                    } else if (cantidad > producto.getStock()) {
                        JOptionPane.showMessageDialog(this, 
                            "Stock insuficiente. Máximo disponible: " + producto.getStock(), 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        carrito.put(producto.getId(), cantidad);
                    }
                    actualizarTablaCarrito();
                    calcularTotal();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, 
                        "Ingresá un número", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    // eliminar del carrito
    private void eliminarDelCarrito(int fila) {
        int productoId = (Integer) modeloTablaCarrito.getValueAt(fila, 0);
        int opcion = JOptionPane.showConfirmDialog(this, 
            "Eliminar este producto del carrito?", 
            "Confirmar", 
            JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            carrito.remove(productoId);
            actualizarTablaCarrito();
            calcularTotal();
        }
    }
    
    // actualizar tabla carrito
    private void actualizarTablaCarrito() {
        modeloTablaCarrito.setRowCount(0);
        
        for (Map.Entry<Integer, Integer> entry : carrito.entrySet()) {
            int productoId = entry.getKey();
            int cantidad = entry.getValue();
            
            // buscar producto
            for (Producto p : todosProductos) {
                if (p.getId() == productoId) {
                    Object[] fila = {
                        p.getId(),
                        p.getDescripcion(),
                        String.format("$%.2f", p.getPrecio()),
                        cantidad,
                        "❌"
                    };
                    modeloTablaCarrito.addRow(fila);
                    break;
                }
            }
        }
    }
    
    // limpiar carrito
    private void limpiarCarrito() {
        if (carrito.isEmpty()) {
            return;
        }
        
        int opcion = JOptionPane.showConfirmDialog(this, 
            "Vaciar todo el carrito?", 
            "Confirmar", 
            JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            carrito.clear();
            actualizarTablaCarrito();
            calcularTotal();
        }
    }
    
    // limpiar datos cliente
    private void limpiarDatosCliente() {
        txtDniCliente.setText("");
        txtNombreCliente.setText("");
        txtApellidoCliente.setText("");
        txtTelefonoCliente.setText("");
    }
    
    // calcular total
    private void calcularTotal() {
        double subtotal = 0;
        
        for (Map.Entry<Integer, Integer> entry : carrito.entrySet()) {
            int productoId = entry.getKey();
            int cantidad = entry.getValue();
            
            for (Producto p : todosProductos) {
                if (p.getId() == productoId) {
                    subtotal += p.getPrecio() * cantidad;
                    break;
                }
            }
        }
        
        double total = subtotal;
        if (rbEfectivo.isSelected()) {
            total = subtotal * 0.90; // 10% descuento
        }
        
        lblTotal.setText(String.format("$%.2f", total));
    }
    
    // realizar compra
    private void realizarCompra() {
        // validar DNI (obligatorio)
        String dni = txtDniCliente.getText().trim();
        
        if (Validador.estaVacio(dni)) {
            JOptionPane.showMessageDialog(this, 
                "El DNI es obligatorio", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDniCliente.requestFocus();
            return;
        }
        
        if (!Validador.esSoloNumeros(dni)) {
            JOptionPane.showMessageDialog(this, 
                "El DNI solo puede contener números positivos", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDniCliente.requestFocus();
            return;
        }
        
        if (dni.length() < 8) {
            JOptionPane.showMessageDialog(this, 
                "El DNI debe tener al menos 8 dígitos", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDniCliente.requestFocus();
            return;
        }
        
        // datos opcionales
        String nombre = txtNombreCliente.getText().trim();
        String apellido = txtApellidoCliente.getText().trim();
        String telefono = txtTelefonoCliente.getText().trim();
        
        // validar si se ingresaron
        if (!nombre.isEmpty() && !Validador.esValidoNombre(nombre)) {
            JOptionPane.showMessageDialog(this, 
                "El nombre debe contener solo letras (mínimo 2 caracteres)", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtNombreCliente.requestFocus();
            return;
        }
        
        if (!apellido.isEmpty() && !Validador.esValidoNombre(apellido)) {
            JOptionPane.showMessageDialog(this, 
                "El apellido debe contener solo letras (mínimo 2 caracteres)", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtApellidoCliente.requestFocus();
            return;
        }
        
        if (!telefono.isEmpty() && !Validador.esValidoTelefono(telefono)) {
            JOptionPane.showMessageDialog(this, 
                "El teléfono debe contener al menos 8 números", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtTelefonoCliente.requestFocus();
            return;
        }
        
        // ver que haya productos en carrito
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Debés agregar al menos un producto al carrito.\nHacé clic en la fila del producto para seleccionar la cantidad.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // crear cliente
        Cliente cliente = new Cliente(dni, nombre, apellido, telefono);
        
        // crear ticket
        String formaPago = rbEfectivo.isSelected() ? "Efectivo" : "Débito";
        Ticket ticket = new Ticket(cliente, formaPago);
        
        // agregar productos y bajar stock
        for (Map.Entry<Integer, Integer> entry : carrito.entrySet()) {
            int productoId = entry.getKey();
            int cantidad = entry.getValue();
            
            // buscar producto
            Producto producto = null;
            for (Producto p : todosProductos) {
                if (p.getId() == productoId) {
                    producto = p;
                    break;
                }
            }
            
            if (producto != null) {
                // verificar stock
                if (cantidad > producto.getStock()) {
                    JOptionPane.showMessageDialog(this, 
                        "Stock insuficiente para " + producto.getDescripcion(), 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                DetalleTicket detalle = new DetalleTicket(producto, cantidad);
                ticket.agregarDetalle(detalle);
            }
        }
        
        // guardar ticket (esto también actualiza el stock en la BD)
        int ticketId = AlmacenDatos.obtenerInstancia().registrarTicket(ticket);
        
        if (ticketId <= 0) {
            JOptionPane.showMessageDialog(this, 
                "Error al procesar la compra. Por favor, intentá de nuevo.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // actualizar lista de productos (el stock cambió)
        cargarProductos();
        
        // mostrar ticket
        VistaTicket vistaTicket = new VistaTicket(this, ventanaAnterior, ticket);
        vistaTicket.setVisible(true);
        this.setVisible(false);
    }
    
    // volver
    private void volver() {
        if (ventanaAnterior != null) {
            ventanaAnterior.setVisible(true);
        }
        this.dispose();
    }
}
