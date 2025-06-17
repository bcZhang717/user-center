-- MySQL dump 10.13  Distrib 8.0.40, for Win64 (x86_64)
--
-- Host: localhost    Database: user_center
-- ------------------------------------------------------
-- Server version	8.0.40

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(256) DEFAULT NULL COMMENT '用户名',
  `avatar` varchar(1024) DEFAULT NULL COMMENT '头像',
  `account` varchar(256) DEFAULT NULL COMMENT '账号',
  `gender` tinyint NOT NULL DEFAULT '0' COMMENT '性别，0-女；1-男',
  `password` varchar(256) NOT NULL COMMENT '密码',
  `phone` varchar(50) DEFAULT NULL COMMENT '手机号',
  `email` varchar(128) DEFAULT NULL COMMENT '邮箱',
  `status` int NOT NULL DEFAULT '0' COMMENT '用户状态，0-正常；1-账号封禁',
  `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除，0-正常；1-删除',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `role` int NOT NULL DEFAULT '0' COMMENT '身份，0-普通用户；1-admin',
  `planet_no` varchar(512) DEFAULT NULL COMMENT '星球编号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'bochaozhang',NULL,'bochaozhang',0,'fc0811281a6a19ef69be381127a9fbe0',NULL,NULL,0,0,'2025-06-13 18:00:25','2025-06-13 18:00:25',1,NULL),(2,'bochaozhang66',NULL,'bochaozhang66',0,'fc0811281a6a19ef69be381127a9fbe0',NULL,NULL,0,1,'2025-06-13 18:14:14','2025-06-13 18:14:14',0,NULL),(3,'huangxiaopeng',NULL,'huangxiaopeng',0,'ad1a23c582db9a79495519291abed5c8',NULL,NULL,0,0,'2025-06-13 19:59:45','2025-06-13 19:59:45',0,NULL),(4,NULL,NULL,'lushinan',0,'fc0811281a6a19ef69be381127a9fbe0',NULL,NULL,0,0,'2025-06-14 14:55:01','2025-06-14 14:55:01',0,'5'),(5,NULL,NULL,'jinmaoshiwang',0,'fc0811281a6a19ef69be381127a9fbe0',NULL,NULL,0,0,'2025-06-14 14:55:45','2025-06-14 14:55:45',0,'6');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-14 16:28:42
