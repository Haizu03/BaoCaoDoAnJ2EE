-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: ume_petsalon
-- ------------------------------------------------------
-- Server version	9.6.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'e300356e-160d-11f1-8ec7-e89c2593f809:1-460';

--
-- Table structure for table `order_items`
--

DROP TABLE IF EXISTS `order_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_items` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `item_type` varchar(255) DEFAULT NULL,
  `product_image` varchar(255) DEFAULT NULL,
  `product_name` varchar(255) DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `total_price` decimal(38,2) DEFAULT NULL,
  `unit_price` decimal(38,2) DEFAULT NULL,
  `order_id` bigint NOT NULL,
  `pet_id` bigint DEFAULT NULL,
  `product_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKbioxgbv59vetrxe0ejfubep1w` (`order_id`),
  KEY `FKjraxxv3ln9kwfx992898hkhhk` (`pet_id`),
  KEY `FKocimc7dtr037rh4ls4l95nlfi` (`product_id`),
  CONSTRAINT `FKbioxgbv59vetrxe0ejfubep1w` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`),
  CONSTRAINT `FKjraxxv3ln9kwfx992898hkhhk` FOREIGN KEY (`pet_id`) REFERENCES `pets` (`id`),
  CONSTRAINT `FKocimc7dtr037rh4ls4l95nlfi` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_items`
--

LOCK TABLES `order_items` WRITE;
/*!40000 ALTER TABLE `order_items` DISABLE KEYS */;
INSERT INTO `order_items` VALUES (1,'pet','/uploads/pets/eb661f47-6c60-4217-bfbe-2d8d13a42420.jpg','Kipp (Nhận nuôi)',1,0.00,0.00,1,2,NULL),(2,'product','https://images.unsplash.com/photo-1576671081837-49000212a370?w=400&q=80','Thuốc Nhỏ Gáy Trị Ve Rận Chó Mèo',1,95000.00,95000.00,2,NULL,14),(3,'product','/uploads/products/75859a46-e33e-4281-b4c6-9b6359eb7431.jpg','Kem Dưỡng Lông Archives - KRILL',1,140000.00,140000.00,2,NULL,15),(4,'pet','/uploads/pets/fd145c9e-2163-484b-ba0a-d8730a94f3b8.webp','Lupp (Mua)',1,24000000.00,24000000.00,2,16,NULL),(5,'pet','/uploads/pets/faa1f86d-7b8e-4a90-8d88-25876d09c9bf.jpg','Soudi (Mua)',1,16000000.00,16000000.00,2,15,NULL),(6,'product','/uploads/products/75859a46-e33e-4281-b4c6-9b6359eb7431.jpg','Kem Dưỡng Lông Archives - KRILL',1,140000.00,140000.00,3,NULL,15),(7,'product','https://images.unsplash.com/photo-1601758124510-52d02ddb7cbd?w=400&q=80','Dây Dắt Chó Tự Thu 5 Mét',1,125000.00,125000.00,3,NULL,13),(8,'pet','/uploads/pets/faa1f86d-7b8e-4a90-8d88-25876d09c9bf.jpg','Soudi (Mua)',1,16000000.00,16000000.00,3,15,NULL),(9,'pet','/uploads/pets/5945382c-bc98-4a9f-a410-c683c3a7ba9c.jpg','Jeyyze (Mua)',1,15000000.00,15000000.00,3,14,NULL),(10,'product','https://images.unsplash.com/photo-1576671081837-49000212a370?w=400&q=80','Thuốc Nhỏ Gáy Trị Ve Rận Chó Mèo',1,95000.00,95000.00,4,NULL,14),(11,'product','https://images.unsplash.com/photo-1601758124510-52d02ddb7cbd?w=400&q=80','Dây Dắt Chó Tự Thu 5 Mét',1,125000.00,125000.00,4,NULL,13),(12,'product','/uploads/products/75859a46-e33e-4281-b4c6-9b6359eb7431.jpg','Kem Dưỡng Lông Archives - KRILL',1,140000.00,140000.00,4,NULL,15),(13,'pet','/uploads/pets/faa1f86d-7b8e-4a90-8d88-25876d09c9bf.jpg','Soudi (Mua)',1,16000000.00,16000000.00,4,15,NULL),(14,'pet','/uploads/pets/fd145c9e-2163-484b-ba0a-d8730a94f3b8.webp','Lupp (Mua)',1,24000000.00,24000000.00,4,16,NULL);
/*!40000 ALTER TABLE `order_items` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-11 21:04:39
