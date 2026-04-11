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
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `additional_images` text,
  `average_rating` double DEFAULT NULL,
  `cost_price` decimal(38,2) DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `description` text,
  `image_url` varchar(255) DEFAULT NULL,
  `is_active` bit(1) NOT NULL,
  `is_featured` bit(1) NOT NULL,
  `name` varchar(255) NOT NULL,
  `original_price` decimal(38,2) DEFAULT NULL,
  `price` decimal(38,2) NOT NULL,
  `short_description` varchar(255) DEFAULT NULL,
  `sku` varchar(255) DEFAULT NULL,
  `slug` varchar(255) DEFAULT NULL,
  `sold_count` int DEFAULT NULL,
  `stock_quantity` int DEFAULT NULL,
  `total_reviews` int DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `view_count` int DEFAULT NULL,
  `brand_id` bigint DEFAULT NULL,
  `category_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKostq1ec3toafnjok09y9l7dox` (`slug`),
  KEY `FKa3a4mpsfdf4d2y6r8ra3sc8mv` (`brand_id`),
  KEY `FKog2rp4qthbtt2lfyhfo32lsw9` (`category_id`),
  CONSTRAINT `FKa3a4mpsfdf4d2y6r8ra3sc8mv` FOREIGN KEY (`brand_id`) REFERENCES `brands` (`id`),
  CONSTRAINT `FKog2rp4qthbtt2lfyhfo32lsw9` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `products`
--

