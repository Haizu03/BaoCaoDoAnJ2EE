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
-- Table structure for table `staff`
--

DROP TABLE IF EXISTS `staff`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `staff` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `avatar_url` varchar(255) DEFAULT NULL,
  `average_rating` double DEFAULT NULL,
  `bio` text,
  `created_at` datetime(6) DEFAULT NULL,
  `full_name` varchar(255) NOT NULL,
  `level` varchar(255) DEFAULT NULL,
  `nick_name` varchar(255) DEFAULT NULL,
  `position` varchar(255) DEFAULT NULL,
  `specialties` varchar(255) DEFAULT NULL,
  `staff_code` varchar(255) DEFAULT NULL,
  `status` enum('ACTIVE','INACTIVE','ON_LEAVE') DEFAULT NULL,
  `total_reviews` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKtkv6oqgei31ht6h0jsoj61008` (`staff_code`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `staff`
--

LOCK TABLES `staff` WRITE;
/*!40000 ALTER TABLE `staff` DISABLE KEYS */;
INSERT INTO `staff` VALUES (1,'/uploads/staff/f33da95e-c75d-4850-ad56-b85f9669014d.jpg',0,'4 năm kinh nghiệm ','2026-04-05 15:38:39.199679','Duy Ngu','Lead','Dyn','Bác sĩ thú y','Chăn sóc spa thú cưng','NV0001','ACTIVE',0),(2,'https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=120&q=80',4.8,'Phụ trách grooming và tạo kiểu cho các giống chó nhỏ.','2026-04-05 16:18:25.013886','Nguyễn Minh Anh','Senior','Mina','Groomer','Cắt tỉa lông chó nhỏ','NV0002','ACTIVE',34),(3,'https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=120&q=80',4.7,'Kỹ thuật viên spa nhẹ nhàng, phù hợp thú cưng nhạy cảm.','2026-04-05 16:18:25.023885','Trần Quốc Bảo','Senior','Bảo','Kỹ thuật viên spa','Spa thư giãn, massage','NV0003','ACTIVE',28),(4,'https://images.unsplash.com/photo-1504593811423-6dd665756598?w=120&q=80',4.9,'Theo dõi sức khỏe, tư vấn dinh dưỡng và tiêm phòng định kỳ.','2026-04-05 16:18:25.030885','Lê Hoài Nam','Senior','Nam','Bác sĩ thú y','Khám tổng quát, tiêm phòng','NV0004','ACTIVE',41),(5,'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=120&q=80',4.6,'Phụ trách tắm dưỡng lông và vệ sinh cơ bản cho chó mèo.','2026-04-05 16:18:25.036901','Phạm Thu Hà','Mid','Hà','Chuyên viên chăm sóc','Tắm dưỡng, vệ sinh tai','NV0005','ACTIVE',19),(6,'https://images.unsplash.com/photo-1504257432389-52343af06ae3?w=120&q=80',4.5,'Tạo kiểu lông theo yêu cầu, thao tác cẩn thận và thân thiện.','2026-04-05 16:18:25.042898','Võ Gia Huy','Mid','Huy','Groomer','Cắt tỉa lông mèo, chó lông dài','NV0006','ACTIVE',16),(7,'https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=120&q=80',4.4,'Hỗ trợ khách hàng chọn lịch hẹn và gói chăm sóc phù hợp.','2026-04-05 16:18:25.048899','Đỗ Khánh Linh','Junior','Linh','Chuyên viên tư vấn','Tư vấn dinh dưỡng, lịch chăm sóc','NV0007','ON_LEAVE',12),(8,'https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=120&q=80',4.3,'Hỗ trợ vận hành và chuẩn bị phòng dịch vụ hằng ngày.','2026-04-05 16:18:25.054906','Bùi Đức Long','Junior','Long','Nhân viên hỗ trợ','Đón tiếp, vệ sinh khu vực','NV0008','INACTIVE',8);
/*!40000 ALTER TABLE `staff` ENABLE KEYS */;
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
