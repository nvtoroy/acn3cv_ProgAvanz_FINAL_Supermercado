# TRABAJO FINAL
 
Un supermercado necesita desarrollar un nuevo sistema, para poder gestionar las compras de los usuarios de manera más fácil. Este sistema, deberá almacenar información de los empleados, y registrar las compras a lo largo del día.

## Funcionalidades del empleado

- Iniciar sesión de manera segura.
- Cargar stock de productos
- Cargar/eliminar productos
- Modificar precio de productos
- Cerrar tienda, donde podemos ver la recaudación de la tienda.
- Registro de un empleado

Los datos presentes para la entidad empleado son: Nombre, apellido, DNI, teléfono, cargo y clave para iniciar sesión.

## Funcionalidades para el usuario

- Comprar un producto, se puede mostrar la lista de los productos disponibles, stock >0 y precio. Se debe actualizar la lista una vez que se haya efectuado la compra.
- Opción de pagar con Debito o Efectivo, teniendo en efectivo un descuento del 10% sobre la compra.
- El cliente puede escoger entre uno o más productos en su compra

## Ticket de compra

Se debe generar un ticket por cada compra del cliente donde se registre lo siguiente: 
- nombre, apellido y teléfono del cliente
- descripción del producto
- cantidad
- precio
- descuento (si aplica)
- montoTotal sobre el producto
- fecha y hora de la compra

## Consideraciones adicionales

Debe ser intuitivo y fácil de usar, tanto para el empleado como para el usuario.

Se deben implementar medidas de seguridad robustas, para prevenir fraudes y garantizar la integridad de las compras.

Considerar todos los posibles escenarios existentes, que un usuario quiera comprar un producto que no existe, que ingrese un espacio en blanco, caracteres especiales….

Traer el día de la defensa, la base de datos generada.

