package entidades;

// producto del super
public class Producto {
    
    private int id;
    private String descripcion;
    private double precio;
    private int stock;
    
    public Producto() {
    }
    
    // constructor con datos
    public Producto(int id, String descripcion, double precio, int stock) {
        this.id = id;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }
    
    // getters y setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public int getStock() {
        return stock;
    }
    
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    // bajar stock
    public void reducirStock(int cantidad) {
        if (cantidad <= stock) {
            this.stock -= cantidad;
        }
    }
    
    // subir stock
    public void aumentarStock(int cantidad) {
        this.stock += cantidad;
    }
    
    @Override
    public String toString() {
        return descripcion + " - $" + String.format("%.2f", precio);
    }
}
