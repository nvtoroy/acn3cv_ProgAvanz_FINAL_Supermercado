package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import entidades.Cliente;
import entidades.DetalleTicket;
import entidades.Producto;
import entidades.Ticket;
import utilidades.ManejadorErrores;

// DAO para manejar tickets en la BD
public class TicketDAO {
    
    private Connection conexion;
    private ClienteDAO clienteDAO;
    private ProductoDAO productoDAO;
    
    public TicketDAO() {
        this.conexion = Conexion.obtenerConexion();
        this.clienteDAO = new ClienteDAO();
        this.productoDAO = new ProductoDAO();
    }
    
    // verificar si hay conexion activa
    private boolean verificarConexion() {
        if (conexion == null) {
            ManejadorErrores.mostrarErrorConexion();
            return false;
        }
        return true;
    }
    
    // registrar ticket completo con cliente y detalles, y actualizar stock
    public int registrar(Ticket ticket) {
        if (!verificarConexion()) return -1;
        
        try {
            // Iniciar transacción
            conexion.setAutoCommit(false);
            
            // 1. Registrar o actualizar cliente
            int clienteId = clienteDAO.registrarOActualizar(ticket.getCliente());
            if (clienteId == -1) {
                conexion.rollback();
                return -1;
            }
            
            // 2. Registrar ticket
            String sqlTicket = "INSERT INTO tickets (cliente_id, forma_pago, subtotal, descuento, total, fecha_hora) VALUES (?, ?, ?, ?, ?, ?)";
            int ticketId = -1;
            
            try (PreparedStatement stmt = conexion.prepareStatement(sqlTicket, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setInt(1, clienteId);
                stmt.setString(2, ticket.getFormaPago());
                stmt.setDouble(3, ticket.getSubtotal());
                stmt.setDouble(4, ticket.getDescuento());
                stmt.setDouble(5, ticket.getTotal());
                stmt.setTimestamp(6, Timestamp.valueOf(ticket.getFechaHora()));
                
                int filasAfectadas = stmt.executeUpdate();
                
                if (filasAfectadas > 0) {
                    try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            ticketId = generatedKeys.getInt(1);
                        }
                    }
                }
            }
            
            if (ticketId == -1) {
                conexion.rollback();
                return -1;
            }
            
            // 3. Registrar detalles del ticket y actualizar stock
            String sqlDetalle = "INSERT INTO detalle_tickets (ticket_id, producto_id, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";
            
            for (DetalleTicket detalle : ticket.getDetalles()) {
                try (PreparedStatement stmt = conexion.prepareStatement(sqlDetalle)) {
                    stmt.setInt(1, ticketId);
                    stmt.setInt(2, detalle.getProducto().getId());
                    stmt.setInt(3, detalle.getCantidad());
                    stmt.setDouble(4, detalle.getPrecioUnitario());
                    stmt.setDouble(5, detalle.getSubtotal());
                    
                    stmt.executeUpdate();
                }
                
                // Actualizar stock del producto
                boolean stockActualizado = productoDAO.reducirStock(
                    detalle.getProducto().getId(), 
                    detalle.getCantidad()
                );
                
                if (!stockActualizado) {
                    conexion.rollback();
                    return -1;
                }
            }
            
            // Confirmar transacción
            conexion.commit();
            return ticketId;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("TicketDAO", "registrar", e);
            ManejadorErrores.mostrarErrorOperacion("registrar compra");
            
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                ManejadorErrores.logError("TicketDAO", "registrar-rollback", ex);
            }
            
