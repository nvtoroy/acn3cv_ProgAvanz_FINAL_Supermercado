package entidades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// ticket de compra
public class Ticket {
    
    private int id;
    private Cliente cliente;
    private List<DetalleTicket> detalles;
    private String formaPago; // debito o efectivo
    private double subtotal;
    private double descuento;
    private double total;
    private LocalDateTime fechaHora;
    
    // constructor vacio
    public Ticket() {
        this.detalles = new ArrayList<>();
        this.fechaHora = LocalDateTime.now();
    }
    
    // constructor con datos
    public Ticket(Cliente cliente, String formaPago) {
        this.cliente = cliente;
        this.formaPago = formaPago;
        this.detalles = new ArrayList<>();
        this.fechaHora = LocalDateTime.now();
    }
    
    // getters y setters
    public int getId() {
        return id;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public List<DetalleTicket> getDetalles() {
        return detalles;
    }
    
    public void setDetalles(List<DetalleTicket> detalles) {
        this.detalles = detalles;
        calcularTotales();
    }
    
    public String getFormaPago() {
        return formaPago;
    }
    
    public void setFormaPago(String formaPago) {
        this.formaPago = formaPago;
        calcularTotales();
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public double getDescuento() {
        return descuento;
    }
    
    public double getTotal() {
        return total;
    }
    
    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
    
    // Métodos para cargar desde BD (usados por TicketDAO)
    public void setIdFromDB(int id) {
        this.id = id;
    }
    
    public void setFechaHoraFromDB(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
    
    public void setTotalesFromDB(double subtotal, double descuento, double total) {
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.total = total;
    }
    
    // agregar detalle
    public void agregarDetalle(DetalleTicket detalle) {
        this.detalles.add(detalle);
        calcularTotales();
    }
    
    // calcular totales
    public void calcularTotales() {
        this.subtotal = 0;
        for (DetalleTicket detalle : detalles) {
            this.subtotal += detalle.getSubtotal();
        }
        
        // efectivo = 10% descuento
        if ("Efectivo".equalsIgnoreCase(formaPago)) {
            this.descuento = this.subtotal * 0.10;
        } else {
            this.descuento = 0;
        }
        
        this.total = this.subtotal - this.descuento;
    }
    
    // fecha formateada
    public String getFechaHoraFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHora.format(formatter);
    }
    
    // generar texto del ticket
    public String generarTextoTicket() {
        StringBuilder sb = new StringBuilder();
        sb.append("=============== TICKET ===============\n");
        sb.append("Ticket #").append(id).append("\n");
        sb.append("Cliente: ").append(cliente.getNombreCompleto()).append("\n");
        sb.append("DNI: ").append(cliente.getDni()).append("\n");
        sb.append("Teléfono: ").append(cliente.getTelefono()).append("\n");
        sb.append("Fecha: ").append(getFechaHoraFormateada()).append("\n");
        sb.append("--------------------------------------\n");
        sb.append(String.format("%-15s %5s %10s %10s\n", "Producto", "Cant.", "Precio", "Subtotal"));
        
        for (DetalleTicket detalle : detalles) {
            String nombreProducto = detalle.getProducto().getDescripcion();
            if (nombreProducto.length() > 15) {
                nombreProducto = nombreProducto.substring(0, 12) + "...";
            }
            sb.append(String.format("%-15s %5d %10.2f %10.2f\n", 
                nombreProducto,
                detalle.getCantidad(),
                detalle.getPrecioUnitario(),
                detalle.getSubtotal()));
        }
        
        sb.append("--------------------------------------\n");
        sb.append(String.format("%-32s $%.2f\n", "Subtotal:", subtotal));
        
        if (descuento > 0) {
            sb.append(String.format("%-32s $%.2f\n", "Descuento (10%):", descuento));
        }
        
        sb.append(String.format("%-32s $%.2f\n", "TOTAL:", total));
        sb.append("Forma de pago: ").append(formaPago).append("\n");
        sb.append("======================================\n");
        
        return sb.toString();
    }
    
    @Override
    public String toString() {
        return "Ticket #" + id + " - " + cliente.getNombreCompleto() + " - $" + String.format("%.2f", total);
    }
}
