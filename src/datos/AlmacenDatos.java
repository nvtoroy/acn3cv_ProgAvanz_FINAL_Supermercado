package datos;

import entidades.Empleado;
import entidades.Producto;
import entidades.Ticket;

import java.util.ArrayList;

public class AlmacenDatos {
    
    private static AlmacenDatos instancia;
    
    // listas
    private ArrayList<Empleado> empleados;
    private ArrayList<Producto> productos;
    private ArrayList<Ticket> tickets;
    
    // contador de ids
    private int siguienteIdProducto;
    
    // plata del dia
    private double recaudacionDia;
    
    // constructor privado
    private AlmacenDatos() {
        empleados = new ArrayList<>();
        productos = new ArrayList<>();
        tickets = new ArrayList<>();
        recaudacionDia = 0.0;
        
        // cargar datos de prueba
        cargarDatosPrueba();
    }
    
    // obtener instancia
    public static AlmacenDatos obtenerInstancia() {
        if (instancia == null) {
            instancia = new AlmacenDatos();
        }
        return instancia;
    }
    
    // datos de prueba
    private void cargarDatosPrueba() {
        // empleado admin
        empleados.add(new Empleado("Admin", "Sistema", "12345678", "1122334455", "Administrador", "admin123"));
        empleados.add(new Empleado("Juan", "Pérez", "12312312", "1155667788", "Cajero", "cajero123"));
        empleados.add(new Empleado("María", "González", "11223344", "1166778899", "Revisor", "revisor123"));
        
        // productos de prueba
        productos.add(new Producto(1, "Leche La Serenísima 1L", 850.00, 50));
        productos.add(new Producto(2, "Pan Lactal Bimbo", 1200.00, 30));
        productos.add(new Producto(3, "Arroz Gallo 1kg", 1500.00, 40));
        productos.add(new Producto(4, "Fideos Matarazzo 500g", 900.00, 60));
        productos.add(new Producto(5, "Aceite Natura 1.5L", 2500.00, 25));
        productos.add(new Producto(6, "Azúcar Ledesma 1kg", 1100.00, 45));
        productos.add(new Producto(7, "Yerba Taragüí 1kg", 3200.00, 35));
        productos.add(new Producto(8, "Coca-Cola 2.25L", 1800.00, 80));
        productos.add(new Producto(9, "Galletitas Oreo", 950.00, 55));
        productos.add(new Producto(10, "Queso Cremoso 1kg", 4500.00, 15));
        
        siguienteIdProducto = 11;
    }
    
    // --- EMPLEADOS ---
    
    // lista de empleados
    public ArrayList<Empleado> obtenerEmpleados() {
        return empleados;
    }
    
    // buscar por dni
    public Empleado buscarEmpleadoPorDni(String dni) {
        for (Empleado emp : empleados) {
            if (emp.getDni().equals(dni)) {
                return emp;
            }
        }
        return null;
    }
    
    // valida usuario y clave, devuelve null si no existe
    public Empleado validarCredenciales(String dni, String clave) {
        Empleado emp = buscarEmpleadoPorDni(dni);
        if (emp != null && emp.getClave().equals(clave)) {
            return emp;
        }
        return null;
    }
    
    // registra empleado, false si ya existe el dni
    public boolean registrarEmpleado(Empleado empleado) {
        // ver que no exista dni
        if (buscarEmpleadoPorDni(empleado.getDni()) != null) {
            return false;
        }
        empleados.add(empleado);
        return true;
    }
    
    // --- PRODUCTOS ---
    
    // todos los productos
    public ArrayList<Producto> obtenerProductos() {
        return productos;
    }
    
    // solo los q tienen stock
    public ArrayList<Producto> obtenerProductosConStock() {
        ArrayList<Producto> conStock = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() > 0) {
                conStock.add(p);
            }
        }
        return conStock;
    }
    
    // buscar por id
    public Producto buscarProductoPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
    
    // buscar por nombre
    public Producto buscarProductoPorDescripcion(String descripcion) {
        for (Producto p : productos) {
            if (p.getDescripcion().toLowerCase().contains(descripcion.toLowerCase())) {
                return p;
            }
        }
        return null;
    }
    
    // agregar producto, devuelve el id
    public int agregarProducto(Producto producto) {
        producto.setId(siguienteIdProducto);
        productos.add(producto);
        return siguienteIdProducto++;
    }
    
    // eliminar producto
    public boolean eliminarProducto(int id) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            productos.remove(p);
            return true;
        }
        return false;
    }
    
    // cambiar precio
    public boolean modificarPrecioProducto(int id, double nuevoPrecio) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setPrecio(nuevoPrecio);
            return true;
        }
        return false;
    }
    
    // alias para actualizar precio
    public boolean actualizarPrecioProducto(int id, double nuevoPrecio) {
        return modificarPrecioProducto(id, nuevoPrecio);
    }
    
    // actualizar descripcion
    public boolean actualizarDescripcionProducto(int id, String nuevaDescripcion) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setDescripcion(nuevaDescripcion);
            return true;
        }
        return false;
    }
    
    // establecer stock a un valor especifico
    public boolean establecerStock(int id, int nuevoStock) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setStock(nuevoStock);
            return true;
        }
        return false;
    }
    
    // agregar stock
    public boolean agregarStock(int id, int cantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.aumentarStock(cantidad);
            return true;
        }
        return false;
    }
    
    // bajar stock
    public boolean reducirStock(int id, int cantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null && p.getStock() >= cantidad) {
            p.reducirStock(cantidad);
            return true;
        }
        return false;
    }
    
    // --- TICKETS ---
    
    // todos los tickets
    public ArrayList<Ticket> obtenerTickets() {
        return tickets;
    }
    
    // tickets del dia
    public ArrayList<Ticket> obtenerTicketsDelDia() {
        return tickets;
    }
    
    // guardar ticket
    public void registrarTicket(Ticket ticket) {
        tickets.add(ticket);
        recaudacionDia += ticket.getTotal();
    }
    
    // plata del dia
    public double obtenerRecaudacionDia() {
        return recaudacionDia;
    }
    
    // cantidad de ventas
    public int obtenerCantidadVentas() {
        return tickets.size();
    }
    
    // resetear todo
    public void reiniciarRecaudacion() {
        recaudacionDia = 0.0;
        tickets.clear();
    }
}
