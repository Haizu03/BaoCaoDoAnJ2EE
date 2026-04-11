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
-- Table structure for table `reviews`
--

DROP TABLE IF EXISTS `reviews`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reviews` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `admin_reply` text,
  `comment` text,
  `created_at` datetime(6) DEFAULT NULL,
  `images` text,
  `is_approved` bit(1) NOT NULL,
  `rating` int DEFAULT NULL,
  `appointment_id` bigint DEFAULT NULL,
  `order_id` bigint DEFAULT NULL,
  `product_id` bigint DEFAULT NULL,
  `service_id` bigint DEFAULT NULL,
  `user_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKfhaj6kqx2pjpn6eambt0pa1nm` (`appointment_id`),
  KEY `FKqwgq1lxgahsxdspnwqfac6sv6` (`order_id`),
  KEY `FKpl51cejpw4gy5swfar8br9ngi` (`product_id`),
  KEY `FKmobnphh6ln84v2omwl8n1fj9f` (`service_id`),
  KEY `FKcgy7qjc1r99dp117y9en6lxye` (`user_id`),
  CONSTRAINT `FKcgy7qjc1r99dp117y9en6lxye` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  CONSTRAINT `FKfhaj6kqx2pjpn6eambt0pa1nm` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`id`),
  CONSTRAINT `FKmobnphh6ln84v2omwl8n1fj9f` FOREIGN KEY (`service_id`) REFERENCES `services` (`id`),
  CONSTRAINT `FKpl51cejpw4gy5swfar8br9ngi` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`),
  CONSTRAINT `FKqwgq1lxgahsxdspnwqfac6sv6` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reviews`
--

LOCK TABLES `reviews` WRITE;
/*!40000 ALTER TABLE `reviews` DISABLE KEYS */;
INSERT INTO `reviews` VALUES (1,'Cảm ơn bạn đã tin tưởng UME!','Sản phẩm rất ổn, đóng gói kỹ và giao hàng nhanh.','2026-04-05 16:18:25.147001',NULL,_binary '',5,NULL,NULL,1,NULL,1),(2,'Rất vui vì bé có trải nghiệm tốt.','Dịch vụ nhẹ nhàng, thú cưng của mình hợp tác hơn hẳn.','2026-04-05 16:18:25.153002',NULL,_binary '',5,NULL,NULL,NULL,1,1),(3,NULL,'Chất lượng tốt, giá hợp lý, sẽ mua lại lần sau.','2026-04-05 16:18:25.159002',NULL,_binary '',4,NULL,NULL,2,NULL,1),(4,NULL,'Nhân viên thân thiện, tư vấn kỹ trước khi làm dịch vụ.','2026-04-05 16:18:25.164002',NULL,_binary '',4,NULL,NULL,NULL,2,1),(5,'Cảm ơn phản hồi tích cực từ bạn nhé!','Bé nhà mình dùng xong không bị kích ứng, rất yên tâm.','2026-04-05 16:18:25.169002',NULL,_binary '',5,NULL,NULL,3,NULL,1),(6,NULL,'Dịch vụ ổn nhưng mình mong thời gian xử lý nhanh hơn một chút.','2026-04-05 16:18:25.175000',NULL,_binary '\0',3,NULL,NULL,NULL,3,1),(7,NULL,'Thiết kế đẹp, đúng mô tả, thú cưng rất thích.','2026-04-05 16:18:25.180005',NULL,_binary '',5,NULL,NULL,4,NULL,1),(8,'UME luôn sẵn sàng phục vụ bạn lần sau.','Không gian sạch sẽ, đặt lịch dễ, mình sẽ quay lại.','2026-04-05 16:18:25.184006',NULL,_binary '',4,NULL,NULL,NULL,4,1);
/*!40000 ALTER TABLE `reviews` ENABLE KEYS */;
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
