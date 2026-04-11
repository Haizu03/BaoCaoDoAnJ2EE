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
-- Table structure for table `brands`
--

DROP TABLE IF EXISTS `brands`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `brands` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `description` text,
  `is_active` bit(1) NOT NULL,
  `logo_url` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `slug` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKpnhnc9urm6fro7oseu9vka70q` (`slug`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `brands`
--

LOCK TABLES `brands` WRITE;
/*!40000 ALTER TABLE `brands` DISABLE KEYS */;
INSERT INTO `brands` VALUES (1,'2026-04-04 10:38:33.322106','Thương hiệu sản phẩm hữu cơ tự nhiên cho thú cưng',_binary '','https://via.placeholder.com/150x60/7c3aed/white?text=Bio+Organic','Bio Organic','bio-organic'),(2,'2026-04-04 10:38:33.327425','Thương hiệu thức ăn cao cấp hàng đầu thế giới',_binary '','https://via.placeholder.com/150x60/b45309/white?text=Royal+Canin','Royal Canin','royal-canin'),(3,'2026-04-04 10:38:33.332490','Sản phẩm chăm sóc thú cưng chất lượng cao',_binary '','https://via.placeholder.com/150x60/059669/white?text=PawLife','PawLife','pawlife'),(4,'2026-04-04 10:38:33.337854','Phụ kiện và đồ chơi thú cưng đa dạng',_binary '','https://via.placeholder.com/150x60/db2777/white?text=PetLove','PetLove','petlove'),(5,'2026-04-05 16:18:24.844939','Thiết bị và sản phẩm hỗ trợ chăm sóc sức khỏe thú cưng',_binary '','https://via.placeholder.com/150x60/2563eb/white?text=VetCare+Plus','VetCare Plus','vetcare-plus'),(6,'2026-04-05 16:18:24.850952','Đồ chơi, phụ kiện và sản phẩm giải trí cho thú cưng',_binary '','https://via.placeholder.com/150x60/f59e0b/white?text=Happy+Tails','Happy Tails','happy-tails'),(7,'2026-04-05 16:18:24.857954','Thức ăn và sản phẩm thiên nhiên dành cho chó mèo',_binary '','https://via.placeholder.com/150x60/16a34a/white?text=Nature+Paw','Nature Paw','nature-paw'),(8,'2026-04-05 16:18:24.864952','Thương hiệu chăm sóc toàn diện cho thú cưng tại salon và tại nhà',_binary '','https://via.placeholder.com/150x60/ec4899/white?text=FurEver+Care','FurEver Care','furever-care');
/*!40000 ALTER TABLE `brands` ENABLE KEYS */;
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