            return -1;
            
        } finally {
            try {
                conexion.setAutoCommit(true);
            } catch (SQLException e) {
                ManejadorErrores.logError("TicketDAO", "registrar-autocommit", e);
            }
        }
    }
    
    // obtener todos los tickets de hoy
    public ArrayList<Ticket> obtenerTicketsDelDia() {
        if (!verificarConexion()) return new ArrayList<>();
        
        String sql = "SELECT t.*, c.dni, c.nombre, c.apellido, c.telefono " +
                     "FROM tickets t " +
                     "INNER JOIN clientes c ON t.cliente_id = c.id " +
                     "WHERE DATE(t.fecha_hora) = CURDATE() " +
                     "ORDER BY t.fecha_hora DESC";
        
        return ejecutarConsultaTickets(sql);
    }
    
    // obtener todos los tickets
    public ArrayList<Ticket> obtenerTodos() {
        if (!verificarConexion()) return new ArrayList<>();
        
        String sql = "SELECT t.*, c.dni, c.nombre, c.apellido, c.telefono " +
                     "FROM tickets t " +
                     "INNER JOIN clientes c ON t.cliente_id = c.id " +
                     "ORDER BY t.fecha_hora DESC";
        
        return ejecutarConsultaTickets(sql);
    }
    
    // buscar ticket por id con todos sus detalles
    public Ticket buscarPorId(int id) {
        if (!verificarConexion()) return null;
        
        String sql = "SELECT t.*, c.dni, c.nombre, c.apellido, c.telefono " +
                     "FROM tickets t " +
                     "INNER JOIN clientes c ON t.cliente_id = c.id " +
                     "WHERE t.id = ?";
        
        Ticket ticket = null;
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    ticket = mapearTicket(rs);
                    cargarDetalles(ticket);
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("TicketDAO", "buscarPorId", e);
        }
        
        return ticket;
    }
    
    // obtener total recaudado hoy
    public double obtenerRecaudacionDia() {
        if (!verificarConexion()) return 0;
        
        String sql = "SELECT COALESCE(SUM(total), 0) as recaudacion FROM tickets WHERE DATE(fecha_hora) = CURDATE()";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getDouble("recaudacion");
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("TicketDAO", "obtenerRecaudacionDia", e);
            ManejadorErrores.mostrarErrorOperacion("obtener recaudación");
        }
        
        return 0;
    }
    
    // obtener cantidad de ventas de hoy
    public int obtenerCantidadVentasDia() {
        if (!verificarConexion()) return 0;
        
        String sql = "SELECT COUNT(*) as cantidad FROM tickets WHERE DATE(fecha_hora) = CURDATE()";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt("cantidad");
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("TicketDAO", "obtenerCantidadVentasDia", e);
        }
        
        return 0;
    }
    
    // obtener total de descuentos de hoy
    public double obtenerDescuentosDia() {
        if (!verificarConexion()) return 0;
        
        String sql = "SELECT COALESCE(SUM(descuento), 0) as descuentos FROM tickets WHERE DATE(fecha_hora) = CURDATE()";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getDouble("descuentos");
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("TicketDAO", "obtenerDescuentosDia", e);
        }
        
        return 0;
    }
    
    // ejecutar consulta y devolver lista de tickets
    private ArrayList<Ticket> ejecutarConsultaTickets(String sql) {
        ArrayList<Ticket> tickets = new ArrayList<>();
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Ticket ticket = mapearTicket(rs);
                cargarDetalles(ticket);
                tickets.add(ticket);
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("TicketDAO", "ejecutarConsultaTickets", e);
            ManejadorErrores.mostrarErrorOperacion("cargar compras");
        }
        
        return tickets;
    }
    
    // cargar los productos de un ticket
    private void cargarDetalles(Ticket ticket) {
        String sql = "SELECT dt.*, p.descripcion, p.precio as precio_actual, p.stock " +
                     "FROM detalle_tickets dt " +
                     "INNER JOIN productos p ON dt.producto_id = p.id " +
                     "WHERE dt.ticket_id = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, ticket.getId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                List<DetalleTicket> detalles = new ArrayList<>();
                
                while (rs.next()) {
                    Producto producto = new Producto(
                        rs.getInt("producto_id"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio_unitario"), // usar precio al momento de la venta
                        rs.getInt("stock")
                    );
                    
                    DetalleTicket detalle = new DetalleTicket(producto, rs.getInt("cantidad"));
                    detalles.add(detalle);
                }
                
                ticket.setDetalles(new ArrayList<>(detalles));
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("TicketDAO", "cargarDetalles", e);
        }
    }
    
    // convertir resultado de BD a objeto Ticket
    private Ticket mapearTicket(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
            rs.getString("dni"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("telefono")
        );
        
        Ticket ticket = new Ticket(cliente, rs.getString("forma_pago"));
        
        // Usar reflection o setter privado para establecer valores de BD
        // Por ahora reconstruimos los valores
        ticket.setIdFromDB(rs.getInt("id"));
        ticket.setFechaHoraFromDB(rs.getTimestamp("fecha_hora").toLocalDateTime());
        ticket.setTotalesFromDB(
            rs.getDouble("subtotal"),
            rs.getDouble("descuento"),
            rs.getDouble("total")
        );
        
        return ticket;
    }
}
