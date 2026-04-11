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
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `address_city` varchar(255) DEFAULT NULL,
  `address_district` varchar(255) DEFAULT NULL,
  `address_street` varchar(255) DEFAULT NULL,
  `address_ward` varchar(255) DEFAULT NULL,
  `avatar_url` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `date_of_birth` varchar(255) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `full_name` varchar(255) NOT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `is_active` bit(1) NOT NULL,
  `password` varchar(255) DEFAULT NULL,
  `phone_number` varchar(255) DEFAULT NULL,
  `provider` varchar(255) DEFAULT NULL,
  `refresh_token` varchar(255) DEFAULT NULL,
  `role` enum('ADMIN','CUSTOMER','STAFF') NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,NULL,NULL,NULL,NULL,NULL,'2026-04-04 10:38:33.061840',NULL,'admin@ume.vn','Admin UME',NULL,_binary '','$2a$10$C04tXsL9HNhujieAGc7tXuozL6uvRb/Tac5UiBQSP.z6IVLCw.O8G','0123456789',NULL,NULL,'ADMIN','2026-04-04 10:38:33.061840'),(2,NULL,NULL,NULL,NULL,NULL,'2026-04-04 10:38:33.181632',NULL,'staff@ume.vn','Staff UME',NULL,_binary '','$2a$10$SjjzOeDipSBYFPZPrMi8heBe96pWByrvVx56iXAdr72dy1hx1UoDG','0987654321',NULL,NULL,'STAFF','2026-04-04 10:38:33.181632'),(3,NULL,NULL,NULL,NULL,NULL,'2026-04-04 10:38:33.260577',NULL,'bezubts@gmail.com','Admin Bezubts',NULL,_binary '','$2a$10$ZPxzcJHHC1azBj9BpRgFBOJDDyUxnFlPQXiNRZHuBJAI.XIpj/Z6K','0000000000',NULL,NULL,'ADMIN','2026-04-04 10:38:33.260577'),(4,NULL,NULL,NULL,NULL,NULL,'2026-04-04 21:47:51.619669',NULL,'vungochai02102003@gmail.com','Hải Vũ',NULL,_binary '','$2a$10$fb2kIua.NtdoGKGl8I0MbuB5q.2TlGnc9ifVF39rxBWQrdWI4Md7q','0388867089',NULL,NULL,'CUSTOMER','2026-04-04 22:25:23.876914'),(5,NULL,NULL,NULL,NULL,NULL,'2026-04-04 22:07:37.117172',NULL,'leaderhaivu25100@gmail.com','haizu',NULL,_binary '','$2a$10$lWPgkdBUSOcaQ26LwAQvje86cy7UmwnyBGABFBeGNs4lLM8yQW1ye','0909090922',NULL,NULL,'CUSTOMER','2026-04-04 22:07:37.117172');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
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
