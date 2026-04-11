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
-- Table structure for table `promotions`
--

DROP TABLE IF EXISTS `promotions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `promotions` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `code` varchar(255) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `discount_type` enum('FIXED','PERCENTAGE') DEFAULT NULL,
  `discount_value` decimal(38,2) DEFAULT NULL,
  `end_date` datetime(6) DEFAULT NULL,
  `is_active` bit(1) NOT NULL,
  `max_discount` decimal(38,2) DEFAULT NULL,
  `min_order_amount` decimal(38,2) DEFAULT NULL,
  `start_date` datetime(6) DEFAULT NULL,
  `usage_limit` int DEFAULT NULL,
  `used_count` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKjdho73ymbyu46p2hh562dk4kk` (`code`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `promotions`
--

LOCK TABLES `promotions` WRITE;
/*!40000 ALTER TABLE `promotions` DISABLE KEYS */;
INSERT INTO `promotions` VALUES (1,'Giam20','2026-04-05 15:41:56.698701','Khi mua thú cưng sử dụng khuyến mãi ','PERCENTAGE',20.00,'2027-02-03 10:00:00.000000',_binary '',200000.00,100000.00,'2026-02-03 10:00:00.000000',5,0),(2,'SPA10','2026-04-05 16:18:25.063899','Giảm 10% cho dịch vụ spa thư giãn','PERCENTAGE',10.00,'2026-06-05 16:18:25.061898',_binary '',NULL,150000.00,'2026-03-26 16:18:25.061898',30,4),(3,'NEWPET50','2026-04-05 16:18:25.069911','Khách hàng mới giảm trực tiếp 50.000đ','FIXED',50000.00,'2026-07-05 16:18:25.067905',_binary '',50000.00,300000.00,'2026-03-21 16:18:25.067905',50,12),(4,'CATDAY15','2026-04-05 16:18:25.074911','Ưu đãi 15% cho dịch vụ mèo vào thứ 3','PERCENTAGE',15.00,'2026-05-05 16:18:25.072910',_binary '',NULL,120000.00,'2026-03-31 16:18:25.072910',20,6),(5,'DOGSPA99','2026-04-05 16:18:25.079915','Combo spa chó chỉ từ 99.000đ','FIXED',99000.00,'2026-04-25 16:18:25.077909',_binary '',99000.00,400000.00,'2026-03-05 16:18:25.077909',15,7),(6,'SUMMER25','2026-04-05 16:18:25.084916','Khuyến mãi mùa hè giảm 25% phụ kiện','PERCENTAGE',25.00,'2026-08-05 16:18:25.082915',_binary '',NULL,250000.00,'2026-03-16 16:18:25.082915',100,40),(7,'FREESHIP30','2026-04-05 16:18:25.089915','Giảm 30.000đ phí vận chuyển cho đơn online','FIXED',30000.00,'2026-05-05 16:18:25.087916',_binary '',30000.00,199000.00,'2026-03-29 16:18:25.087916',80,23),(8,'VIPCARE12','2026-04-05 16:18:25.093916','Ưu đãi 12% cho khách hàng thân thiết','PERCENTAGE',12.00,'2026-10-05 16:18:25.092914',_binary '',NULL,500000.00,'2026-02-05 16:18:25.092914',200,56);
/*!40000 ALTER TABLE `promotions` ENABLE KEYS */;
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
