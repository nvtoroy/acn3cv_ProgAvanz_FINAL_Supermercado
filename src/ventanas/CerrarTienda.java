package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import datos.AlmacenDatos;
import entidades.Ticket;

// ventana cierre
public class CerrarTienda extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextArea txtResumen;
    private JLabel lblRecaudacionTotal;
    private JFrame ventanaAnterior;

    // constructor
    public CerrarTienda(JFrame anterior) {
        this.ventanaAnterior = anterior;
        
        setTitle("Supermercado - Cierre de tienda");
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
        JLabel lblTitulo = new JLabel("CIERRE DE TIENDA");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(139, 0, 0));
        lblTitulo.setBounds(50, 20, 500, 40);
        contentPane.add(lblTitulo);
        
        JLabel lblSubtitulo = new JLabel("Resumen de ventas del día");
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Tahoma", Font.ITALIC, 14));
        lblSubtitulo.setForeground(new Color(70, 130, 180));
        lblSubtitulo.setBounds(50, 60, 500, 25);
        contentPane.add(lblSubtitulo);
        
        // panel stats
        JPanel panelStats = new JPanel();
        panelStats.setBackground(new Color(255, 255, 255));
        panelStats.setBounds(50, 95, 500, 80);
        panelStats.setLayout(null);
        contentPane.add(panelStats);
        
        JLabel lblRecaudacionTexto = new JLabel("RECAUDACIÓN TOTAL:");
        lblRecaudacionTexto.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblRecaudacionTexto.setBounds(30, 25, 230, 30);
        panelStats.add(lblRecaudacionTexto);
        
        lblRecaudacionTotal = new JLabel("$0.00");
        lblRecaudacionTotal.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblRecaudacionTotal.setForeground(new Color(0, 128, 0));
        lblRecaudacionTotal.setBounds(270, 20, 200, 40);
        panelStats.add(lblRecaudacionTotal);
        
        // area resumen
        JLabel lblDetalleVentas = new JLabel("Detalle de ventas:");
        lblDetalleVentas.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblDetalleVentas.setBounds(50, 185, 200, 25);
        contentPane.add(lblDetalleVentas);
        
        txtResumen = new JTextArea();
        txtResumen.setFont(new Font("Courier New", Font.PLAIN, 11));
        txtResumen.setEditable(false);
        txtResumen.setBackground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(txtResumen);
        scrollPane.setBounds(50, 215, 500, 230);
        contentPane.add(scrollPane);
        
        // btn volver
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 460, 150, 40);
        btnVolver.setFocusPainted(false);
        contentPane.add(btnVolver);
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                volver();
            }
        });
        
        // btn confirmar
        JButton btnConfirmarCierre = new JButton("confirmar cierre");
        btnConfirmarCierre.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnConfirmarCierre.setBackground(new Color(139, 0, 0));
        btnConfirmarCierre.setFocusPainted(false);
        btnConfirmarCierre.setBounds(400, 460, 150, 40);
        btnConfirmarCierre.setFocusPainted(false);
        contentPane.add(btnConfirmarCierre);
        
        btnConfirmarCierre.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                confirmarCierre();
            }
        });
        
        // cargar
        cargarResumen();
    }
    
    // cargar resumen
    private void cargarResumen() {
        AlmacenDatos almacen = AlmacenDatos.obtenerInstancia();
        
        // recaudacion
        double recaudacion = almacen.obtenerRecaudacionDia();
        lblRecaudacionTotal.setText(String.format("$%.2f", recaudacion));
        
        // tickets del dia
        ArrayList<Ticket> tickets = almacen.obtenerTicketsDelDia();
        
        if (tickets.isEmpty()) {
            txtResumen.setText("No se realizaron ventas hoy.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("═══════════════════════════════════════════════════\n");
            sb.append("         RESUMEN DE VENTAS DEL DÍA                \n");
            sb.append("═══════════════════════════════════════════════════\n\n");
            
            int numeroVenta = 1;
            for (Ticket ticket : tickets) {
                sb.append("───────────────────────────────────────────────────\n");
                sb.append(String.format(" VENTA #%d\n", numeroVenta++));
                sb.append("───────────────────────────────────────────────────\n");
                sb.append(String.format(" Cliente: %s %s\n", 
                    ticket.getCliente().getNombre(), 
                    ticket.getCliente().getApellido()));
                sb.append(String.format(" Forma de pago: %s\n", ticket.getFormaPago()));
                sb.append(String.format(" Total: $%.2f\n", ticket.getTotal()));
                sb.append(String.format(" Cantidad de productos: %d\n", 
                    ticket.getDetalles().size()));
                sb.append("\n");
            }
            
            sb.append("═══════════════════════════════════════════════════\n");
            sb.append(String.format(" VENTAS TOTALES: %d\n", tickets.size()));
            sb.append(String.format(" RECAUDACIÓN: $%.2f\n", recaudacion));
            sb.append("═══════════════════════════════════════════════════\n");
            
            txtResumen.setText(sb.toString());
        }
        
        // posicion inicial
        txtResumen.setCaretPosition(0);
    }
    
    // confirmar cierre
    private void confirmarCierre() {
        int opcion = JOptionPane.showConfirmDialog(this, 
            "Estás seguro?\n\n" +
            "Esto finalizará el día y se guardará el resumen de ventas.",
            "confirmar cierre",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (opcion == JOptionPane.YES_OPTION) {
            double recaudacion = AlmacenDatos.obtenerInstancia().obtenerRecaudacionDia();
            int cantidadVentas = AlmacenDatos.obtenerInstancia().obtenerTicketsDelDia().size();
            
            JOptionPane.showMessageDialog(this,
                "═════════════════════════════════════\n" +
                "         CIERRE CONFIRMADO          \n" +
                "═════════════════════════════════════\n\n" +
                "Ventas realizadas: " + cantidadVentas + "\n" +
                "Recaudación total: $" + String.format("%.2f", recaudacion) + "\n\n" +
                "¡Hasta mañana!",
                "Cierre exitoso",
                JOptionPane.INFORMATION_MESSAGE);
            
            // cerrar app
            System.exit(0);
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
