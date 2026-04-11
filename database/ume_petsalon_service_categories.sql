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
-- Table structure for table `service_categories`
--

DROP TABLE IF EXISTS `service_categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `service_categories` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `description` text,
  `image_url` varchar(255) DEFAULT NULL,
  `is_active` bit(1) NOT NULL,
  `name` varchar(255) NOT NULL,
  `parent_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK1lggon6dtecbuwkkf706i1a15` (`parent_id`),
  CONSTRAINT `FK1lggon6dtecbuwkkf706i1a15` FOREIGN KEY (`parent_id`) REFERENCES `service_categories` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `service_categories`
--

LOCK TABLES `service_categories` WRITE;
/*!40000 ALTER TABLE `service_categories` DISABLE KEYS */;
INSERT INTO `service_categories` VALUES (1,'2026-04-04 23:17:52.361310','Khám sức khỏe, tiêm phòng và tư vấn định kỳ cho thú cưng','/images/services/kham-suc-khoe-tong-quat.png',_binary '','Chăm sóc sức khỏe',NULL),(2,'2026-04-04 23:17:52.390456','Cắt tỉa lông, cắt móng và vệ sinh tai chuyên nghiệp','/images/services/cat-tia-long-cho.png',_binary '','Grooming',NULL),(3,'2026-04-04 23:17:52.394457','Spa, massage và thư giãn cho thú cưng','/images/services/spa-thu-gian.png',_binary '','Spa & Thư giãn',NULL),(4,'2026-04-04 23:17:52.397500','Tắm sạch, sấy khô và khử mùi cho chó mèo','/images/services/tam-meo.png',_binary '','Tắm & Vệ sinh',NULL),(5,'2026-04-05 16:18:24.881959','Lưu trú ngắn hạn, chăm sóc và theo dõi thú cưng qua đêm','/images/services/spa-thu-gian.png',_binary '','Khách sạn thú cưng',NULL),(6,'2026-04-05 16:18:24.888957','Huấn luyện đi vệ sinh đúng chỗ, nghe lệnh và giao tiếp cơ bản','/images/services/cat-mong-ve-sinh-tai.png',_binary '','Huấn luyện cơ bản',NULL),(7,'2026-04-05 16:18:24.897370','Vệ sinh răng miệng, khử mùi hôi và chăm sóc nướu cho thú cưng','/images/services/kham-suc-khoe-tong-quat.png',_binary '','Chăm sóc răng miệng',NULL),(8,'2026-04-05 16:18:24.903370','Tắm gội, cắt tỉa và tư vấn chăm sóc tại nhà theo lịch hẹn','/images/services/tam-meo.png',_binary '','Dịch vụ tại nhà',NULL);
/*!40000 ALTER TABLE `service_categories` ENABLE KEYS */;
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
