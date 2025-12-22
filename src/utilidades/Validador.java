package utilidades;

// validaciones
public class Validador {
    
    // campo vacio
    public static boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
    
    // solo letras
    public static boolean esSoloLetras(String texto) {
        if (estaVacio(texto)) return false;
        return texto.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+");
    }
    
    // solo numeros
    public static boolean esSoloNumeros(String texto) {
        if (estaVacio(texto)) return false;
        return texto.matches("[0-9]+");
    }
    
    // letras y numeros
    public static boolean esAlfanumerico(String texto) {
        if (estaVacio(texto)) return false;
        return texto.matches("[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ ]+");
    }
    
    // caracteres raros
    public static boolean contieneCaracteresEspeciales(String texto) {
        if (estaVacio(texto)) return false;
        // si tiene caracteres raros
        return !texto.matches("[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ .,'-]+");
    }
    
    // numero positivo
    public static boolean esPositivo(double numero) {
        return numero > 0;
    }
    
    // numero >= 0
    public static boolean esNoNegativo(double numero) {
        return numero >= 0;
    }
    
    // es entero
    public static boolean esNumeroEntero(String texto) {
        if (estaVacio(texto)) return false;
        try {
            Integer.parseInt(texto.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    // es decimal
    public static boolean esNumeroDecimal(String texto) {
        if (estaVacio(texto)) return false;
        try {
            Double.parseDouble(texto.trim().replace(",", "."));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    // parsear a int
    public static int parsearEntero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    // parsear a double
    public static double parsearDecimal(String texto) {
        try {
            return Double.parseDouble(texto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    // validar dni
    public static boolean esValidoDni(String dni) {
        if (!esSoloNumeros(dni)) return false;
        int longitud = dni.length();
        return longitud >= 7 && longitud <= 8;
    }
    
    // validar telefono
    public static boolean esValidoTelefono(String telefono) {
        if (!esSoloNumeros(telefono)) return false;
        return telefono.length() >= 8;
    }
    
    // validar clave
    public static boolean esValidaClave(String clave) {
        if (estaVacio(clave)) return false;
        return clave.length() >= 4;
    }
    
    // validar nombre
    public static boolean esValidoNombre(String nombre) {
        if (estaVacio(nombre)) return false;
        if (!esSoloLetras(nombre)) return false;
        return nombre.trim().length() >= 2;
    }
    
    // validar descripcion
    public static boolean esValidaDescripcion(String descripcion) {
        if (estaVacio(descripcion)) return false;
        if (contieneCaracteresEspeciales(descripcion)) return false;
        return descripcion.trim().length() >= 3;
    }
}
