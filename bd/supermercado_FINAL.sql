-- Crear base de datos
DROP DATABASE IF EXISTS supermercado_FINAL;
CREATE DATABASE supermercado_FINAL CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE supermercado_FINAL;

-- TABLA: empleados
-- Almacena los datos de los empleados
CREATE TABLE empleados (
    id INT PRIMARY KEY AUTO_INCREMENT,
    dni VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    cargo VARCHAR(50) NOT NULL,
    clave VARCHAR(100) NOT NULL,
    fecha_alta DATETIME DEFAULT CURRENT_TIMESTAMP,
    activo BOOLEAN DEFAULT TRUE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- TABLA: productos
-- Almacena el catálogo de productos
CREATE TABLE productos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    descripcion VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    activo BOOLEAN DEFAULT TRUE,
    fecha_alta DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- TABLA: clientes
-- Almacena los datos de los clientes
CREATE TABLE clientes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    dni VARCHAR(20) NOT NULL,
    nombre VARCHAR(50),
    apellido VARCHAR(50),
    telefono VARCHAR(20),
    fecha_alta DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- TABLA: tickets
-- Almacena los tickets de compras
CREATE TABLE tickets (
    id INT PRIMARY KEY AUTO_INCREMENT,
    cliente_id INT NOT NULL,
    forma_pago VARCHAR(20) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    descuento DECIMAL(10,2) DEFAULT 0,
    total DECIMAL(10,2) NOT NULL,
    fecha_hora DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- TABLA: detalle_tickets
-- Almacena el detalle de cada ticket
CREATE TABLE detalle_tickets (
    id INT PRIMARY KEY AUTO_INCREMENT,
    ticket_id INT NOT NULL,
    producto_id INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (ticket_id) REFERENCES tickets(id),
    FOREIGN KEY (producto_id) REFERENCES productos(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;


-- DATOS INICIALES

-- Empleados de prueba
INSERT INTO empleados (dni, nombre, apellido, telefono, cargo, clave) VALUES
('12345678', 'Admin', 'Sistema', '1122334455', 'Administrador', 'admin123'),
('12312312', 'Juan', 'Pérez', '1155667788', 'Cajero', 'cajero123'),
('11223344', 'María', 'González', '1166778899', 'Revisor', 'revisor123');

-- Productos de prueba
INSERT INTO productos (descripcion, precio, stock) VALUES
('Leche La Serenísima 1L', 850.00, 50),
('Pan Lactal Bimbo', 1200.00, 30),
('Arroz Gallo 1kg', 1500.00, 40),
('Fideos Matarazzo 500g', 900.00, 60),
('Aceite Natura 1.5L', 2500.00, 25),
('Azúcar Ledesma 1kg', 1100.00, 45),
('Yerba Taragüí 1kg', 3200.00, 35),
('Coca-Cola 2.25L', 1800.00, 80),
('Galletitas Oreo', 950.00, 55),
('Queso Cremoso 1kg', 4500.00, 15),
('Café Nescafé 170g', 2800.00, 40),
('Manteca La Serenísima 200g', 1600.00, 35),
('Harina 0000 Blancaflor 1kg', 750.00, 70),
('Mayonesa Hellmanns 475g', 2200.00, 45),
('Gaseosa Sprite 2.25L', 1700.00, 60),
('Cerveza Quilmes 1L', 1350.00, 90),
('Vino Toro Tinto 750ml', 3500.00, 25),
('Agua Mineral Villavicencio 2L', 650.00, 100),
('Jabón en Polvo Skip 800g', 2400.00, 40),
('Papel Higiénico Higienol x4', 1850.00, 65),
('Shampoo Sedal 350ml', 2100.00, 50),
('Detergente Magistral 750ml', 1450.00, 55),
('Desodorante Rexona', 1950.00, 45),
('Atún La Campagnola', 1250.00, 70),
('Mermelada Arcor 450g', 1550.00, 40);