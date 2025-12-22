package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import conexion.Conexion;
import entidades.Empleado;
import utilidades.ManejadorErrores;

// DAO para manejar empleados en la BD
public class EmpleadoDAO {
    
    private Connection conexion;
    
    public EmpleadoDAO() {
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
    
    // buscar empleado por dni
    public Empleado buscarPorDni(String dni) {
        if (!verificarConexion()) return null;
        
        String sql = "SELECT * FROM empleados WHERE dni = ? AND activo = TRUE";
        Empleado empleado = null;
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    empleado = mapearEmpleado(rs);
                }
            }
        } catch (SQLException e) {
            ManejadorErrores.logError("EmpleadoDAO", "buscarPorDni", e);
        }
        
        return empleado;
    }
    
    // validar dni y clave del empleado
    public Empleado validarCredenciales(String dni, String clave) {
        if (!verificarConexion()) return null;
        
        String sql = "SELECT * FROM empleados WHERE dni = ? AND clave = ? AND activo = TRUE";
        Empleado empleado = null;
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            stmt.setString(2, clave);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    empleado = mapearEmpleado(rs);
                }
            }
        } catch (SQLException e) {
            ManejadorErrores.logError("EmpleadoDAO", "validarCredenciales", e);
            ManejadorErrores.mostrarErrorOperacion("verificar credenciales");
        }
        
        return empleado;
    }
    
    // registrar nuevo empleado
    public boolean registrar(Empleado empleado) {
        if (!verificarConexion()) return false;
        // Verificar si ya existe el DNI
        if (buscarPorDni(empleado.getDni()) != null) {
            return false;
        }
        
        String sql = "INSERT INTO empleados (dni, nombre, apellido, telefono, cargo, clave) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, empleado.getDni());
            stmt.setString(2, empleado.getNombre());
            stmt.setString(3, empleado.getApellido());
            stmt.setString(4, empleado.getTelefono());
            stmt.setString(5, empleado.getCargo());
            stmt.setString(6, empleado.getClave());
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("EmpleadoDAO", "registrar", e);
            ManejadorErrores.mostrarErrorOperacion("registrar empleado");
            return false;
        }
    }
    
    // obtener todos los empleados
    public ArrayList<Empleado> obtenerTodos() {
        if (!verificarConexion()) return new ArrayList<>();
        
        String sql = "SELECT * FROM empleados WHERE activo = TRUE ORDER BY apellido, nombre";
        ArrayList<Empleado> empleados = new ArrayList<>();
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                empleados.add(mapearEmpleado(rs));
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("EmpleadoDAO", "obtenerTodos", e);
            ManejadorErrores.mostrarErrorOperacion("cargar empleados");
        }
        
        return empleados;
    }
    
    // actualizar datos de un empleado
    public boolean actualizar(Empleado empleado) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE empleados SET nombre = ?, apellido = ?, telefono = ?, cargo = ?, clave = ? WHERE dni = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getApellido());
            stmt.setString(3, empleado.getTelefono());
            stmt.setString(4, empleado.getCargo());
            stmt.setString(5, empleado.getClave());
            stmt.setString(6, empleado.getDni());
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("EmpleadoDAO", "actualizar", e);
            ManejadorErrores.mostrarErrorOperacion("actualizar empleado");
            return false;
        }
    }
    
    // eliminar (desactivar) empleado
    public boolean eliminar(String dni) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE empleados SET activo = FALSE WHERE dni = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("EmpleadoDAO", "eliminar", e);
            ManejadorErrores.mostrarErrorOperacion("eliminar empleado");
            return false;
        }
    }
    
    // convertir resultado de BD a objeto Empleado
    private Empleado mapearEmpleado(ResultSet rs) throws SQLException {
        return new Empleado(
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("dni"),
            rs.getString("telefono"),
            rs.getString("cargo"),
            rs.getString("clave")
        );
    }
}
