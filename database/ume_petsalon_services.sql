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
-- Table structure for table `services`
--

DROP TABLE IF EXISTS `services`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `services` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `average_rating` double DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `description` text,
  `duration_minutes` int DEFAULT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `is_active` bit(1) NOT NULL,
  `is_featured` bit(1) NOT NULL,
  `name` varchar(255) NOT NULL,
  `price` decimal(38,2) NOT NULL,
  `total_reviews` int DEFAULT NULL,
  `category_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKfffr4emayc2n4uq3yv618d9j0` (`category_id`),
  CONSTRAINT `FKfffr4emayc2n4uq3yv618d9j0` FOREIGN KEY (`category_id`) REFERENCES `service_categories` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `services`
--

LOCK TABLES `services` WRITE;
/*!40000 ALTER TABLE `services` DISABLE KEYS */;
INSERT INTO `services` VALUES (1,0,'2026-04-04 23:17:52.413884','Trọn gói tắm và cắt tỉa lông cho mèo',30,'/images/services/cat-tam-cat-tia-meo.png',_binary '',_binary '','Combo tắm + cắt tỉa mèo',250000.00,0,4),(2,0,'2026-04-04 23:17:52.420399','Cắt móng và vệ sinh tai chuyên nghiệp',30,'/images/services/cat-mong-ve-sinh-tai.png',_binary '',_binary '','Cắt móng + vệ sinh tai',80000.00,0,2),(3,0,'2026-04-04 23:17:52.424402','Cắt tỉa lông chuyên nghiệp cho chó, tạo kiểu theo yêu cầu',30,'/images/services/cat-tia-long-cho.png',_binary '',_binary '','Cắt tỉa lông chó',150000.00,0,2),(4,0,'2026-04-04 23:17:52.429494','Cắt tỉa lông chuyên nghiệp cho mèo, nhẹ nhàng và an toàn',30,'/images/services/cat-tia-long-meo.png',_binary '',_binary '','Cắt tỉa lông mèo',180000.00,0,2),(5,0,'2026-04-04 23:17:52.433492','Khám sức khỏe tổng quát cho thú cưng, tư vấn dinh dưỡng',30,'/images/services/kham-suc-khoe-tong-quat.png',_binary '',_binary '\0','Khám sức khỏe tổng quát',200000.00,0,1),(6,0,'2026-04-04 23:17:52.436576','Dịch vụ spa cao cấp, massage thư giãn cho thú cưng',30,'/images/services/spa-thu-gian.png',_binary '',_binary '','Spa thư giãn cho thú cưng',350000.00,0,3),(7,0,'2026-04-04 23:17:52.441088','Tiêm phòng vaccine đầy đủ cho chó mèo',30,'/images/services/tiem-phong-vaccine.png',_binary '',_binary '\0','Tiêm phòng vaccine',300000.00,0,1),(8,0,'2026-04-04 23:17:52.445594','Tư vấn dinh dưỡng định kỳ cho chó',10,'/images/services/tu-van-dinh-ky.png',_binary '',_binary '\0','Tư vấn dinh dưỡng định kỳ cho chó',100000.00,0,1),(9,0,'2026-04-04 23:17:52.448602','Tắm sạch, sấy khô cho chó trên 10kg',30,'/images/services/cat-tam-cho-lon.png',_binary '',_binary '\0','Tắm chó lớn (trên 10kg)',150000.00,0,4),(10,0,'2026-04-04 23:17:52.451600','Tắm sạch, sấy khô cho chó dưới 10kg',30,'/images/services/cat-tam-cho-nho.png',_binary '',_binary '\0','Tắm chó nhỏ (dưới 10kg)',100000.00,0,4),(11,0,'2026-04-04 23:17:52.455602','Tắm sạch, sấy khô cho mèo, dùng sữa tắm chuyên dụng',30,'/images/services/tam-meo.png',_binary '',_binary '\0','Tắm mèo',120000.00,0,4),(12,0,'2026-04-05 16:18:24.968370','Làm sạch răng miệng, giảm mùi hôi và chăm sóc nướu',20,'/images/services/kham-suc-khoe-tong-quat.png',_binary '',_binary '\0','Đánh răng & khử mùi miệng',90000.00,0,1),(13,0,'2026-04-05 16:18:24.975371','Massage nhẹ nhàng giúp thú cưng thư giãn và giảm căng thẳng',25,'/images/services/spa-thu-gian.png',_binary '',_binary '\0','Massage thư giãn toàn thân',180000.00,0,3),(14,0,'2026-04-05 16:18:24.981374','Chăm sóc răng miệng chuyên sâu cho chó mèo theo định kỳ',35,'/images/services/kham-suc-khoe-tong-quat.png',_binary '',_binary '\0','Vệ sinh răng miệng chuyên sâu',220000.00,0,1),(15,0,'2026-04-05 16:18:24.989373','Tắm, ủ dưỡng và sấy tạo phồng giúp lông mềm mượt',40,'/images/services/tam-meo.png',_binary '',_binary '','Tắm dưỡng lông cao cấp',190000.00,0,4),(16,0,'2026-04-05 16:18:24.995885','Tắm, sấy, cắt móng và vệ sinh tai cho chó nhỏ',45,'/images/services/cat-tia-long-cho.png',_binary '',_binary '','Combo grooming chó nhỏ',230000.00,0,2);
/*!40000 ALTER TABLE `services` ENABLE KEYS */;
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
