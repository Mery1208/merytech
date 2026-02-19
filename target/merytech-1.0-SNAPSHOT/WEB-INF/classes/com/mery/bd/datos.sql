
-- 1. INICIALIZACIÓN DE LA BASE DE DATOS
-- La aplicación utiliza el esquema `merytech` según context.xml,
-- así que creamos/limpiamos esa base en lugar de `tienda_on_line`.
DROP DATABASE IF EXISTS `merytech`;
CREATE DATABASE `merytech` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `merytech`;


-- 2. TABLA CATEGORIAS
CREATE TABLE `categorias` (
  `IdCategoria` tinyint NOT NULL AUTO_INCREMENT COMMENT 'Clave primaria 1 byte',
  `Nombre` varchar(40) NOT NULL,
  `Imagen` varchar(30) DEFAULT 'default.jpg',
  PRIMARY KEY (`IdCategoria`)
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4;

-- Volcado de datos para la tabla `categorias`
LOCK TABLES `categorias` WRITE;
INSERT INTO `categorias` VALUES (1,'Placas Base','default.jpg'),(2,'Procesadores','default.jpg'),(3,'Discos Duros','default.jpg'),(4,'Intel Placas','14259451186728691.jpg'),(5,'Amd Placas','14259451301832677.jpg'),(7,'Memoria Ram','10905.jpg'),(9,'Gráficas','44415-tarjetasgraficas.jpg'),(11,'Sata','14259455771489321.jpg'),(13,'Ssd','14259455894536146.jpg'),(14,'Externos','default.jpg'),(18,'NVidia','14259458625293893.jpg'),(19,'Intel Socket 1150','14259444204055460.jpg'),(20,'Amd Socket AM3','14259449062732937.jpg'),(21,'Ddr3','default.jpg'),(22,'Ddr4','default.jpg'),(23,'Otros','default.jpg'),(24,'Cajas','default.jpg'),(25,'Fuentes','default.jpg'),(26,'Perifericos','default.jpg'),(27,'Servicios','default.jpg'),(28,'Sobremesa','default.jpg'),(29,'Amd','14259458772039704.jpg'),(30,'Portatiles','default.jpg');
UNLOCK TABLES;

-- 3. TABLA PRODUCTOS
CREATE TABLE `productos` (
  `IdProducto` smallint NOT NULL AUTO_INCREMENT COMMENT 'Clave primaria 2 bytes',
  `IdCategoria` tinyint NOT NULL,
  `Nombre` varchar(100) NOT NULL,
  `Descripcion` mediumtext,
  `Precio` decimal(6,2) UNSIGNED NOT NULL,
  `Marca` varchar(40) NOT NULL,
  `Imagen` varchar(30) DEFAULT 'default.jpg',
  PRIMARY KEY (`IdProducto`),
  KEY `fk_productos_categorias` (`IdCategoria`),
  CONSTRAINT `fk_productos_categorias` FOREIGN KEY (`IdCategoria`) REFERENCES `categorias` (`IdCategoria`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=46 DEFAULT CHARSET=utf8mb4;

-- Volcado de datos para la tabla `productos`
LOCK TABLES `productos` WRITE;
INSERT INTO `productos` VALUES (1,19,'Procesador - Intel Celeron G1840 2.8Ghz Box','Gran rendimiento con un coste realmente ajustado',40.00,'Intel','intelsocket/14258595863011386'),(2,19,'Procesador - Intel Core i3-4160 3.6Ghz','Ventajas: Temperaturas, velocidad, precio, juego sin cuello de botella.',115.00,'Intel','intelsocket/14258596261238775'),(3,19,'Procesador - Intel Core i7-4790 3.6Ghz Box','Un gran procesador con el que podrás hacer de todo, sin miedo a sobrecargas.',307.00,'Intel','intelsocket/14258596456403026'),(4,4,'Asrock H81M-DGS R2.0','ASRock tiene el compromiso de utilizar materiales de alta calidad para construir las mejores placas base...',50.00,'ASRock','intelplacas/14258596788795874'),(5,4,'Asus Z97-P','Placa base Z97 ATX con M.2, un sonido cristalino...',104.00,'Asus','intelplacas/14258597882993929'),(6,21,'Corsair Value Select DDR3','Corsair se ha construído su reputación sobre memorias...',23.00,'Corsair','ddr/1425859809743367'),(7,21,'Kingston HyperX Fury Blue DDR3','Métete de lleno en el juego con HyperX® FURY...',76.00,'Nullware','ddr/14258598408685564'),(8,13,'Corsair Force Series GS 240GB SSD','SSD Unformatted Capacity 240 GB...',160.00,'Corsair','ssd/14258598595531097'),(9,11,'WD Green 2TB SATA3','A medida que aumentan las capacidades de los discos duros...',83.00,'WD','sata/14258598806748517'),(10,11,'Toshiba DT01ACA100 1TB','La unidad de disco duro de 1 TB, 7200 RPM...',55.00,'Toshiba','sata/14258599051224205'),(11,11,'Seagate NAS HDD 3TB SATA3','La última incorporación a la familia de discos duros Seagate...',130.00,'Seagate','sata/14258599258789866'),(12,24,'AeroCool VS-3 Advance Gaming','V-3 Avance se han diseñado con los jugadores en mente...',50.00,'AeroCool','cajas/14258599593061856'),(13,24,'Corsair Carbide 500R ','Semitorre ATX con exteriores en color blaco...',130.00,'Corsair','cajas/14258599963833145'),(14,24,'Sharkoon T9 Value','Las carcasas de la serie de values T9 ATX...',52.00,'Sharkoon','cajas/1425860048176368'),(15,24,'Thermaltake Urban S31','Semitorre ATX con interior y exterior en color negro...',80.00,'Thermaltake','cajas/14258599593066781'),(16,25,'AeroCool Strike-X Power 500W','Fuente de alimentación de 500W con certificación...',50.00,'AeroCool','fuentes/1425860068533324'),(17,20,'AMD A6-5400K 3.60Ghz','Gran procesador que deja jugar a todas las novedades...',45.00,'Amd','procesadores/14259002582733318'),(18,20,'AMD A10-6790K 4.0Ghz','Presentamos uno de los modelos que forma parte de la nueva generación...',121.00,'Amd','procesadores/14259004443579828'),(19,5,'Asrock FM2A78M-HD+','Esta placa base es compatible con ambas APU AMD...',56.00,'Asrock','placasbase/14259007383287952'),(20,5,'Asus A88X-PLUS','Motherboard A88X con FM2 + Socket impulsa gráficos...',82.00,'Asus','placasbase/142590093129469'),(21,5,'MSI A88X-G45 Gaming Assasin´s Creed','Te presentamos la A88X-G45 Gaming de MSI...',130.00,'MSI','placasbase/14259011651887716'),(22,21,'Crucial DDR3 1600 8GB','Te presentamos la memoria de 8GB DDR3 1600 CL11...',68.00,'Crucial','memoriaram/14259017017189296'),(23,21,'G.Skill Ripjaws X DDR3 2x4GB','Excelente kit de memorias de 8GB compuesto por 2 módulos...',71.00,'G.Skill','memoriaram/14259018903339060'),(24,11,'Hitachi Deskstar 7K4000 4TB','Capacidad de disco duro 4000 GB...',190.00,'Hitachi','sata/14259024564658095'),(25,14,'WD My Passport Ultra 2TB','El software de copia de seguridad automática WD SmartWare Pro...',103.00,'WD','discosduros/14259263687487137'),(26,14,'Toshiba STOR.E Slim Mac 1TB','Almacene datos con seguridad en los nuevos discos duros externos...',73.00,'Toshiba','discosduros/14259265459128167'),(27,14,'WD My Cloud 6TB','My Cloud 6TB Finalmente, una nube en exclusiva...',361.00,'WD','discosduros/14259268460728273'),(28,14,'WD My Passport AV-TV 1TB','My Passport AV-TV 1TB Conecte el disco de almacenamiento...',98.00,'WD','discosduros/14259271214459522'),(29,18,'Asus GeForce GT730 Silent','Te presentamos la ASUS 0dB GT730, sin ventilador...',64.00,'Asus','graficas/14259388993036489'),(30,29,'MSI Radeon R9 270X Gaming','PRE overclockeado La mayoría de las tarjetas gráficas MSI...',200.00,'Msi','graficas/14259392971966117'),(31,29,'Sapphire R9 280X Vapor-X Tri-X','Extraordinaria potencia gráfica la de esta nueva gráfica...',253.00,'Sapphire','graficas/14259396172475971'),(32,18,'Gigabyte GeForce GT 730','El uso de componentes de alta calidad en las tarjetas gráficas...',69.00,'Gigabyte','graficas/14259400450995737'),(33,26,'Acer V246HLbmd 24\"','Te presentamos el Acer V246HLbmd, un monitor con pantalla de 24\"...',137.00,'Acer','otros/14259415615327000'),(34,26,'Corsair Raptor M45 Óptico','Está pensado para mejorar el rendimiento del juego...',30.00,'Corsair','otros/14259417302504633'),(35,26,'Creative Inspire T3150','Escucha música sin cables con los T3150 Wireless...',52.00,'Creative','otros/14259418824986234'),(36,26,'Rapoo 8000 Teclado','Compacto y fiable. El diseño compacto y elegante...',29.00,'Rapoo','otros/14259421014843590'),(37,28,'Apple iMac i5','Nuevo iMac (Late 2013) Nuevo diseño ultrafino...',1259.00,'Apple','sobremesa/14259847107819125'),(38,28,'PcCom Gaming Battle','Una vez más Pc Componentes sorprende a la industria...',460.00,'PcCom','sobremesa/14259855332532378'),(39,30,'Asus X553MA Intel Celeron N2840','Portátiles de 15,6\" diseñados pensando en el usuario...',269.00,'Asus','portatiles/14260653307209582'),(40,30,'MSI GP60 2PE-422XES i5','Te presentamos el GP60 2PE (Leopard) 422XES...',659.00,'MSI','portatiles/14260656670443987'),(41,30,'MacBook Pro Retina i7/16GB','El MacBook Pro con pantalla Retina sorprende...',1900.00,'Apple','portatiles/14260660787342896'),(42,27,'Garantía 6 meses','NullWare te ofrece una extensión de garantía...',100.00,'Nullware','otros/14260675109793995'),(43,27,'Montaje','Montaje de ordenadores con Configuración establecida...',30.00,'Nullware','otros/14260700800476322'),(44,27,'Análisis PC','En NullWare te ofrecemos realizar un análisis...',30.00,'Nullware','servicios/14260704823374595'),(45,22,'G.Skill RipJaws 4 DDR4','G.SKILL Ripjaws 4 series DDR4 es una memoria...',230.00,'G.Skill','ddr/1426158266734276');
UNLOCK TABLES;

-- 4. TABLA USUARIOS
CREATE TABLE `usuarios` (
  `IdUsuario` smallint NOT NULL AUTO_INCREMENT COMMENT 'Clave primaria 2 bytes',
  `Email` varchar(50) NOT NULL,
  `Password` varchar(100) NOT NULL COMMENT 'MD5 hash',
  `Nombre` varchar(20) NOT NULL,
  `Apellidos` varchar(30) NOT NULL,
  `NIF` char(9) NOT NULL,
  `Telefono` char(9) DEFAULT NULL,
  `Direccion` varchar(40) NOT NULL,
  `CodigoPostal` char(5) NOT NULL,
  `Localidad` varchar(40) NOT NULL,
  `Provincia` varchar(30) NOT NULL,
  `UltimoAcceso` datetime DEFAULT NULL,
  `Avatar` varchar(30) DEFAULT 'default.jpg',
  PRIMARY KEY (`IdUsuario`),
  UNIQUE KEY `Email_UNIQUE` (`Email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Datos de prueba para usuarios (Password '1234' en MD5)
LOCK TABLES `usuarios` WRITE;
INSERT INTO `usuarios` (Email, Password, Nombre, Apellidos, NIF, Telefono, Direccion, CodigoPostal, Localidad, Provincia, Avatar) VALUES 
('admin@tienda.com', '81dc9bdb52d04dc20036dbd8313ed055', 'Administrador', 'Principal', '00000000T', '666111222', 'C/ Admin 1', '28001', 'Madrid', 'Madrid', 'default.jpg'),
('cliente@tienda.com', '81dc9bdb52d04dc20036dbd8313ed055', 'Juan', 'Pérez', '12345678Z', '666333444', 'Avda. Libertad', '06800', 'Mérida', 'Badajoz', 'default.jpg');
UNLOCK TABLES;


-- 5. TABLA PEDIDOS
CREATE TABLE `pedidos` (
  `IdPedido` smallint NOT NULL AUTO_INCREMENT COMMENT 'Clave primaria 2 bytes',
  `Fecha` date DEFAULT NULL,
  `Estado` char(1) DEFAULT 'c' COMMENT 'c- carrito, f - finalizado',
  `IdUsuario` smallint NOT NULL,
  `Importe` decimal(6,2) UNSIGNED DEFAULT NULL,
  `Iva` decimal(6,2) UNSIGNED DEFAULT NULL,
  PRIMARY KEY (`IdPedido`),
  KEY `fk_pedidos_usuarios_idx` (`IdUsuario`),
  CONSTRAINT `fk_pedidos_usuarios` FOREIGN KEY (`IdUsuario`) REFERENCES `usuarios` (`IdUsuario`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- 6. TABLA LINEASPEDIDOS

CREATE TABLE `lineaspedidos` (
  `IdLinea` smallint NOT NULL AUTO_INCREMENT COMMENT 'Clave primaria 2 bytes',
  `IdPedido` smallint NOT NULL,
  `IdProducto` smallint NOT NULL,
  `Cantidad` smallint UNSIGNED NOT NULL,
  PRIMARY KEY (`IdLinea`),
  KEY `fk_lineas_pedidos_idx` (`IdPedido`),
  KEY `fk_lineas_productos_idx` (`IdProducto`),
  CONSTRAINT `fk_lineas_pedidos` FOREIGN KEY (`IdPedido`) REFERENCES `pedidos` (`IdPedido`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_lineas_productos` FOREIGN KEY (`IdProducto`) REFERENCES `productos` (`IdProducto`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- 7. CREACIÓN DE USUARIO DE BASE DE DATOS
-- El datasource utiliza las credenciales merytech_user/merytech123.
CREATE USER IF NOT EXISTS 'merytech_user'@'%' IDENTIFIED BY 'merytech123';
GRANT ALL PRIVILEGES ON merytech.* TO 'merytech_user'@'%';
FLUSH PRIVILEGES;