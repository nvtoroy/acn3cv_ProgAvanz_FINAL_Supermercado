# SUPERMERCADO - Sistema de Gestión

Sistema de gestión de supermercado desarrollado en **Java Swing** con **MySQL**.


## Instalación y Ejecución

### 1. Crear la BD
1. Iniciar MySQL
2. Ejecutar el script:
```bash
mysql -u root < bd/supermercado_FINAL.sql
```

### 2. Compilar el Proyecto
```bash
find src -name "*.java" -print0 | xargs -0 javac -cp "lib/*:src" -d build/classes
```

### 3. Ejecutar
```bash
java -cp "lib/*:build/classes" Main
```


## Estructura del Proyecto

```
src/
├── Main.java                    # punto de entrada
├── conexion/
│   └── Conexion.java           # singleton de conexión a BD
├── dao/
│   ├── ClienteDAO.java         # CRUD de clientes
│   ├── EmpleadoDAO.java        # CRUD de empleados
│   ├── ProductoDAO.java        # CRUD de productos
│   └── TicketDAO.java          # CRUD de tickets
├── datos/
│   └── AlmacenDatos.java       # fachada de acceso a datos
├── entidades/
│   ├── Cliente.java
│   ├── DetalleTicket.java
│   ├── Empleado.java
│   ├── Producto.java
│   └── Ticket.java
├── utilidades/
│   ├── ConfiguracionRoles.java
│   ├── ManejadorErrores.java
│   └── Validador.java
└── ventanas/
    ├── CerrarTienda.java
    ├── Compra.java
    ├── ComprasDelDia.java
    ├── GestionProductos.java
    ├── Login.java
    ├── MenuPrincipal.java
    ├── Registro.java
    ├── SeleccionTipoUsuario.java
    └── VistaTicket.java
bd/
└── supermercado_FINAL.sql      # Script de creación de BD
lib/
└── mysql-connector-j-8.0.33.jar # Driver JDBC MySQL
```


## Usuarios de Prueba

| DNI      | Contraseña  | Cargo         |
|----------|-------------|---------------|
| 12345678 | admin123    | Administrador |
| 12312312 | cajero123   | Cajero        |
| 11223344 | revisor123  | Revisor       |

## Base de Datos

### Tablas
- **empleados** - datos de empleados del supermercado
- **productos** - catálogo de productos
- **clientes** - datos de clientes que realizan compras
- **tickets** - tickets/recibos de compra
- **detalle_tickets** - detalle de productos en cada ticket