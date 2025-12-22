package ventanas;

import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import datos.AlmacenDatos;
import entidades.*;

public class ComprasDelDia extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JFrame ventanaAnterior;
    private JTable tablaTickets;
    private DefaultTableModel modeloTablaTickets;
    private JLabel lblTotalCompras, lblClientesUnicos, lblPorDebito, lblPorEfectivo, lblSumaTotal;
    private ArrayList<Ticket> ticketsDelDia;

    public ComprasDelDia(JFrame anterior, Empleado empleado) {
        this.ventanaAnterior = anterior;
        this.ticketsDelDia = new ArrayList<>();
        
        setTitle("Supermercado - Compras del día");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 580);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // Titulo
        JLabel lblTitulo = new JLabel("Compras del día");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 10, 800, 35);
        contentPane.add(lblTitulo);
        
        // Panel tabla de tickets
        JPanel panelTickets = new JPanel();
        panelTickets.setBackground(Color.WHITE);
        panelTickets.setBounds(50, 55, 800, 250);
        panelTickets.setLayout(null);
        contentPane.add(panelTickets);
        
        JLabel lblTickets = new JLabel("Lista de compras");
        lblTickets.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTickets.setBounds(15, 10, 300, 20);
        panelTickets.add(lblTickets);
        
        String[] columnasTickets = {"ID", "Hora", "DNI", "Teléfono", "Tipo", "Total"};
        modeloTablaTickets = new DefaultTableModel(columnasTickets, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaTickets = new JTable(modeloTablaTickets);
        tablaTickets.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tablaTickets.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
        tablaTickets.setRowHeight(30);
        
        // configurar ancho de columnas
        tablaTickets.getColumnModel().getColumn(0).setPreferredWidth(40);
        tablaTickets.getColumnModel().getColumn(0).setMaxWidth(60);
        tablaTickets.getColumnModel().getColumn(1).setPreferredWidth(80);
        tablaTickets.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaTickets.getColumnModel().getColumn(3).setPreferredWidth(100);
        tablaTickets.getColumnModel().getColumn(4).setPreferredWidth(80);
        tablaTickets.getColumnModel().getColumn(5).setPreferredWidth(100);
        
        tablaTickets.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && tablaTickets.getSelectedRow() >= 0) {
                    mostrarDetalleTicket(tablaTickets.getSelectedRow());
                }
            }
        });
        
        JScrollPane scrollPaneTickets = new JScrollPane(tablaTickets);
        scrollPaneTickets.setBounds(15, 35, 770, 200);
        panelTickets.add(scrollPaneTickets);
        
        // Panel estadísticas
        JPanel panelEstadisticas = new JPanel();
        panelEstadisticas.setBackground(Color.WHITE);
        panelEstadisticas.setBounds(50, 315, 800, 170);
        panelEstadisticas.setLayout(null);
        contentPane.add(panelEstadisticas);
        
        JLabel lblEstadisticas = new JLabel("Estadísticas del día");
        lblEstadisticas.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblEstadisticas.setBounds(15, 10, 300, 20);
        panelEstadisticas.add(lblEstadisticas);
        
        String[] etiquetas1 = {"Total de compras:", "Clientes únicos:", "Compras por débito:", "Compras en efectivo:", "Suma total:"};
        JLabel[] valores1 = {lblTotalCompras = new JLabel("0"), lblClientesUnicos = new JLabel("0"), 
                             lblPorDebito = new JLabel("0"), lblPorEfectivo = new JLabel("0"), lblSumaTotal = new JLabel("$0.00")};
        
        for (int i = 0; i < etiquetas1.length; i++) {
            agregarEtiqueta(panelEstadisticas, etiquetas1[i], 30, 40 + i * 25, 150, 20, true);
            valores1[i].setFont(new Font("Tahoma", i == 4 ? Font.BOLD : Font.PLAIN, i == 4 ? 14 : 12));
            valores1[i].setForeground(new Color(25, 25, 112));
            valores1[i].setBounds(180, 40 + i * 25, 150, 20);
            panelEstadisticas.add(valores1[i]);
        }
        
        JButton btnVolver = new JButton("← volver");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 500, 120, 35);
        btnVolver.addActionListener(e -> volver());
        contentPane.add(btnVolver);
        
        cargarTicketsDelDia();
    }
    
    private void agregarEtiqueta(JPanel panel, String texto, int x, int y, int w, int h, boolean bold) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Tahoma", bold ? Font.BOLD : Font.PLAIN, 12));
        lbl.setBounds(x, y, w, h);
        panel.add(lbl);
    }
    
    private void cargarTicketsDelDia() {
        modeloTablaTickets.setRowCount(0);
        ticketsDelDia.clear();
        
        LocalDate hoy = LocalDate.now();
        DateTimeFormatter tf = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        for (Ticket t : AlmacenDatos.obtenerInstancia().obtenerTickets()) {
            if (t.getFechaHora().toLocalDate().equals(hoy)) {
                ticketsDelDia.add(t);
                modeloTablaTickets.addRow(new Object[]{t.getId(), t.getFechaHora().format(tf), t.getCliente().getDni(),
                    t.getCliente().getTelefono() != null ? t.getCliente().getTelefono() : "-", t.getFormaPago(), 
                    String.format("%.2f", t.getTotal())});
            }
        }
        actualizarEstadisticas();
    }
    
    private void actualizarEstadisticas() {
        int total = ticketsDelDia.size();
        int debito = 0, efectivo = 0;
        double suma = 0;
        ArrayList<String> dnis = new ArrayList<>();
        
        for (Ticket t : ticketsDelDia) {
            suma += t.getTotal();
            if ("Débito".equalsIgnoreCase(t.getFormaPago())) debito++;
            else if ("Efectivo".equalsIgnoreCase(t.getFormaPago())) efectivo++;
            if (!dnis.contains(t.getCliente().getDni())) dnis.add(t.getCliente().getDni());
        }
        
        lblTotalCompras.setText(String.valueOf(total));
        lblClientesUnicos.setText(String.valueOf(dnis.size()));
        lblPorDebito.setText(debito + " (" + (total > 0 ? String.format("%.1f", debito * 100.0 / total) : "0") + "%)");
        lblPorEfectivo.setText(efectivo + " (" + (total > 0 ? String.format("%.1f", efectivo * 100.0 / total) : "0") + "%)");
        lblSumaTotal.setText("$" + String.format("%.2f", suma));
    }
    
    private void mostrarDetalleTicket(int fila) {
        if (fila < 0 || fila >= ticketsDelDia.size()) return;
        
        Ticket t = ticketsDelDia.get(fila);
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════\n");
        sb.append("      DETALLE DE COMPRA #").append(t.getId()).append("\n");
        sb.append("════════════════════════════════\n\n");
        sb.append("Cliente: ").append(t.getCliente().getDni()).append("\n");
        sb.append("Teléfono: ").append(t.getCliente().getTelefono() != null ? t.getCliente().getTelefono() : "-").append("\n");
        sb.append("Fecha: ").append(t.getFechaHoraFormateada()).append("\n");
        sb.append("Forma de pago: ").append(t.getFormaPago()).append("\n\n");
        sb.append("────────────────────────────────\n");
        sb.append(String.format("%-15s %5s %10s %10s\n", "Producto", "Cant", "Precio", "Total"));
        sb.append("────────────────────────────────\n");
        
        boolean esEfectivo = "Efectivo".equalsIgnoreCase(t.getFormaPago());
        for (DetalleTicket d : t.getDetalles()) {
            String nom = d.getProducto().getDescripcion();
            if (nom.length() > 15) nom = nom.substring(0, 12) + "...";
            double pf = esEfectivo ? d.getSubtotal() * 0.9 : d.getSubtotal();
            sb.append(String.format("%-15s %5d %10.2f %10.2f\n", nom, d.getCantidad(), d.getPrecioUnitario(), pf));
        }
        
        sb.append("────────────────────────────────\n");
        sb.append(String.format("%-26s $%.2f\n", "Subtotal:", t.getSubtotal()));
        if (t.getDescuento() > 0) sb.append(String.format("%-26s -$%.2f\n", "Descuento (10%):", t.getDescuento()));
        sb.append(String.format("%-26s $%.2f\n", "TOTAL:", t.getTotal()));
        sb.append("════════════════════════════════\n");
        
        JOptionPane.showMessageDialog(this, sb.toString(), "Detalle de Compra", JOptionPane.PLAIN_MESSAGE);
    }
    
    private void volver() {
        this.setVisible(false);
        ventanaAnterior.setVisible(true);
    }
}