LOCK TABLES `products` WRITE;
/*!40000 ALTER TABLE `products` DISABLE KEYS */;
INSERT INTO `products` VALUES (1,NULL,4.8,NULL,'2026-04-04 10:38:33.384970','Sữa tắm từ thành phần hữu cơ tự nhiên, nhẹ dịu cho da và lông thú cưng. Không chứa paraben, không gây kích ứng. Phù hợp cho chó mèo mọi lứa tuổi.','https://images.unsplash.com/photo-1583511655826-05700d52f4d9?w=400&q=80',_binary '',_binary '','Sữa Tắm Bio Organic Cho Thú Cưng',120000.00,95000.00,'Sữa tắm hữu cơ thiên nhiên, nhẹ dịu cho da lông thú cưng','SP001','sua-tam-bio-organic-cho-thu-cung',312,50,124,'2026-04-04 10:38:33.384970',0,1,1),(2,NULL,4.6,NULL,'2026-04-04 10:38:33.392629','Xịt khử mùi chuyên dụng cho chuồng trại thú cưng. Tiêu diệt vi khuẩn gây mùi, an toàn khi thú cưng tiếp xúc. Hương thơm tự nhiên dễ chịu kéo dài 8 giờ.','/uploads/products/560551fc-442b-4937-93eb-a5e92113a1b6.webp',_binary '',_binary '','Xịt Khử Mùi Vệ Sinh Chuồng',95000.00,75000.00,'Khử mùi chuồng hiệu quả, an toàn với thú cưng','SP002','xit-khu-mui-ve-sinh-chuong',245,80,87,'2026-04-04 21:55:03.798792',0,1,1),(3,NULL,4.5,NULL,'2026-04-04 10:38:33.397627','Dầu gội khô tiện lợi, không cần nước. Làm sạch lông, loại bỏ mùi hôi, phù hợp khi thú cưng bị bệnh không tắm được hoặc giữa các lần tắm.','https://images.unsplash.com/photo-1601758125946-6ec2ef64daf8?w=400&q=80',_binary '',_binary '\0','Dầu Gội Khô Cho Chó Mèo PawLife',NULL,85000.00,'Gội khô tiện lợi không cần nước, sạch và thơm tức thì','SP003','dau-goi-kho-cho-cho-meo-pawlife',178,40,63,'2026-04-04 10:38:33.397627',0,3,1),(4,NULL,4.3,NULL,'2026-04-04 10:38:33.403296','Nước hoa dành riêng cho thú cưng, hương thơm nhẹ nhàng, không gây kích ứng da. Thành phần an toàn, không cồn. Giữ hương thơm suốt 6-8 giờ.','/uploads/products/2983826c-fd54-4881-8970-c847e9bd194a.jpg',_binary '',_binary '\0','Nước Hoa Thú Cưng Bio Fresh',150000.00,120000.00,'Nước hoa nhẹ nhàng, an toàn dành cho thú cưng','SP004','nuoc-hoa-thu-cung-bio-fresh',92,35,45,'2026-04-04 21:54:41.813120',0,1,1),(5,NULL,4.9,NULL,'2026-04-04 10:38:33.408306','Thức ăn hạt cao cấp Royal Canin dành riêng cho chó con dưới 12 tháng tuổi. Giàu protein, DHA hỗ trợ phát triển não bộ, canxi xây dựng xương chắc khỏe. Túi 1.5kg.','https://images.unsplash.com/photo-1589924691995-400dc9ecc119?w=400&q=80',_binary '',_binary '','Thức Ăn Hạt Royal Canin Cho Chó Con',320000.00,285000.00,'Thức ăn hạt cao cấp Royal Canin - dinh dưỡng toàn diện cho chó con','SP005','thuc-an-hat-royal-canin-cho-cho-con',521,60,203,'2026-04-04 10:38:33.408306',0,2,2),(6,NULL,4.7,NULL,'2026-04-04 10:38:33.412749','Pate thịt gà tươi ngon, giàu protein và taurine tốt cho tim mèo. Không chất bảo quản, không phẩm màu nhân tạo. Mèo mọi lứa tuổi đều thích.','https://images.unsplash.com/photo-1615247001958-f4bc92fa6a4a?w=400&q=80',_binary '',_binary '','Pate Thịt Gà Cho Mèo - Hộp 400g',NULL,45000.00,'Pate thịt gà tươi ngon, không chất bảo quản','SP006','pate-thit-ga-cho-meo-hop-400g',489,120,156,'2026-04-04 10:38:33.412749',0,3,2),(7,NULL,4.6,NULL,'2026-04-04 10:38:33.417926','Bánh snack thưởng vị thịt bò thơm ngon, giúp làm sạch răng và hỗ trợ tiêu hóa. Dạng que dễ cầm, thích hợp cho việc huấn luyện. Gói 200g.','/uploads/products/3e11466b-9fdd-4600-905f-b0b440fdb41d.webp',_binary '',_binary '\0','Snack Thưởng Cho Chó Vị Thịt Bò',65000.00,55000.00,'Snack thưởng vị thịt bò, tốt cho răng miệng','SP007','snack-thuong-cho-cho-vi-thit-bo',334,150,98,'2026-04-04 21:54:14.450519',0,4,2),(8,NULL,4.5,NULL,'2026-04-04 10:38:33.424572','Viên vitamin tổng hợp bổ sung đầy đủ dưỡng chất thiết yếu cho mèo. Tăng cường miễn dịch, làm đẹp lông, hỗ trợ xương khớp. Hộp 60 viên nhai ngon miệng.','https://images.unsplash.com/photo-1559757148-5c350d0d3c56?w=400&q=80',_binary '',_binary '\0','Vitamin Tổng Hợp Cho Mèo PawLife',NULL,165000.00,'Vitamin tổng hợp tăng đề kháng, làm đẹp lông mèo','SP008','vitamin-tong-hop-cho-meo-pawlife',198,45,72,'2026-04-04 10:38:33.424572',0,3,2),(9,NULL,4.8,NULL,'2026-04-04 10:38:33.430414','Vòng cổ da thật handmade cao cấp, có khóa inox không gỉ. Khắc tên miễn phí theo yêu cầu. Size S/M/L phù hợp nhiều giống chó. Màu nâu, đen, đỏ tía.','https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=400&q=80',_binary '',_binary '','Vòng Cổ Da Handmade Cho Chó',220000.00,185000.00,'Vòng cổ da thật handmade, khắc tên miễn phí','SP009','vong-co-da-handmade-cho-cho',143,30,67,'2026-04-04 10:38:33.430414',0,4,3),(10,NULL,4.9,NULL,'2026-04-04 10:38:33.435641','Bộ 5 chuột bông nhồi catnip tự nhiên, kích thích bản năng săn mồi của mèo. An toàn, màu sắc bắt mắt, kích thước vừa phải. Giúp mèo vận động, giảm stress.','https://images.unsplash.com/photo-1606214174585-fe31582dc6ee?w=400&q=80',_binary '',_binary '\0','Đồ Chơi Chuột Bông Cho Mèo - Bộ 5 Cái',NULL,65000.00,'Bộ 5 chuột bông catnip tự nhiên cho mèo vui chơi','SP010','do-choi-chuot-bong-cho-meo-bo-5-cai',672,200,211,'2026-04-04 10:38:33.435641',0,4,3),(11,NULL,4.6,NULL,'2026-04-04 10:38:33.440304','Bát ăn inox 304 cao cấp không gỉ, đế cao su chống trượt an toàn. Dung tích 500ml, phù hợp chó mèo cỡ vừa. Dễ vệ sinh, có thể rửa máy rửa chén.','/uploads/products/a3b9f30e-62d5-43b8-a0f8-8389e2e0ec8f.jpg',_binary '',_binary '\0','Bát Ăn Inox Kèm Đế Cao Su Chống Trượt',60000.00,45000.00,'Bát inox 304 cao cấp, đế chống trượt an toàn','SP011','bat-an-inox-kem-de-cao-su-chong-truot',256,100,88,'2026-04-04 21:53:49.158290',0,3,3),(12,NULL,4.7,NULL,'2026-04-04 10:38:33.445356','Chuồng vải Oxford cao cấp chắc chắn, dễ gập gọn mang đi. Có đệm lót mềm mại, mái lưới thoáng khí. Size M 60x42x42cm cho chó mèo 5-10kg.','https://images.unsplash.com/photo-1548199973-03cce0bbc87b?w=400&q=80',_binary '',_binary '','Chuồng Vải Oxford Có Đệm Mềm',420000.00,350000.00,'Chuồng vải Oxford gấp gọn, đệm mềm thoải mái','SP012','chuong-vai-oxford-co-dem-mem',87,25,45,'2026-04-04 10:38:33.445356',0,4,3),(13,NULL,4.4,NULL,'2026-04-04 10:38:33.449358','Dây dắt chó tự thu, dài 5m, chịu lực 25kg. Vỏ nhựa ABS chắc chắn, dây nylon bền bỉ. Nút khóa khẩn cấp và đèn LED phát sáng ban đêm. Phù hợp chó dưới 15kg.','https://images.unsplash.com/photo-1601758124510-52d02ddb7cbd?w=400&q=80',_binary '',_binary '\0','Dây Dắt Chó Tự Thu 5 Mét',160000.00,125000.00,'Dây dắt tự thu 5m, có đèn LED, nút khóa khẩn cấp','SP013','day-dat-cho-tu-thu-5-met',167,55,59,'2026-04-04 10:38:33.449358',0,3,3),(14,NULL,4.7,NULL,'2026-04-04 10:38:33.454882','Thuốc nhỏ gáy trị ve rận, bọ chét hiệu quả trong 1 tháng. Thành phần Fipronil an toàn, không gây hại khi tiếp xúc sau 24h. Hộp 3 ống cho chó 2-10kg.','https://images.unsplash.com/photo-1576671081837-49000212a370?w=400&q=80',_binary '',_binary '\0','Thuốc Nhỏ Gáy Trị Ve Rận Chó Mèo',NULL,95000.00,'Trị ve rận hiệu quả 1 tháng, an toàn cho thú cưng','SP014','thuoc-nho-gay-tri-ve-ran-cho-meo',398,70,134,'2026-04-04 10:38:33.454882',0,3,4),(15,NULL,4.8,NULL,'2026-04-04 10:38:33.458883','Kem dưỡng lông từ dầu dừa tự nhiên, dưỡng ẩm sâu, làm mềm và bóng lông thú cưng. Phù hợp cho chó lông dài như Golden, Poodle, Shih tzu. Không dầu nhờn, dễ hấp thụ.','/uploads/products/75859a46-e33e-4281-b4c6-9b6359eb7431.jpg',_binary '',_binary '','Kem Dưỡng Lông Archives - KRILL',175000.00,140000.00,'Dưỡng lông dầu dừa tự nhiên, mềm mượt bóng đẹp','SP015','kem-duong-long-bio-coconut',224,40,91,'2026-04-04 21:53:16.261939',0,1,1);
/*!40000 ALTER TABLE `products` ENABLE KEYS */;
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
