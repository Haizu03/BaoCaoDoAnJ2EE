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
-- Table structure for table `pets`
--

DROP TABLE IF EXISTS `pets`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pets` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `additional_images` text,
  `admin_feedback` text,
  `age` int DEFAULT NULL,
  `age_unit` varchar(255) DEFAULT NULL,
  `breed` varchar(255) DEFAULT NULL,
  `color` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `description` text,
  `gender` varchar(255) DEFAULT NULL,
  `health_notes` text,
  `image_url` varchar(255) DEFAULT NULL,
  `is_active` bit(1) NOT NULL,
  `is_featured` bit(1) NOT NULL,
  `listing_description` text,
  `listing_price` decimal(38,2) DEFAULT NULL,
  `listing_status` enum('APPROVED','NONE','PENDING','REJECTED') DEFAULT NULL,
  `listing_type` enum('ADOPTION','NONE','SALE') DEFAULT NULL,
  `microchip_id` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `neutered` bit(1) NOT NULL,
  `origin` varchar(255) DEFAULT NULL,
  `original_price` decimal(38,2) DEFAULT NULL,
  `qr_code` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `vaccinated` bit(1) NOT NULL,
  `vaccination_details` varchar(255) DEFAULT NULL,
  `view_count` int DEFAULT NULL,
  `weight` double DEFAULT NULL,
  `weight_unit` varchar(255) DEFAULT NULL,
  `owner_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKa0bst8cqwlyn4gy55pwqay3nu` (`qr_code`),
  KEY `FKoygstexeo9ivoylgrdrv2tc39` (`owner_id`),
  CONSTRAINT `FKoygstexeo9ivoylgrdrv2tc39` FOREIGN KEY (`owner_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pets`
--

LOCK TABLES `pets` WRITE;
/*!40000 ALTER TABLE `pets` DISABLE KEYS */;
INSERT INTO `pets` VALUES (2,NULL,NULL,6,'năm','Chó ta','Vàng','2026-04-04 11:52:36.182488','Chó giữ nhà tốt, dễ nuôi','Đực','Khỏe mạnh','/uploads/pets/eb661f47-6c60-4217-bfbe-2d8d13a42420.jpg',_binary '',_binary '\0',NULL,0.00,'APPROVED','ADOPTION',NULL,'Kipp',_binary '\0','Việt Nam',0.00,'PET-7E184DC4','Chó',_binary '',NULL,0,8,NULL,1),(3,NULL,NULL,4,'tháng','Poodle','Nâu','2026-04-04 11:56:28.462278','Lông xoăn, rất dễ thương','Cái','Khỏe mạnh không có vấn đề khác','/uploads/pets/807a7e3d-3a4f-49c4-80a8-9dacdacc79ed.jpg',_binary '',_binary '\0',NULL,5000000.00,'APPROVED','SALE',NULL,'Tomi',_binary '\0','Pháp',4500000.00,'PET-7A1FC009','Chó',_binary '',NULL,0,3,NULL,1),(4,NULL,NULL,3,'tháng','Husky','Trắng Xám','2026-04-04 11:58:15.832058','Năng động, thích chạy ','Đực','Khỏe mạnh ','/uploads/pets/b708b199-e915-402f-90e5-16744460d3aa.jpg',_binary '',_binary '\0',NULL,9000000.00,'APPROVED','SALE',NULL,'Tiểu Bạch',_binary '\0','Nga',8500000.00,'PET-35EB73D1','Chó',_binary '',NULL,0,4,NULL,1),(5,NULL,NULL,1,'năm','Alaska','Đen Trắng','2026-04-04 11:59:45.890946','To lớn, hiền lành','Đực','Khỏe mạnh ','/uploads/pets/b4bd6a17-7e95-473e-80a7-3ddc48f5ece2.jpg',_binary '',_binary '\0',NULL,12000000.00,'APPROVED','SALE',NULL,'LuLu',_binary '','Mỹ',11000000.00,'PET-EF7F6302','Chó',_binary '',NULL,0,25,NULL,1),(6,NULL,NULL,5,'tháng','Corgi','Vàng Trắng','2026-04-04 12:01:23.483140','Chân ngắn cực đáng yêu','Cái','Khỏe mạnh , tốt','/uploads/pets/01c44787-2bf7-48ab-aa08-c00a9d60d618.jpg',_binary '',_binary '\0',NULL,10000000.00,'APPROVED','SALE',NULL,'Tiểu Ái',_binary '\0','Anh Quốc',9500000.00,'PET-16DA46D3','Chó',_binary '',NULL,0,9,NULL,1),(7,NULL,NULL,8,'tháng','Chihuahua','Nâu nhạt','2026-04-04 12:02:28.770831','Nhỏ nhắn , đáng yêu','Đực','Tốt ','/uploads/pets/53829624-d35c-4cf3-b728-9e42f09a4316.png',_binary '',_binary '\0',NULL,6000000.00,'APPROVED','SALE',NULL,'MiMi',_binary '\0','Mexico',5500000.00,'PET-C58D4A88','Chó',_binary '',NULL,0,3,NULL,1),(8,NULL,NULL,7,'tháng','Golden Retriever','Vàng Kem','2026-04-04 12:03:40.291359','Hiền, thân thiện','Đực','Khỏe mạnh ','/uploads/pets/38c4b238-2041-4638-962e-a707db61c964.jpg',_binary '',_binary '\0',NULL,11000000.00,'APPROVED','SALE',NULL,'Pub',_binary '\0','Anh Quốc',10000000.00,'PET-50245F6C','Chó',_binary '',NULL,0,15,NULL,1),(9,NULL,NULL,15,'tháng','Border Collie','Trắng Đen','2026-04-04 12:05:57.163563','Rất thông minh, dễ huấn luyện','Đực','Khỏe mạnh ','/uploads/pets/69b63534-f30f-4117-9f5f-4fe8bf51c9e5.webp',_binary '',_binary '\0',NULL,13000000.00,'APPROVED','SALE',NULL,'ChiKo',_binary '\0','Anh Quốc',12000000.00,'PET-E25E797F','Chó',_binary '',NULL,0,6,NULL,1),(10,NULL,NULL,1,'năm','Mèo Mướp','Nâu Xám','2026-04-04 12:09:57.381940','Mèo nội địa, khỏe mạnh, dễ nuôi, bắt chuột tốt','Đực','Khỏe mạnh ','/uploads/pets/de2e966c-9f9b-40f0-a39b-7d88cfb779b1.jpg',_binary '',_binary '\0',NULL,0.00,'APPROVED','ADOPTION',NULL,'Mít',_binary '','Việt Nam',0.00,'PET-9C9E69FC','Mèo',_binary '',NULL,0,3.5,NULL,1),(11,NULL,NULL,4,'tháng','Anh lông ngắn','Xám','2026-04-04 12:13:01.610939','Lông ngắn, mặt tròn, hiền, phù hợp nuôi trong nhà','Đực','Khỏe mạnh , tốt ','/uploads/pets/22c201b8-f26b-40be-9220-4c744d467595.jpg',_binary '',_binary '\0',NULL,9000000.00,'APPROVED','SALE',NULL,'Kappi',_binary '\0','Anh Quốc',8700000.00,'PET-5E7D6903','Mèo',_binary '',NULL,0,2.4,NULL,1),(12,NULL,NULL,12,'tháng','Anh Lông Dài','Trắng Xám','2026-04-04 12:14:22.899927','Lông dài mềm, ngoại hình sang, tính cách nhẹ nhàng','Cái','Khỏe mạnh','/uploads/pets/e93fecf2-467d-4b86-b4a1-287c03f66c25.jpg',_binary '',_binary '\0',NULL,13000000.00,'APPROVED','SALE',NULL,'KitKat',_binary '\0','Anh Quốc',1200000.00,'PET-CA1D3A5C','Mèo',_binary '',NULL,0,4.8,NULL,1),(13,NULL,NULL,8,'tháng','Mèo Ba Tư','Trắng','2026-04-04 12:16:34.895816','Lông dài, mặt tịt, quý phái, cần chăm sóc kỹ','Cái','Khỏe mạnh','/uploads/pets/ff386451-b17c-4f49-8959-d862b204eed9.jpg',_binary '',_binary '\0',NULL,18000000.00,'APPROVED','SALE',NULL,'BaiBi',_binary '','Iran',16500000.00,'PET-AB1962E4','Mèo',_binary '',NULL,0,2.5,NULL,1),(14,NULL,NULL,11,'tháng','Mèo Bengal','Vàng Đen','2026-04-04 12:17:56.751526','Lông đốm giống báo, năng động, thích leo trèo','Đực','Khỏe mạnh ','/uploads/pets/5945382c-bc98-4a9f-a410-c683c3a7ba9c.jpg',_binary '',_binary '\0',NULL,15000000.00,'APPROVED','SALE',NULL,'Jeyyze',_binary '','Mỹ',13800000.00,'PET-969B9515','Mèo',_binary '',NULL,0,4.1,NULL,1),(15,NULL,NULL,10,'tháng','Mèo Scottish Fold','Trắng','2026-04-04 12:19:09.625142','Tai cụp đặc trưng, dễ thương, hiền','Cái','Khỏe mạnh','/uploads/pets/faa1f86d-7b8e-4a90-8d88-25876d09c9bf.jpg',_binary '',_binary '\0',NULL,16000000.00,'APPROVED','SALE',NULL,'Soudi',_binary '','Scotland',14500000.00,'PET-0E9892D8','Mèo',_binary '',NULL,0,3.6,NULL,1),(16,NULL,NULL,3,'tháng','Mèo Sphynx','Da','2026-04-04 12:20:15.353160','Không lông, thân thiện, cần giữ ấm cơ thể','Cái','Khỏe mạnh','/uploads/pets/fd145c9e-2163-484b-ba0a-d8730a94f3b8.webp',_binary '',_binary '\0',NULL,24000000.00,'APPROVED','SALE',NULL,'Lupp',_binary '\0','Canada',21000000.00,'PET-C5B1B2B3','Mèo',_binary '',NULL,0,1.8,NULL,NULL),(17,NULL,NULL,5,'tháng','Vẹt Yến Phụng','Xanh Trắng ','2026-04-04 23:47:21.083040','Là loài vẹt nhỏ có nguồn gốc từ Úc, nổi tiếng với sự thông minh và màu sắc rực rỡ','Đực','Khỏe mạnh','/uploads/pets/0c719136-3ad6-4186-bae3-7170cb28c18c.jpg',_binary '',_binary '\0','',NULL,'NONE','NONE',NULL,'ChiKi',_binary '\0',NULL,NULL,'PET-0463A89D','Chim',_binary '',NULL,0,0.3,NULL,4),(18,NULL,NULL,5,'tháng','Vẹt Yến Phụng','Xanh Trắng ','2026-04-05 12:47:23.965713','ok','Đực','khoer','/uploads/pets/1dfbe4ef-ac5d-47d5-857b-ad2b77d7375f.jpg',_binary '',_binary '\0','than thien voi con nguoi',5000000.00,'APPROVED','SALE',NULL,'ChiKi',_binary '\0','',NULL,'PET-4F062F62','Khác',_binary '',NULL,0,3,NULL,4);
/*!40000 ALTER TABLE `pets` ENABLE KEYS */;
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
