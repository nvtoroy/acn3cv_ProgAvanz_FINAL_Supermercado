package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import conexion.Conexion;
import entidades.Cliente;
import utilidades.ManejadorErrores;

// DAO para manejar clientes en la BD
public class ClienteDAO {
    
    private Connection conexion;
    
    public ClienteDAO() {
        this.conexion = Conexion.obtenerConexion();
    }
    
    // verificar si hay conexion activa
    private boolean verificarConexion() {
        if (conexion == null) {
            ManejadorErrores.mostrarErrorConexion();
            return false;
        }
        return true;
    }
    
    // buscar cliente por dni
    public Cliente buscarPorDni(String dni) {
        if (!verificarConexion()) return null;
        
        String sql = "SELECT * FROM clientes WHERE dni = ?";
        Cliente cliente = null;
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    cliente = mapearCliente(rs);
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ClienteDAO", "buscarPorDni", e);
            ManejadorErrores.mostrarErrorOperacion("buscar cliente");
        }
        
        return cliente;
    }
    
    // buscar cliente por id
    public Cliente buscarPorId(int id) {
        if (!verificarConexion()) return null;
        
        String sql = "SELECT * FROM clientes WHERE id = ?";
        Cliente cliente = null;
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    cliente = mapearCliente(rs);
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ClienteDAO", "buscarPorId", e);
        }
        
        return cliente;
    }
    
    // registrar cliente nuevo o actualizar si existe
    public int registrarOActualizar(Cliente cliente) {
        if (!verificarConexion()) return -1;
        
        // Buscar si existe por DNI
        Cliente existente = buscarPorDni(cliente.getDni());
        
        if (existente != null) {
            // Actualizar datos si es necesario
            actualizar(cliente);
            return obtenerIdPorDni(cliente.getDni());
        } else {
            // Registrar nuevo
            return registrar(cliente);
        }
    }
    
    // registrar nuevo cliente
    public int registrar(Cliente cliente) {
        if (!verificarConexion()) return -1;
        
        String sql = "INSERT INTO clientes (dni, nombre, apellido, telefono) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cliente.getDni());
            stmt.setString(2, cliente.getNombre());
            stmt.setString(3, cliente.getApellido());
            stmt.setString(4, cliente.getTelefono());
            
            int filasAfectadas = stmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ClienteDAO", "registrar", e);
            ManejadorErrores.mostrarErrorOperacion("registrar cliente");
        }
        
        return -1;
    }
    
    // actualizar datos de un cliente
    public boolean actualizar(Cliente cliente) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE clientes SET nombre = ?, apellido = ?, telefono = ? WHERE dni = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getApellido());
            stmt.setString(3, cliente.getTelefono());
            stmt.setString(4, cliente.getDni());
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ClienteDAO", "actualizar", e);
            ManejadorErrores.mostrarErrorOperacion("actualizar cliente");
            return false;
        }
    }
    
    // obtener id del cliente por su dni
    public int obtenerIdPorDni(String dni) {
        if (!verificarConexion()) return -1;
        
        String sql = "SELECT id FROM clientes WHERE dni = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ClienteDAO", "obtenerIdPorDni", e);
        }
        
        return -1;
    }
    
    // convertir resultado de BD a objeto Cliente
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
            rs.getString("dni"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("telefono")
        );
        return cliente;
    }
}
