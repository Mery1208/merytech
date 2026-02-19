-- ============================================================
-- Script de creación y carga de la base de datos MeryTech
-- Tienda Online - Java EE 7 / Tomcat / MySQL (Docker)
-- ============================================================

-- Crear base de datos
DROP DATABASE IF EXISTS merytech;
CREATE DATABASE merytech CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE merytech;

-- Crear usuario de aplicación
DROP USER IF EXISTS 'merytech_user'@'%';
CREATE USER 'merytech_user'@'%' IDENTIFIED BY 'merytech123';
GRANT ALL PRIVILEGES ON merytech.* TO 'merytech_user'@'%';
FLUSH PRIVILEGES;

-- ============================================================
-- TABLA: categorias
-- ============================================================
CREATE TABLE `categorias` (
  `IdCategoria` tinyint NOT NULL AUTO_INCREMENT,
  `Nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Imagen` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci DEFAULT 'default.jpg',
  PRIMARY KEY (`IdCategoria`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

INSERT INTO `categorias` VALUES
(1,'Placas Base','default.jpg'),
(2,'Procesadores','default.jpg'),
(3,'Discos Duros','default.jpg'),
(4,'Intel Placas','14259451186728691.jpg'),
(5,'Amd Placas','14259451301832677.jpg'),
(7,'Memoria Ram','10905.jpg'),
(9,'Gráficas','44415-tarjetasgraficas.jpg'),
(11,'Sata','14259455771489321.jpg'),
(13,'Ssd','14259455894536146.jpg'),
(14,'Externos','default.jpg'),
(18,'NVidia','14259458625293893.jpg'),
(19,'Intel Socket 1150','14259444204055460.jpg'),
(20,'Amd Socket AM3','14259449062732937.jpg'),
(21,'Ddr3','default.jpg'),
(22,'Ddr4','default.jpg'),
(23,'Otros','default.jpg'),
(24,'Cajas','default.jpg'),
(25,'Fuentes','default.jpg'),
(26,'Perifericos','default.jpg'),
(27,'Servicios','default.jpg'),
(28,'Sobremesa','default.jpg'),
(29,'Amd','14259458772039704.jpg'),
(30,'Portatiles','default.jpg');

-- ============================================================
-- TABLA: productos
-- ============================================================
CREATE TABLE `productos` (
  `IdProducto` smallint NOT NULL AUTO_INCREMENT,
  `IdCategoria` tinyint NOT NULL,
  `Nombre` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Descripcion` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci,
  `Precio` decimal(6,2) unsigned NOT NULL,
  `Marca` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Imagen` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci DEFAULT 'default.jpg',
  PRIMARY KEY (`IdProducto`),
  KEY `categorias_productos` (`IdCategoria`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

INSERT INTO `productos` VALUES
(1,19,'Procesador - Intel Celeron G1840 2.8Ghz Box','Gran rendimiento con un coste realmente ajustado',40.00,'Intel','intelsocket/14258595863011386'),
(2,19,'Procesador - Intel Core i3-4160 3.6Ghz','Ventajas: Temperaturas, velocidad, precio, juego sin cuello de botella.',115.00,'Intel','intelsocket/14258596261238775'),
(3,19,'Procesador - Intel Core i7-4790 3.6Ghz Box','Un gran procesador con el que podrás hacer de todo, sin miedo a sobrecargas.',307.00,'Intel','intelsocket/14258596456403026'),
(4,4,'Asrock H81M-DGS R2.0','ASRock tiene el compromiso de utilizar materiales de alta calidad para construir las mejores placas base.',50.00,'ASRock','intelplacas/14258596788795874'),
(5,4,'Asus Z97-P','Placa base Z97 ATX con M.2, sonido cristalino con Crystal Sound 2 y 5X Protection.',104.00,'Asus','intelplacas/14258597882993929'),
(6,21,'Corsair Value Select DDR3','Memorias de alta fiabilidad creadas para ordenadores estándar.',23.00,'Corsair','ddr/1425859809743367'),
(7,21,'Kingston HyperX Fury Blue DDR3','Métete de lleno en el juego con HyperX FURY. Overclock automático hasta 1866 MHz.',76.00,'Nullware','ddr/14258598408685564'),
(8,13,'Corsair Force Series GS 240GB SSD','SSD 240GB. Max Sequential R/W 555/525 MB/s. Interface SATA 6Gb/s.',160.00,'Corsair','ssd/14258598595531097'),
(9,11,'WD Green 2TB SATA3','Discos WD Caviar Green: equilibrio entre rendimiento, fiabilidad y ahorro de energía.',83.00,'WD','sata/14258598806748517'),
(10,11,'Toshiba DT01ACA100 1TB','Disco duro 1TB, 7200 RPM, 3.5 pulgadas, SATA 6GB/s.',55.00,'Toshiba','sata/14258599051224205'),
(11,11,'Seagate NAS HDD 3TB SATA3','NAS HDD de Seagate, optimizado para sistemas NAS de 1 a 5 bahías.',130.00,'Seagate','sata/14258599258789866'),
(12,24,'AeroCool VS-3 Advance Gaming','Torre gaming con soporte para 6x2.5" o 3.5" HDD.',50.00,'AeroCool','cajas/14258599593061856'),
(13,24,'Corsair Carbide 500R','Semitorre ATX blanca con interior negro. Metal mesh en paneles frontal, superior y lateral.',130.00,'Corsair','cajas/14258599963833145'),
(14,24,'Sharkoon T9 Value','Carcasa ATX serie Value T9 en varios colores.',52.00,'Sharkoon','cajas/1425860048176368'),
(15,24,'Thermaltake Urban S31','Semitorre ATX negra con excelente gestión de cables y dos ventiladores preinstalados.',80.00,'Thermaltake','cajas/14258599593066781'),
(16,25,'AeroCool Strike-X Power 500W','Fuente 500W certificación 80 PLUS BRONZE. Ventilador 139mm silencioso.',50.00,'AeroCool','fuentes/1425860068533324'),
(17,20,'AMD A6-5400K 3.60Ghz','Gran procesador con salida HDMI y gran velocidad de procesamiento.',45.00,'Amd','procesadores/14259002582733318'),
(18,20,'AMD A10-6790K 4.0Ghz','APU Richland con arquitectura Steamroller y gráficos GNC de AMD.',121.00,'Amd','procesadores/14259004443579828'),
(19,5,'Asrock FM2A78M-HD+','Compatible con APU AMD FM2 y FM2+.',56.00,'Asrock','placasbase/14259007383287952'),
(20,5,'Asus A88X-PLUS','Motherboard A88X con FM2+ Socket. GPU Boost hasta 30% de mejora gráfica.',82.00,'Asus','placasbase/142590093129469'),
(21,5,'MSI A88X-G45 Gaming','Placa base AMD FM2+. Incluye código de Assasin Creed Liberation.',130.00,'MSI','placasbase/14259011651887716'),
(22,21,'Crucial DDR3 1600 8GB','Memoria 8GB DDR3 1600 CL11 de Crucial.',68.00,'Crucial','memoriaram/14259017017189296'),
(23,21,'G.Skill Ripjaws X DDR3 2x4GB','Kit 8GB (2x4GB) DDR3 con latencias bajas para rendimiento óptimo.',71.00,'G.Skill','memoriaram/14259018903339060'),
(24,11,'Hitachi Deskstar 7K4000 4TB','Disco duro 4TB, 7200 RPM, SATA III, 64MB caché.',190.00,'Hitachi','sata/14259024564658095'),
(25,14,'WD My Passport Ultra 2TB','Disco externo con software WD SmartWare Pro y soporte Dropbox.',103.00,'WD','discosduros/14259263687487137'),
(26,14,'Toshiba STOR.E Slim Mac 1TB','Disco externo delgado con USB 3.0 y soporte Mac/PC.',73.00,'Toshiba','discosduros/14259265459128167'),
(27,14,'WD My Cloud 6TB','Nube personal 6TB. Acceso desde cualquier dispositivo.',361.00,'WD','discosduros/14259268460728273'),
(28,14,'WD My Passport AV-TV 1TB','Disco para grabar TV en alta calidad.',98.00,'WD','discosduros/14259271214459522'),
(29,18,'Asus GeForce GT730 Silent','Tarjeta gráfica sin ventilador, DirectX 11, HDMI. Diseño 0dB.',64.00,'Asus','graficas/14259388993036489'),
(30,29,'MSI Radeon R9 270X Gaming','Tarjeta gráfica pre-overclockeada de fábrica para máximo rendimiento.',200.00,'Msi','graficas/14259392971966117'),
(31,29,'Sapphire R9 280X Vapor-X Tri-X','Gráfica gama alta con sistema de ventilación Tri-X. Temperatura 27° inferior al disipador de serie.',253.00,'Sapphire','graficas/14259396172475971'),
(32,18,'Gigabyte GeForce GT 730','Tarjeta gráfica con condensadores sólidos Ultra Durable 2.',69.00,'Gigabyte','graficas/14259400450995737'),
(33,26,'Acer V246HLbmd 24"','Monitor 24" LED Full HD, 5ms, 16:9, ángulo visión 170°.',137.00,'Acer','otros/14259415615327000'),
(34,26,'Corsair Raptor M45 Óptico','Ratón gaming 5000 DPI con sistema de peso ajustable y 7 botones programables.',30.00,'Corsair','otros/14259417302504633'),
(35,26,'Creative Inspire T3150','Altavoces con Bluetooth, función IFP y subwoofer orientado hacia abajo.',52.00,'Creative','otros/14259418824986234'),
(36,26,'Rapoo 8000 Teclado','Teclado compacto resistente a salpicaduras.',29.00,'Rapoo','otros/14259421014843590'),
(37,28,'Apple iMac i5','iMac Late 2013 ultrafino. Procesadores Intel 4ª generación, Wi-Fi 802.11ac.',1259.00,'Apple','sobremesa/14259847107819125'),
(38,28,'PcCom Gaming Battle','PC gaming ensamblado por expertos. Máxima velocidad y rendimiento.',460.00,'PcCom','sobremesa/14259855332532378'),
(39,30,'Asus X553MA Intel Celeron N2840','Portátil 15.6" con Smart Gesture, IceCool y SonicMaster.',269.00,'Asus','portatiles/14260653307209582'),
(40,30,'MSI GP60 2PE-422XES i5','Portátil gaming Intel Core i5, NVIDIA GeForce 840M, Cooler Boost.',659.00,'MSI','portatiles/14260656670443987'),
(41,30,'MacBook Pro Retina i7/16GB','MacBook Pro con pantalla Retina, almacenamiento flash, diseño ultrafino.',1900.00,'Apple','portatiles/14260660787342896'),
(42,27,'Garantía 6 meses','Extensión de garantía para productos nuevos comprados desde la web.',100.00,'Nullware','otros/14260675109793995'),
(43,27,'Montaje','Montaje de ordenadores con configuración establecida. Incluye pasta térmica y bridas.',30.00,'Nullware','otros/14260700800476322'),
(44,27,'Análisis PC','Análisis de compatibilidad y mejora. Un experto te asesorará.',30.00,'Nullware','servicios/14260704823374595'),
(45,22,'G.Skill RipJaws 4 DDR4','Memoria DDR4 para plataforma Intel X99. Probada para máximo rendimiento.',230.00,'G.Skill','ddr/1426158266734276');

-- ============================================================
-- TABLA: usuarios
-- ============================================================
CREATE TABLE `usuarios` (
  `IdUsuario` smallint NOT NULL AUTO_INCREMENT,
  `Email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL UNIQUE,
  `Password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Nombre` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Apellidos` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `NIF` char(9) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Telefono` char(9) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci DEFAULT NULL,
  `Direccion` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `CodigoPostal` char(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Localidad` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `Provincia` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci NOT NULL,
  `UltimoAcceso` datetime DEFAULT NULL,
  `Avatar` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci DEFAULT 'default.jpg',
  PRIMARY KEY (`IdUsuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- Usuarios de prueba (password: 'admin123' en MD5 = 0192023a7bbd73250516f069df18b500)
-- password 'test123' en MD5 = cc03e747a6afbbcbf8be7668acfebee5
INSERT INTO `usuarios` VALUES
(1,'admin@merytech.com','0192023a7bbd73250516f069df18b500','Admin','MeryTech','12345678Z','600000001','Calle Mayor 1','28001','Madrid','Madrid',NOW(),'default.jpg'),
(2,'usuario@merytech.com','cc03e747a6afbbcbf8be7668acfebee5','María','García López','87654321X','600000002','Avenida de la Paz 5','08001','Barcelona','Barcelona',NOW(),'default.jpg');

-- ============================================================
-- TABLA: pedidos
-- ============================================================
CREATE TABLE `pedidos` (
  `IdPedido` smallint NOT NULL AUTO_INCREMENT,
  `Fecha` date DEFAULT NULL,
  `Estado` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci DEFAULT 'c' COMMENT 'c=carrito, f=finalizado',
  `IdUsuario` smallint NOT NULL,
  `Importe` decimal(6,2) unsigned DEFAULT NULL,
  `Iva` decimal(6,2) unsigned DEFAULT NULL,
  PRIMARY KEY (`IdPedido`),
  KEY `fk_pedidos_usuario` (`IdUsuario`),
  CONSTRAINT `fk_pedidos_usuario` FOREIGN KEY (`IdUsuario`) REFERENCES `usuarios` (`IdUsuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- ============================================================
-- TABLA: lineaspedidos
-- ============================================================
CREATE TABLE `lineaspedidos` (
  `IdLinea` smallint NOT NULL AUTO_INCREMENT,
  `IdPedido` smallint NOT NULL,
  `IdProducto` smallint NOT NULL,
  `Cantidad` tinyint unsigned NOT NULL DEFAULT 1,
  PRIMARY KEY (`IdLinea`),
  KEY `fk_lineas_pedido` (`IdPedido`),
  KEY `fk_lineas_producto` (`IdProducto`),
  CONSTRAINT `fk_lineas_pedido` FOREIGN KEY (`IdPedido`) REFERENCES `pedidos` (`IdPedido`),
  CONSTRAINT `fk_lineas_producto` FOREIGN KEY (`IdProducto`) REFERENCES `productos` (`IdProducto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

-- ============================================================
-- Pedido de ejemplo finalizado para el usuario 2
-- ============================================================
INSERT INTO `pedidos` VALUES (1, '2026-01-15', 'f', 2, 307.00, 64.47);
INSERT INTO `lineaspedidos` VALUES (1, 1, 3, 1);
