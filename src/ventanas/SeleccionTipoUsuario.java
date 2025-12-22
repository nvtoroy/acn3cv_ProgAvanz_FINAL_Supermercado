package ventanas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

// ventana seleccion tipo usuario
public class SeleccionTipoUsuario extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    // constructor
    public SeleccionTipoUsuario() {
        setTitle("Supermercado - Bienvenido");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // titulo
        JLabel lblTitulo = new JLabel("SUPERMERCADO");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(25, 25, 112));
        lblTitulo.setBounds(50, 30, 400, 40);
        contentPane.add(lblTitulo);
        
        // subtitulo
        JLabel lblSubtitulo = new JLabel("Sistema de Gestión");
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Tahoma", Font.PLAIN, 16));
        lblSubtitulo.setForeground(new Color(70, 70, 70));
        lblSubtitulo.setBounds(50, 70, 400, 25);
        contentPane.add(lblSubtitulo);
        
        // panel botones
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(255, 255, 255));
        panelBotones.setBounds(75, 110, 350, 200);
        panelBotones.setLayout(null);
        contentPane.add(panelBotones);
        
        // indicador de rol
        JLabel lblSoy = new JLabel("Soy");
        lblSoy.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblSoy.setBounds(30, 65, 50, 70);
        panelBotones.add(lblSoy);
        
        // btn cliente
        JButton btnCliente = new JButton("CLIENTE");
        btnCliente.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnCliente.setBackground(new Color(70, 130, 180));
        btnCliente.setFocusPainted(false);
        btnCliente.setBounds(80, 50, 235, 50);
        panelBotones.add(btnCliente);
        
        btnCliente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirCompraCliente();
            }
        });
        
        // btn empleado
        JButton btnEmpleado = new JButton("EMPLEADO");
        btnEmpleado.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnEmpleado.setBackground(new Color(70, 130, 180));
        btnEmpleado.setFocusPainted(false);
        btnEmpleado.setBounds(80, 100, 235, 50);
        panelBotones.add(btnEmpleado);
        
        btnEmpleado.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirLoginEmpleado();
            }
        });

        // boton salir
        JButton btnSalir = new JButton("salir");
        btnSalir.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnSalir.setBackground(new Color(128, 128, 128));
        btnSalir.setFocusPainted(false);
        btnSalir.setBounds(190, 325, 120, 35);
        contentPane.add(btnSalir);

        btnSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
    
    // abrir compra para cliente
    private void abrirCompraCliente() {
        Compra ventanaCompra = new Compra(this, null);
        ventanaCompra.setVisible(true);
        this.setVisible(false);
    }
    
    // abrir login empleado
    private void abrirLoginEmpleado() {
        Login ventanaLogin = new Login(this);
        ventanaLogin.setVisible(true);
        this.setVisible(false);
    }
}
