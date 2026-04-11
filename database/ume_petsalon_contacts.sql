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
-- Table structure for table `contacts`
--

DROP TABLE IF EXISTS `contacts`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `contacts` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `admin_note` text,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `full_name` varchar(255) DEFAULT NULL,
  `message` text,
  `phone` varchar(255) DEFAULT NULL,
  `status` enum('CLOSED','NEW','READ','REPLIED') DEFAULT NULL,
  `subject` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contacts`
--

LOCK TABLES `contacts` WRITE;
/*!40000 ALTER TABLE `contacts` DISABLE KEYS */;
INSERT INTO `contacts` VALUES (1,NULL,'2026-04-04 23:48:30.906562','vungochai02102003@gmail.com','Hải Vũ','Không','0388867089','READ','Mua bán thú cưng'),(2,NULL,'2026-04-05 16:18:25.103001','trang.pet@gmail.com','Nguyễn Thu Trang','Mèo Anh lông dài của mình cần cắt tỉa cuối tuần này, salon còn lịch không?','0901234567','NEW','Đặt lịch grooming cho mèo'),(3,'Đã gửi gợi ý qua email.','2026-04-05 16:18:25.108001','taile@gmail.com','Lê Hữu Tài','Mình cần tư vấn loại hạt mềm bụng cho chó Poodle 8 tháng tuổi.','0912345678','REPLIED','Tư vấn thức ăn cho chó Poodle'),(4,'Đã hỗ trợ hoàn phí ship.','2026-04-05 16:18:25.112001','baongoc@gmail.com','Phạm Bảo Ngọc','Đơn hàng của mình giao chậm 2 ngày, nhờ shop kiểm tra giúp.','0934567890','CLOSED','Phản ánh đơn hàng giao chậm'),(5,NULL,'2026-04-05 16:18:25.117000','giahannn@gmail.com','Trần Gia Hân','Salon có giữ chó qua đêm 2 ngày dịp lễ không?','0977123456','NEW','Hỏi về khách sạn thú cưng'),(6,NULL,'2026-04-05 16:18:25.121002','minhkhoa@gmail.com','Võ Minh Khoa','Mình muốn đổi lịch hẹn từ chiều sang buổi sáng ngày mai.','0988123456','READ','Đổi lịch hẹn'),(7,'Đã gửi bảng giá combo spa.','2026-04-05 16:18:25.126003','thaovy@gmail.com','Đặng Thảo Vy','Combo spa cho chó 7kg gồm những gì và giá bao nhiêu?','0966123456','REPLIED','Hỏi về combo spa'),(8,'Đã đổi sản phẩm mới cho khách.','2026-04-05 16:18:25.130001','quockhanh@gmail.com','Ngô Quốc Khánh','Vòng cổ thông minh mới mua bị lỗi sạc, shop hỗ trợ giúp mình.','0944123456','CLOSED','Bảo hành sản phẩm');
/*!40000 ALTER TABLE `contacts` ENABLE KEYS */;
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
