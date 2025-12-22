package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.Normalizer;
import java.util.ArrayList;

import javax.swing.JButton;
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
import utilidades.ConfiguracionRoles;
import utilidades.Validador;

// ventana gestion de productos
public class GestionProductos extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaProductos;
    private DefaultTableModel modeloTablaProductos;
    private JTextField txtBuscar;
    private JTextField txtDescripcion;
    private JTextField txtPrecio;
    private JTextField txtStockInicial;
    
    private JFrame ventanaAnterior;
    private boolean modoSoloLectura;
    
    private ArrayList<Producto> productosDisponibles;
    private ArrayList<Producto> todosProductos;

    // constructor (modo edición completo)
    public GestionProductos(JFrame anterior) {
        this(anterior, false);
    }
    
    // constructor con modo de solo lectura
    public GestionProductos(JFrame anterior, boolean soloLectura) {
        this.ventanaAnterior = anterior;
        this.modoSoloLectura = soloLectura;
        
        setTitle("Supermercado - Gestión de productos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Ajustar altura si es solo lectura (sin panel de agregar producto)
        int alturaVentana = modoSoloLectura ? 570 : 650;
        setBounds(100, 100, 850, alturaVentana);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("Gestión de productos");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 10, 750, 35);
        contentPane.add(lblTitulo);
        
        // ============ Panel buscar producto ============
        JPanel panelBuscar = new JPanel();
        panelBuscar.setBackground(new Color(255, 255, 255));
        panelBuscar.setBounds(50, 55, 750, 60);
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
        
        // ============ Panel de productos ============
        JPanel panelProductos = new JPanel();
        panelProductos.setBackground(new Color(255, 255, 255));
        // En modo solo lectura, el panel puede ser más alto ya que no hay panel de agregar
        int alturaPanel = modoSoloLectura ? 340 : 340;
        panelProductos.setBounds(50, 125, 750, alturaPanel);
        panelProductos.setLayout(null);
        contentPane.add(panelProductos);
        
        JLabel lblProductos = new JLabel("Lista de productos");
        lblProductos.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblProductos.setBounds(15, 10, 300, 20);
        panelProductos.add(lblProductos);
        
        // tabla productos - columnas diferentes según modo
        String[] columnasProductos;
        if (modoSoloLectura) {
            columnasProductos = new String[]{"ID", "Descripción", "Precio", "Stock"};
        } else {
            columnasProductos = new String[]{"ID", "Descripción", "Precio", "Stock", "Agregar", "Eliminar"};
        }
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
        tablaProductos.getColumnModel().getColumn(1).setPreferredWidth(modoSoloLectura ? 400 : 280);
        tablaProductos.getColumnModel().getColumn(2).setPreferredWidth(80);
        tablaProductos.getColumnModel().getColumn(3).setPreferredWidth(60);
        if (!modoSoloLectura) {
            tablaProductos.getColumnModel().getColumn(4).setPreferredWidth(70);
            tablaProductos.getColumnModel().getColumn(5).setPreferredWidth(70);
        }
        
        JScrollPane scrollPaneProductos = new JScrollPane(tablaProductos);
        scrollPaneProductos.setBounds(15, 38, 720, 290);
        panelProductos.add(scrollPaneProductos);
        
        // ============ Panel agregar nuevo producto ============
        // Solo mostrar en modo edición
        if (!modoSoloLectura) {
            JPanel panelNuevo = new JPanel();
            panelNuevo.setBackground(new Color(255, 255, 255));
            panelNuevo.setBounds(50, 475, 750, 70);
            panelNuevo.setLayout(null);
            contentPane.add(panelNuevo);
            
            JLabel lblNuevoProducto = new JLabel("Agregar nuevo producto");
            lblNuevoProducto.setFont(new Font("Tahoma", Font.BOLD, 14));
            lblNuevoProducto.setBounds(15, 8, 200, 20);
            panelNuevo.add(lblNuevoProducto);
            
            // Descripcion
            JLabel lblDescripcion = new JLabel("Descripción:");
            lblDescripcion.setFont(new Font("Tahoma", Font.BOLD, 12));
            lblDescripcion.setBounds(15, 38, 80, 20);
            panelNuevo.add(lblDescripcion);
            
            txtDescripcion = new JTextField();
            txtDescripcion.setFont(new Font("Tahoma", Font.PLAIN, 12));
            txtDescripcion.setBounds(95, 35, 200, 25);
            panelNuevo.add(txtDescripcion);
            
            // Precio
            JLabel lblPrecio = new JLabel("Precio ($):");
            lblPrecio.setFont(new Font("Tahoma", Font.BOLD, 12));
            lblPrecio.setBounds(310, 38, 70, 20);
            panelNuevo.add(lblPrecio);
            
            txtPrecio = new JTextField();
            txtPrecio.setFont(new Font("Tahoma", Font.PLAIN, 12));
            txtPrecio.setBounds(380, 35, 90, 25);
            panelNuevo.add(txtPrecio);
            
            // Stock inicial
            JLabel lblStockInicial = new JLabel("Stock inicial:");
            lblStockInicial.setFont(new Font("Tahoma", Font.BOLD, 12));
            lblStockInicial.setBounds(485, 38, 80, 20);
            panelNuevo.add(lblStockInicial);
            
            txtStockInicial = new JTextField();
            txtStockInicial.setFont(new Font("Tahoma", Font.PLAIN, 12));
            txtStockInicial.setBounds(565, 35, 70, 25);
            panelNuevo.add(txtStockInicial);
            
            // Boton agregar
            JButton btnAgregarNuevo = new JButton("＋");
            btnAgregarNuevo.setFont(new Font("Tahoma", Font.BOLD, 16));
            btnAgregarNuevo.setBackground(new Color(34, 139, 34));
            btnAgregarNuevo.setFocusPainted(false);
            btnAgregarNuevo.setBounds(645, 33, 95, 28);
            panelNuevo.add(btnAgregarNuevo);
            
            btnAgregarNuevo.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    agregarNuevoProducto();
                }
            });
        }
        
        // ============ Botones inferiores ============
        // Posición Y depende de si hay panel de agregar
        int posYVolver = modoSoloLectura ? 480 : 560;
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, posYVolver, 120, 35);
        contentPane.add(btnVolver);
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                volver();
            }
        });
        
        // configurar listeners de tabla
        configurarListenersTabla();
        
        // cargar productos
        cargarProductos();
    }
    
    // configurar listeners de tabla
    private void configurarListenersTabla() {
        // En modo solo lectura, no hay acciones en la tabla
        if (modoSoloLectura) {
            return;
        }
        
        tablaProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = tablaProductos.getSelectedRow();
                int columna = tablaProductos.getSelectedColumn();
                
                if (fila >= 0 && fila < productosDisponibles.size()) {
                    Producto producto = productosDisponibles.get(fila);
                    
                    switch (columna) {
                        case 1: // Descripción
                            editarDescripcion(producto);
                            break;
                        case 2: // Precio
                            editarPrecio(producto);
                            break;
                        case 3: // Stock
                            editarStock(producto);
                            break;
                        case 4: // Agregar stock
                            agregarStock(producto);
                            break;
                        case 5: // Eliminar
                            eliminarProducto(producto);
                            break;
                    }
                }
            }
        });
    }
    
    // cargar todos los productos
    private void cargarProductos() {
        todosProductos = AlmacenDatos.obtenerInstancia().obtenerProductos();
        productosDisponibles = new ArrayList<>(todosProductos);
        actualizarTablaProductos();
    }
    
    // actualizar tabla productos
    private void actualizarTablaProductos() {
        modeloTablaProductos.setRowCount(0);
        
        for (Producto p : productosDisponibles) {
            Object[] fila;
            if (modoSoloLectura) {
                fila = new Object[]{
                    p.getId(), 
                    p.getDescripcion(), 
                    String.format("$%.2f", p.getPrecio()), 
                    p.getStock()
                };
            } else {
                fila = new Object[]{
                    p.getId(), 
                    p.getDescripcion(), 
                    String.format("$%.2f", p.getPrecio()), 
                    p.getStock(),
                    "➕",
                    "❌"
                };
            }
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
    
    // ============ Dialogs de edición ============
    
    // editar descripcion
    private void editarDescripcion(Producto producto) {
        JTextField txtNuevaDescripcion = new JTextField(producto.getDescripcion());
        
        Object[] mensaje = {
            "Nueva descripción:",
            txtNuevaDescripcion
        };
        
        int resultado = JOptionPane.showConfirmDialog(
            this, 
            mensaje, 
            "Editar descripción", 
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        
        if (resultado == JOptionPane.OK_OPTION) {
            String nuevaDescripcion = txtNuevaDescripcion.getText().trim();
            
            // validar
            if (!Validador.esValidaDescripcion(nuevaDescripcion)) {
                JOptionPane.showMessageDialog(this, 
                    "La descripción debe tener al menos 3 caracteres sin caracteres especiales", 
                    "Error de validación", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // actualizar
            boolean actualizado = AlmacenDatos.obtenerInstancia().actualizarDescripcionProducto(producto.getId(), nuevaDescripcion);
            
            if (actualizado) {
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se pudo actualizar la descripción", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // editar precio
    private void editarPrecio(Producto producto) {
        JTextField txtNuevoPrecio = new JTextField(String.format("%.2f", producto.getPrecio()));
        
        Object[] mensaje = {
            "Nuevo precio ($):",
            txtNuevoPrecio
        };
        
        int resultado = JOptionPane.showConfirmDialog(
            this, 
            mensaje, 
            "Editar precio", 
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        
        if (resultado == JOptionPane.OK_OPTION) {
            String nuevoPrecioStr = txtNuevoPrecio.getText().trim();
            
            // validar
            if (!Validador.esNumeroDecimal(nuevoPrecioStr)) {
                JOptionPane.showMessageDialog(this, 
                    "El precio debe ser un número", 
                    "Error de validación", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double nuevoPrecio = Validador.parsearDecimal(nuevoPrecioStr);
            if (!Validador.esPositivo(nuevoPrecio)) {
                JOptionPane.showMessageDialog(this, 
                    "El precio debe ser > 0", 
                    "Error de validación", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // actualizar
            boolean actualizado = AlmacenDatos.obtenerInstancia().actualizarPrecioProducto(producto.getId(), nuevoPrecio);
            
            if (actualizado) {
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se pudo actualizar el precio", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // editar stock (establecer nuevo valor)
    private void editarStock(Producto producto) {
        JTextField txtNuevoStock = new JTextField(String.valueOf(producto.getStock()));
        
        Object[] mensaje = {
            "Nuevo stock:",
            txtNuevoStock
        };
        
        int resultado = JOptionPane.showConfirmDialog(
            this, 
            mensaje, 
            "Editar stock", 
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        
        if (resultado == JOptionPane.OK_OPTION) {
            String nuevoStockStr = txtNuevoStock.getText().trim();
            
            // validar
            if (!Validador.esNumeroEntero(nuevoStockStr)) {
                JOptionPane.showMessageDialog(this, 
                    "El stock debe ser un número entero válido", 
                    "Error de validación", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int nuevoStock = Validador.parsearEntero(nuevoStockStr);
            if (!Validador.esNoNegativo(nuevoStock)) {
                JOptionPane.showMessageDialog(this, 
                    "El stock no puede ser negativo", 
                    "Error de validación", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // actualizar
            boolean actualizado = AlmacenDatos.obtenerInstancia().establecerStock(producto.getId(), nuevoStock);
            
            if (actualizado) {
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se pudo actualizar el stock", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // agregar stock (sumar al existente)
    private void agregarStock(Producto producto) {
        JTextField txtCantidad = new JTextField();
        
        Object[] mensaje = {
            "Stock actual:\n>>> " + producto.getStock(),
            "\nCantidad a agregar:",
            txtCantidad
        };
        
        int resultado = JOptionPane.showConfirmDialog(
            this, 
            mensaje, 
            "Agregar stock", 
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        
        if (resultado == JOptionPane.OK_OPTION) {
            String cantidadStr = txtCantidad.getText().trim();
            
            // validar
            if (!Validador.esNumeroEntero(cantidadStr)) {
                JOptionPane.showMessageDialog(this, 
                    "La cantidad debe ser un número entero válido", 
                    "Error de validación", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int cantidad = Validador.parsearEntero(cantidadStr);
            if (!Validador.esPositivo(cantidad)) {
                JOptionPane.showMessageDialog(this, 
                    "La cantidad debe ser > 0", 
                    "Error de validación", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // agregar
            boolean agregado = AlmacenDatos.obtenerInstancia().agregarStock(producto.getId(), cantidad);
            
            if (agregado) {
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se pudo agregar el stock", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // eliminar producto
    private void eliminarProducto(Producto producto) {
        Object[] mensaje = {
            "Vas a eliminar permanentemente el producto de la BD:\n\n>>> '" + producto.getDescripcion() + "'\n\n",
            "!!! Acción es irreversible !!!\n",
            "Estás seguro?"
        };
        
        int resultado = JOptionPane.showConfirmDialog(
            this, 
            mensaje, 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (resultado == JOptionPane.YES_OPTION) {
            boolean eliminado = AlmacenDatos.obtenerInstancia().eliminarProducto(producto.getId());
            
            if (eliminado) {
                cargarProductos();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se pudo eliminar el producto", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // agregar nuevo producto
    private void agregarNuevoProducto() {
        String descripcion = txtDescripcion.getText().trim();
        String precioStr = txtPrecio.getText().trim();
        String stockStr = txtStockInicial.getText().trim();
        
        // validar descripcion
        if (!Validador.esValidaDescripcion(descripcion)) {
            JOptionPane.showMessageDialog(this, 
                "La descripción debe tener al menos 3 caracteres sin caracteres especiales", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtDescripcion.requestFocus();
            return;
        }
        
        // validar precio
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
        
        // validar stock
        if (!Validador.esNumeroEntero(stockStr)) {
            JOptionPane.showMessageDialog(this, 
                "El stock debe ser un número entero válido", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtStockInicial.requestFocus();
            return;
        }
        
        int stock = Validador.parsearEntero(stockStr);
        if (!Validador.esNoNegativo(stock)) {
            JOptionPane.showMessageDialog(this, 
                "El stock no puede ser negativo", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            txtStockInicial.requestFocus();
            return;
        }
        
        // crear y agregar
        Producto nuevoProducto = new Producto(0, descripcion, precio, stock);
        AlmacenDatos.obtenerInstancia().agregarProducto(nuevoProducto);
        
        // Limpiar campos
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtStockInicial.setText("");
        txtDescripcion.requestFocus();
        
        // Actualizar tabla
        cargarProductos();
    }
    
    // volver
    private void volver() {
        if (ventanaAnterior != null) {
            ventanaAnterior.setVisible(true);
        }
        this.dispose();
    }
}
