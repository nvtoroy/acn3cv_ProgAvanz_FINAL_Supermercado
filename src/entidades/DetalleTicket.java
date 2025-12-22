package entidades;

// linea del ticket
public class DetalleTicket {
    
    private Producto producto;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;
    
    // constructor vacio
    public DetalleTicket() {
    }
    
    // constructor con datos
    public DetalleTicket(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
        this.subtotal = precioUnitario * cantidad;
    }
    
    // getters y setters
    public Producto getProducto() {
        return producto;
    }
    
    public void setProducto(Producto producto) {
        this.producto = producto;
        this.precioUnitario = producto.getPrecio();
        calcularSubtotal();
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        calcularSubtotal();
    }
    
    public double getPrecioUnitario() {
        return precioUnitario;
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    // calcular subtotal
    private void calcularSubtotal() {
        this.subtotal = this.precioUnitario * this.cantidad;
    }
    
    @Override
    public String toString() {
        return producto.getDescripcion() + " x" + cantidad + " = $" + String.format("%.2f", subtotal);
    }
}
