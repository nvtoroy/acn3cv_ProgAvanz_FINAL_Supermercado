package datos;

import dao.EmpleadoDAO;
import dao.ProductoDAO;
import dao.TicketDAO;
import entidades.Empleado;
import entidades.Producto;
import entidades.Ticket;

import java.util.ArrayList;

public class AlmacenDatos {
    
    private static AlmacenDatos instancia;
    
    // DAOs para acceso a BD
    private EmpleadoDAO empleadoDAO;
    private ProductoDAO productoDAO;
    private TicketDAO ticketDAO;
    
    // Cache local para mejorar rendimiento
    private ArrayList<Producto> cacheProductos;
    private boolean cacheProductosValido;
    
    // constructor privado
    private AlmacenDatos() {
        empleadoDAO = new EmpleadoDAO();
        productoDAO = new ProductoDAO();
        ticketDAO = new TicketDAO();
        cacheProductosValido = false;
    }
    
    // obtener instancia
    public static AlmacenDatos obtenerInstancia() {
        if (instancia == null) {
            instancia = new AlmacenDatos();
        }
        return instancia;
    }
    
    // invalidar cache (llamar después de modificaciones)
    public void invalidarCacheProductos() {
        cacheProductosValido = false;
    }
    
    // --- EMPLEADOS ---
    
    // lista de empleados
    public ArrayList<Empleado> obtenerEmpleados() {
        return empleadoDAO.obtenerTodos();
    }
    
    // buscar por dni
    public Empleado buscarEmpleadoPorDni(String dni) {
        return empleadoDAO.buscarPorDni(dni);
    }
    
    // valida usuario y clave, devuelve null si no existe
    public Empleado validarCredenciales(String dni, String clave) {
        return empleadoDAO.validarCredenciales(dni, clave);
    }
    
    // registra empleado, false si ya existe el dni
    public boolean registrarEmpleado(Empleado empleado) {
        return empleadoDAO.registrar(empleado);
    }
    
    // --- PRODUCTOS ---
    
    // todos los productos
    public ArrayList<Producto> obtenerProductos() {
        if (!cacheProductosValido) {
            cacheProductos = productoDAO.obtenerTodos();
            cacheProductosValido = true;
        }
        return new ArrayList<>(cacheProductos);
    }
    
    // solo los q tienen stock
    public ArrayList<Producto> obtenerProductosConStock() {
        return productoDAO.obtenerConStock();
    }
    
    // buscar por id
    public Producto buscarProductoPorId(int id) {
        return productoDAO.buscarPorId(id);
    }
    
    // buscar por nombre
    public Producto buscarProductoPorDescripcion(String descripcion) {
        ArrayList<Producto> productos = productoDAO.buscarPorDescripcion(descripcion);
        return productos.isEmpty() ? null : productos.get(0);
    }
    
    // buscar productos por descripcion (lista)
    public ArrayList<Producto> buscarProductosPorDescripcion(String descripcion) {
        return productoDAO.buscarPorDescripcion(descripcion);
    }
    
    // agregar producto, devuelve el id
    public int agregarProducto(Producto producto) {
        int id = productoDAO.agregar(producto);
        invalidarCacheProductos();
        return id;
    }
    
    // eliminar producto
    public boolean eliminarProducto(int id) {
        boolean resultado = productoDAO.eliminar(id);
        if (resultado) {
            invalidarCacheProductos();
        }
        return resultado;
    }
    
    // cambiar precio
    public boolean modificarPrecioProducto(int id, double nuevoPrecio) {
        boolean resultado = productoDAO.actualizarPrecio(id, nuevoPrecio);
        if (resultado) {
            invalidarCacheProductos();
        }
        return resultado;
    }
    
    // alias para actualizar precio
    public boolean actualizarPrecioProducto(int id, double nuevoPrecio) {
        return modificarPrecioProducto(id, nuevoPrecio);
    }
    
    // actualizar descripcion
    public boolean actualizarDescripcionProducto(int id, String nuevaDescripcion) {
        boolean resultado = productoDAO.actualizarDescripcion(id, nuevaDescripcion);
        if (resultado) {
            invalidarCacheProductos();
        }
        return resultado;
    }
    
    // establecer stock a un valor especifico
    public boolean establecerStock(int id, int nuevoStock) {
        boolean resultado = productoDAO.establecerStock(id, nuevoStock);
        if (resultado) {
            invalidarCacheProductos();
        }
        return resultado;
    }
    
    // agregar stock
    public boolean agregarStock(int id, int cantidad) {
        boolean resultado = productoDAO.agregarStock(id, cantidad);
        if (resultado) {
            invalidarCacheProductos();
        }
        return resultado;
    }
    
    // bajar stock
    public boolean reducirStock(int id, int cantidad) {
        boolean resultado = productoDAO.reducirStock(id, cantidad);
        if (resultado) {
            invalidarCacheProductos();
        }
        return resultado;
    }
    
    // --- TICKETS ---
    
    // todos los tickets
    public ArrayList<Ticket> obtenerTickets() {
        return ticketDAO.obtenerTodos();
    }
    
    // tickets del dia
    public ArrayList<Ticket> obtenerTicketsDelDia() {
        return ticketDAO.obtenerTicketsDelDia();
    }
    
    // guardar ticket (devuelve el ID del ticket o -1 si falló)
    public int registrarTicket(Ticket ticket) {
        int id = ticketDAO.registrar(ticket);
        if (id > 0) {
            invalidarCacheProductos(); // el stock cambió
        }
        return id;
    }
    
    // plata del dia
    public double obtenerRecaudacionDia() {
        return ticketDAO.obtenerRecaudacionDia();
    }
    
    // cantidad de ventas
    public int obtenerCantidadVentas() {
        return ticketDAO.obtenerCantidadVentasDia();
    }
    
    // total de descuentos del dia
    public double obtenerDescuentosDia() {
        return ticketDAO.obtenerDescuentosDia();
    }
}
