package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import entidades.Ticket;

// ventana ticket
public class VistaTicket extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextArea txtTicket;
    private JFrame ventanaCompra;
    private JFrame menuPrincipal;
    private Ticket ticket;

    // constructor
    public VistaTicket(JFrame compra, JFrame menu, Ticket ticket) {
        this.ventanaCompra = compra;
        this.menuPrincipal = menu;
        this.ticket = ticket;
        
        setTitle("Supermercado - Ticket de compra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 590);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("TICKET DE COMPRA");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(0, 100, 0));
        lblTitulo.setBounds(50, 20, 400, 35);
        contentPane.add(lblTitulo);
        
        JLabel lblGracias = new JLabel("¡Gracias por tu compra!");
        lblGracias.setHorizontalAlignment(SwingConstants.CENTER);
        lblGracias.setFont(new Font("Tahoma", Font.ITALIC, 14));
        lblGracias.setForeground(new Color(70, 130, 180));
        lblGracias.setBounds(50, 55, 400, 25);
        contentPane.add(lblGracias);
        
        // area ticket
        txtTicket = new JTextArea();
        txtTicket.setFont(new Font("Courier New", Font.PLAIN, 12));
        txtTicket.setEditable(false);
        txtTicket.setBackground(Color.WHITE);
        txtTicket.setForeground(Color.BLACK);
        
        JScrollPane scrollPane = new JScrollPane(txtTicket);
        scrollPane.setBounds(50, 90, 400, 400);
        contentPane.add(scrollPane);
        
        // btn volver
        JButton btnVolver = new JButton("← volver al menú");
        btnVolver.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnVolver.setBackground(new Color(128, 128, 128));
        btnVolver.setFocusPainted(false);
        btnVolver.setBounds(50, 505, 150, 35);
        contentPane.add(btnVolver);
        
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                volverAlMenu();
            }
        });
        
        // cargar ticket
        mostrarTicket();
    }
    
    // mostrar ticket
    private void mostrarTicket() {
        if (ticket != null) {
            txtTicket.setText(ticket.generarTextoTicket());
        }
    }
    
    // volver al menu
    private void volverAlMenu() {
        // cerrar ventanas
        if (ventanaCompra != null) {
            ventanaCompra.dispose();
        }
        // mostrar menu
        if (menuPrincipal != null) {
            menuPrincipal.setVisible(true);
        }
        this.dispose();
    }
}
