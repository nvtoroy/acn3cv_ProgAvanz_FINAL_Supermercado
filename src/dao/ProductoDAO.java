package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import conexion.Conexion;
import entidades.Producto;
import utilidades.ManejadorErrores;

// DAO para manejar productos en la BD
public class ProductoDAO {
    
    private Connection conexion;
    
    public ProductoDAO() {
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
    
    // obtener todos los productos
    public ArrayList<Producto> obtenerTodos() {
        if (!verificarConexion()) return new ArrayList<>();
        
        String sql = "SELECT * FROM productos WHERE activo = TRUE ORDER BY descripcion";
        ArrayList<Producto> productos = new ArrayList<>();
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                productos.add(mapearProducto(rs));
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "obtenerTodos", e);
            ManejadorErrores.mostrarErrorOperacion("cargar productos");
        }
        
        return productos;
    }
    
    // obtener productos con stock > 0
    public ArrayList<Producto> obtenerConStock() {
        if (!verificarConexion()) return new ArrayList<>();
        
        String sql = "SELECT * FROM productos WHERE activo = TRUE AND stock > 0 ORDER BY descripcion";
        ArrayList<Producto> productos = new ArrayList<>();
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                productos.add(mapearProducto(rs));
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "obtenerConStock", e);
            ManejadorErrores.mostrarErrorOperacion("cargar productos disponibles");
        }
        
        return productos;
    }
    
    // buscar producto por id
    public Producto buscarPorId(int id) {
        if (!verificarConexion()) return null;
        
        String sql = "SELECT * FROM productos WHERE id = ? AND activo = TRUE";
        Producto producto = null;
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = mapearProducto(rs);
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "buscarPorId", e);
        }
        
        return producto;
    }
    
    // buscar productos por descripcion
    public ArrayList<Producto> buscarPorDescripcion(String descripcion) {
        if (!verificarConexion()) return new ArrayList<>();
        
        String sql = "SELECT * FROM productos WHERE activo = TRUE AND descripcion LIKE ? ORDER BY descripcion";
        ArrayList<Producto> productos = new ArrayList<>();
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, "%" + descripcion + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    productos.add(mapearProducto(rs));
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "buscarPorDescripcion", e);
        }
        
        return productos;
    }
    
    // agregar nuevo producto
    public int agregar(Producto producto) {
        if (!verificarConexion()) return -1;
        
        String sql = "INSERT INTO productos (descripcion, precio, stock) VALUES (?, ?, ?)";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, producto.getDescripcion());
            stmt.setDouble(2, producto.getPrecio());
            stmt.setInt(3, producto.getStock());
            
            int filasAfectadas = stmt.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int id = generatedKeys.getInt(1);
                        producto.setId(id);
                        return id;
                    }
                }
            }
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "agregar", e);
            ManejadorErrores.mostrarErrorOperacion("agregar producto");
        }
        
        return -1;
    }
    
    // actualizar precio de un producto
    public boolean actualizarPrecio(int id, double nuevoPrecio) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE productos SET precio = ? WHERE id = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setDouble(1, nuevoPrecio);
            stmt.setInt(2, id);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "actualizarPrecio", e);
            ManejadorErrores.mostrarErrorOperacion("actualizar precio");
            return false;
        }
    }
    
    // actualizar descripcion de un producto
    public boolean actualizarDescripcion(int id, String nuevaDescripcion) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE productos SET descripcion = ? WHERE id = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, nuevaDescripcion);
            stmt.setInt(2, id);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "actualizarDescripcion", e);
            ManejadorErrores.mostrarErrorOperacion("actualizar descripción");
            return false;
        }
    }
    
    // establecer stock de un producto
    public boolean establecerStock(int id, int nuevoStock) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE productos SET stock = ? WHERE id = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, nuevoStock);
            stmt.setInt(2, id);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "establecerStock", e);
            ManejadorErrores.mostrarErrorOperacion("establecer stock");
            return false;
        }
    }
    
    // agregar stock a un producto
    public boolean agregarStock(int id, int cantidad) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE productos SET stock = stock + ? WHERE id = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, cantidad);
            stmt.setInt(2, id);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "agregarStock", e);
            ManejadorErrores.mostrarErrorOperacion("agregar stock");
            return false;
        }
    }
    
    // reducir stock de un producto
    public boolean reducirStock(int id, int cantidad) {
        if (!verificarConexion()) return false;
        
        // Primero verificar que hay suficiente stock
        Producto producto = buscarPorId(id);
        if (producto == null || producto.getStock() < cantidad) {
            return false;
        }
        
        String sql = "UPDATE productos SET stock = stock - ? WHERE id = ? AND stock >= ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, cantidad);
            stmt.setInt(2, id);
            stmt.setInt(3, cantidad);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "reducirStock", e);
            ManejadorErrores.mostrarErrorOperacion("reducir stock");
            return false;
        }
    }
    
    // eliminar (desactivar) producto
    public boolean eliminar(int id) {
        if (!verificarConexion()) return false;
        
        String sql = "UPDATE productos SET activo = FALSE WHERE id = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            ManejadorErrores.logError("ProductoDAO", "eliminar", e);
            ManejadorErrores.mostrarErrorOperacion("eliminar producto");
            return false;
        }
    }
    
    // convertir resultado de BD a objeto Producto
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        return new Producto(
            rs.getInt("id"),
            rs.getString("descripcion"),
            rs.getDouble("precio"),
            rs.getInt("stock")
        );
    }
}
