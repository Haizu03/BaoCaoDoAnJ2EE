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
-- Table structure for table `categories`
--

DROP TABLE IF EXISTS `categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categories` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `description` text,
  `display_order` int DEFAULT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `is_active` bit(1) NOT NULL,
  `name` varchar(255) NOT NULL,
  `slug` varchar(255) DEFAULT NULL,
  `parent_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKoul14ho7bctbefv8jywp5v3i2` (`slug`),
  KEY `FKsaok720gsu4u2wrgbk10b5n8d` (`parent_id`),
  CONSTRAINT `FKsaok720gsu4u2wrgbk10b5n8d` FOREIGN KEY (`parent_id`) REFERENCES `categories` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categories`
--

LOCK TABLES `categories` WRITE;
/*!40000 ALTER TABLE `categories` DISABLE KEYS */;
INSERT INTO `categories` VALUES (1,'2026-04-04 10:38:33.280004','Sữa tắm, dầu gội, xịt khử mùi cho thú cưng',1,'https://images.unsplash.com/photo-1583511655857-d19b40a7a54e?w=400&q=80',_binary '','Tắm gội & Vệ sinh','tam-goi-ve-sinh',NULL),(2,'2026-04-04 10:38:33.297670','Thức ăn hạt, pate, snack, vitamin cho thú cưng',2,'https://images.unsplash.com/photo-1601758125946-6ec2ef64daf8?w=400&q=80',_binary '','Thức ăn & Dinh dưỡng','thuc-an-dinh-duong',NULL),(3,'2026-04-04 10:38:33.302785','Vòng cổ, dây dắt, đồ chơi, chuồng, bát ăn',3,'https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=400&q=80',_binary '','Phụ kiện & Đồ chơi','phu-kien-do-choi',NULL),(4,'2026-04-04 10:38:33.308163','Thuốc nhỏ tai, thuốc xổ giun, vitamin tổng hợp',4,'https://images.unsplash.com/photo-1576671081837-49000212a370?w=400&q=80',_binary '','Thuốc & Sức khỏe','thuoc-suc-khoe',NULL),(5,'2026-04-04 10:38:33.313621','Áo, váy, giày, mũ cho chó mèo',5,'https://images.unsplash.com/photo-1548199973-03cce0bbc87b?w=400&q=80',_binary '','Quần áo & Thời trang','quan-ao-thoi-trang',NULL),(6,'2026-04-05 16:18:24.789433','Chuồng, lồng, nhà ngủ và ổ nệm cho thú cưng',6,'https://images.unsplash.com/photo-1517849845537-4d257902454a?w=400&q=80',_binary '','Chuồng & Nhà ở','chuong-nha-o',NULL),(7,'2026-04-05 16:18:24.821938','Túi xách, balo, xe đẩy và phụ kiện di chuyển cho thú cưng',7,'https://images.unsplash.com/photo-1518717758536-85ae29035b6d?w=400&q=80',_binary '','Vận chuyển & Du lịch','van-chuyen-du-lich',NULL),(8,'2026-04-05 16:18:24.828938','Bỉm, khay vệ sinh, xịt hướng dẫn và dụng cụ huấn luyện',8,'https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=400&q=80',_binary '','Huấn luyện & Vệ sinh hành vi','huan-luyen-ve-sinh-hanh-vi',NULL);
/*!40000 ALTER TABLE `categories` ENABLE KEYS */;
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

-- Dump completed on 2026-04-11 21:04:40
