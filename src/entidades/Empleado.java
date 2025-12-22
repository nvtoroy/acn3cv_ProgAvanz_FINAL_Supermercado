package entidades;

// empleado del super
public class Empleado {
    
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    private String cargo;
    private String clave;
    
    // constructor vacio
    public Empleado() {
    }
    
    // constructor con datos
    public Empleado(String nombre, String apellido, String dni, String telefono, String cargo, String clave) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
        this.cargo = cargo;
        this.clave = clave;
    }
    
    // getters y setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getDni() {
        return dni;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public String getClave() {
        return clave;
    }
    
    public void setClave(String clave) {
        this.clave = clave;
    }
    
    // nombre completo
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
    
    @Override
    public String toString() {
        return "Empleado [nombre=" + nombre + ", apellido=" + apellido + ", dni=" + dni + 
               ", telefono=" + telefono + ", cargo=" + cargo + "]";
    }
}
