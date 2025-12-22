package utilidades;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Configuración de roles y permisos
public class ConfiguracionRoles {
    
    // Roles disponibles
    public static final String ADMINISTRADOR = "Administrador";
    public static final String REVISOR = "Revisor";
    public static final String CAJERO = "Cajero";
    public static final String ALMACENERO = "Almacenero";
    
    // Opciones de menu
    public static final String MENU_GESTION_PRODUCTOS = "Gestión de productos";
    public static final String MENU_REALIZAR_COMPRA = "Realizar compra";
    public static final String MENU_CERRAR_TIENDA = "Cerrar tienda";
    public static final String MENU_REGISTRAR_EMPLEADO = "Registrar empleado";
    public static final String MENU_COMPRAS_DEL_DIA = "Compras del día";
    
    // Permisos especiales
    public static final String PERMISO_EDITAR_PRODUCTOS = "editar_productos";
    
    // Mapa de permisos por rol
    private static Map<String, List<String>> opcionesMenu;
    private static Map<String, List<String>> permisosEspeciales;
    
    static {
        inicializarConfiguracion();
    }
    
    private static void inicializarConfiguracion() {
        opcionesMenu = new HashMap<>();
        permisosEspeciales = new HashMap<>();
        
        // Administrador: acceso total
        List<String> opcionesAdmin = new ArrayList<>();
        opcionesAdmin.add(MENU_GESTION_PRODUCTOS);
        opcionesAdmin.add(MENU_REALIZAR_COMPRA);
        opcionesAdmin.add(MENU_CERRAR_TIENDA);
        opcionesAdmin.add(MENU_REGISTRAR_EMPLEADO);
        opcionesAdmin.add(MENU_COMPRAS_DEL_DIA);
        opcionesMenu.put(ADMINISTRADOR.toLowerCase(), opcionesAdmin);
        
        List<String> permisosAdmin = new ArrayList<>();
        permisosAdmin.add(PERMISO_EDITAR_PRODUCTOS);
        permisosEspeciales.put(ADMINISTRADOR.toLowerCase(), permisosAdmin);
        
        // Revisor: solo ver productos y compras del día
        List<String> opcionesRevisor = new ArrayList<>();
        opcionesRevisor.add(MENU_GESTION_PRODUCTOS); // solo lectura
        opcionesRevisor.add(MENU_COMPRAS_DEL_DIA);
        opcionesMenu.put(REVISOR.toLowerCase(), opcionesRevisor);
        
        // Revisor NO tiene permiso de editar productos (solo ver)
        permisosEspeciales.put(REVISOR.toLowerCase(), new ArrayList<>());
        
        // Cajero: realizar compra y cerrar tienda
        List<String> opcionesCajero = new ArrayList<>();
        opcionesCajero.add(MENU_REALIZAR_COMPRA);
        opcionesCajero.add(MENU_CERRAR_TIENDA);
        opcionesMenu.put(CAJERO.toLowerCase(), opcionesCajero);
        permisosEspeciales.put(CAJERO.toLowerCase(), new ArrayList<>());
        
        // Almacenero: solo gestión de productos
        List<String> opcionesAlmacenero = new ArrayList<>();
        opcionesAlmacenero.add(MENU_GESTION_PRODUCTOS);
        opcionesMenu.put(ALMACENERO.toLowerCase(), opcionesAlmacenero);
        
        List<String> permisosAlmacenero = new ArrayList<>();
        permisosAlmacenero.add(PERMISO_EDITAR_PRODUCTOS);
        permisosEspeciales.put(ALMACENERO.toLowerCase(), permisosAlmacenero);
    }
    
    public static List<String> obtenerOpcionesMenu(String cargo) {
        String cargoNormalizado = cargo.toLowerCase().trim();
        List<String> opciones = opcionesMenu.get(cargoNormalizado);
        return opciones != null ? opciones : new ArrayList<>();
    }
    
    public static boolean tienePermiso(String cargo, String permiso) {
        String cargoNormalizado = cargo.toLowerCase().trim();
        List<String> permisos = permisosEspeciales.get(cargoNormalizado);
        return permisos != null && permisos.contains(permiso);
    }
    
    public static boolean puedeEditarProductos(String cargo) {
        return tienePermiso(cargo, PERMISO_EDITAR_PRODUCTOS);
    }
    
    public static int obtenerCantidadOpciones(String cargo) {
        return obtenerOpcionesMenu(cargo).size();
    }
    
    public static String[] obtenerRolesDisponibles() {
        return new String[] {ADMINISTRADOR, ALMACENERO, REVISOR, CAJERO };
    }
}
