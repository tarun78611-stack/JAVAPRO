-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: student_performance_tracker
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Current Database: `student_performance_tracker`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `student_performance_tracker` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `student_performance_tracker`;

--
-- Table structure for table `attendance`
--

DROP TABLE IF EXISTS `attendance`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `attendance` (
  `attendance_id` int NOT NULL AUTO_INCREMENT,
  `student_id` int NOT NULL,
  `total_classes` int NOT NULL DEFAULT '0',
  `attended_classes` int NOT NULL DEFAULT '0',
  `attendance_percentage` double NOT NULL DEFAULT '0',
  `last_updated` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`attendance_id`),
  UNIQUE KEY `uq_student_attendance` (`student_id`),
  CONSTRAINT `fk_attendance_student` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `attendance`
--

LOCK TABLES `attendance` WRITE;
/*!40000 ALTER TABLE `attendance` DISABLE KEYS */;
INSERT INTO `attendance` VALUES (1,1,60,57,95,'2026-12-11 07:00:56'),(2,2,60,54,90,'2026-12-11 07:00:56'),(3,3,60,48,80,'2026-12-11 07:00:56'),(4,4,60,45,75,'2026-12-11 07:00:56'),(5,5,60,58,96.67,'2026-12-11 07:00:56'),(6,6,60,41,68.33,'2026-12-11 07:00:56'),(7,7,60,36,60,'2026-12-11 07:00:56'),(8,8,60,52,86.67,'2026-12-11 07:00:56');
/*!40000 ALTER TABLE `attendance` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `marks`
--

DROP TABLE IF EXISTS `marks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `marks` (
  `mark_id` int NOT NULL AUTO_INCREMENT,
  `student_id` int NOT NULL,
  `subject_id` int NOT NULL,
  `marks_obtained` double NOT NULL,
  `grade` varchar(5) NOT NULL,
  `exam_date` date DEFAULT (curdate()),
  PRIMARY KEY (`mark_id`),
  UNIQUE KEY `uq_student_marks` (`student_id`,`subject_id`),
  KEY `fk_marks_subject` (`subject_id`),
  CONSTRAINT `fk_marks_student` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE CASCADE,
  CONSTRAINT `fk_marks_subject` FOREIGN KEY (`subject_id`) REFERENCES `subjects` (`subject_id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `marks`
--

LOCK TABLES `marks` WRITE;
/*!40000 ALTER TABLE `marks` DISABLE KEYS */;
INSERT INTO `marks` VALUES (1,1,1,95,'A+','2026-12-11'),(2,1,2,92,'A+','2026-12-11'),(3,1,3,90,'A+','2026-12-11'),(4,1,4,88,'A','2026-12-11'),(5,1,5,94,'A+','2026-12-11'),(6,2,1,89,'A','2026-12-11'),(7,2,2,87,'A','2026-12-11'),(8,2,3,85,'A','2026-12-11'),(9,2,4,84,'A','2026-12-11'),(10,2,5,91,'A+','2026-12-11'),(11,3,1,78,'B+','2026-12-11'),(12,3,2,82,'A','2026-12-11'),(13,3,3,76,'B+','2026-12-11'),(14,3,4,74,'B','2026-12-11'),(15,3,5,79,'B+','2026-12-11'),(16,4,1,68,'B','2026-12-11'),(17,4,2,70,'B+','2026-12-11'),(18,4,3,65,'B','2026-12-11'),(19,4,4,62,'C','2026-12-11'),(20,4,5,71,'B+','2026-12-11'),(21,5,1,91,'A+','2026-12-11'),(22,5,2,89,'A','2026-12-11'),(23,5,3,93,'A+','2026-12-11'),(24,5,4,87,'A','2026-12-11'),(25,5,5,90,'A+','2026-12-11'),(26,6,1,58,'C','2026-12-11'),(27,6,2,60,'C','2026-12-11'),(28,6,3,52,'D','2026-12-11'),(29,6,4,48,'D','2026-12-11'),(30,6,5,55,'C','2026-12-11'),(31,7,1,42,'D','2026-12-11'),(32,7,2,35,'F','2026-12-11'),(33,7,3,45,'D','2026-12-11'),(34,7,4,50,'C','2026-12-11'),(35,7,5,40,'D','2026-12-11'),(36,8,1,84,'A','2026-12-11'),(37,8,2,86,'A','2026-12-11'),(38,8,3,81,'A','2026-12-11'),(39,8,4,83,'A','2026-12-11'),(40,8,5,85,'A','2026-12-11');
/*!40000 ALTER TABLE `marks` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student_subjects`
--

DROP TABLE IF EXISTS `student_subjects`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `student_subjects` (
  `enrollment_id` int NOT NULL AUTO_INCREMENT,
  `student_id` int NOT NULL,
  `subject_id` int NOT NULL,
  `enrolled_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`enrollment_id`),
  UNIQUE KEY `uq_student_subject` (`student_id`,`subject_id`),
  KEY `fk_enrollment_subject` (`subject_id`),
  CONSTRAINT `fk_enrollment_student` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE CASCADE,
  CONSTRAINT `fk_enrollment_subject` FOREIGN KEY (`subject_id`) REFERENCES `subjects` (`subject_id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student_subjects`
--

LOCK TABLES `student_subjects` WRITE;
/*!40000 ALTER TABLE `student_subjects` DISABLE KEYS */;
INSERT INTO `student_subjects` VALUES (1,1,1,'2026-12-11 07:00:56'),(2,1,2,'2026-12-11 07:00:56'),(3,1,3,'2026-12-11 07:00:56'),(4,1,4,'2026-12-11 07:00:56'),(5,1,5,'2026-12-11 07:00:56'),(6,2,1,'2026-12-11 07:00:56'),(7,2,2,'2026-12-11 07:00:56'),(8,2,3,'2026-12-11 07:00:56'),(9,2,4,'2026-12-11 07:00:56'),(10,2,5,'2026-12-11 07:00:56'),(11,3,1,'2026-12-11 07:00:56'),(12,3,2,'2026-12-11 07:00:56'),(13,3,3,'2026-12-11 07:00:56'),(14,3,4,'2026-12-11 07:00:56'),(15,3,5,'2026-12-11 07:00:56'),(16,4,1,'2026-12-11 07:00:56'),(17,4,2,'2026-12-11 07:00:56'),(18,4,3,'2026-12-11 07:00:56'),(19,4,4,'2026-12-11 07:00:56'),(20,4,5,'2026-12-11 07:00:56'),(21,5,1,'2026-12-11 07:00:56'),(22,5,2,'2026-12-11 07:00:56'),(23,5,3,'2026-12-11 07:00:56'),(24,5,4,'2026-12-11 07:00:56'),(25,5,5,'2026-12-11 07:00:56'),(26,6,1,'2026-12-11 07:00:56'),(27,6,2,'2026-12-11 07:00:56'),(28,6,3,'2026-12-11 07:00:56'),(29,6,4,'2026-12-11 07:00:56'),(30,6,5,'2026-12-11 07:00:56'),(31,7,1,'2026-12-11 07:00:56'),(32,7,2,'2026-12-11 07:00:56'),(33,7,3,'2026-12-11 07:00:56'),(34,7,4,'2026-12-11 07:00:56'),(35,7,5,'2026-12-11 07:00:56'),(36,8,1,'2026-12-11 07:00:56'),(37,8,2,'2026-12-11 07:00:56'),(38,8,3,'2026-12-11 07:00:56'),(39,8,4,'2026-12-11 07:00:56'),(40,8,5,'2026-12-11 07:00:56');
/*!40000 ALTER TABLE `student_subjects` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `students`
--

DROP TABLE IF EXISTS `students`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `students` (
  `student_id` int NOT NULL AUTO_INCREMENT,
  `roll_number` varchar(30) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `phone_number` varchar(20) NOT NULL,
  `course` varchar(50) NOT NULL,
  `semester` int NOT NULL,
  `section` varchar(10) NOT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`student_id`),
  UNIQUE KEY `roll_number` (`roll_number`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `students`
--

LOCK TABLES `students` WRITE;
/*!40000 ALTER TABLE `students` DISABLE KEYS */;
INSERT INTO `students` VALUES (1,'2310990001','Aarav Sharma','aarav.sharma@chitkara.edu.in','9876543210','B.E. CSE',3,'CSE-A','2026-12-11 07:00:56'),(2,'2310990002','Diya Patel','diya.patel@chitkara.edu.in','9876543211','B.E. CSE',3,'CSE-A','2026-12-11 07:00:56'),(3,'2310990003','Rohan Gupta','rohan.gupta@chitkara.edu.in','9876543212','B.E. CSE',3,'CSE-B','2026-12-11 07:00:56'),(4,'2310990004','Ananya Singh','ananya.singh@chitkara.edu.in','9876543213','B.E. CSE',3,'CSE-B','2026-12-11 07:00:56'),(5,'2310990005','Kabir Verma','kabir.verma@chitkara.edu.in','9876543214','B.E. CSE',3,'CSE-C','2026-12-11 07:00:56'),(6,'2310990006','Isha Mehra','isha.mehra@chitkara.edu.in','9876543215','B.E. CSE',3,'CSE-C','2026-12-11 07:00:56'),(7,'2310990007','Vikram Malhotra','vikram.m@chitkara.edu.in','9876543216','B.E. CSE',3,'CSE-A','2026-12-11 07:00:56'),(8,'2310990008','Sneha Kapoor','sneha.k@chitkara.edu.in','9876543217','B.E. CSE',3,'CSE-B','2026-12-11 07:00:56');
/*!40000 ALTER TABLE `students` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `subjects`
--

DROP TABLE IF EXISTS `subjects`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `subjects` (
  `subject_id` int NOT NULL AUTO_INCREMENT,
  `subject_code` varchar(20) NOT NULL,
  `subject_name` varchar(100) NOT NULL,
  `max_marks` double NOT NULL DEFAULT '100',
  `pass_marks` double NOT NULL DEFAULT '40',
  `credits` int NOT NULL DEFAULT '3',
  PRIMARY KEY (`subject_id`),
  UNIQUE KEY `subject_code` (`subject_code`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `subjects`
--

LOCK TABLES `subjects` WRITE;
/*!40000 ALTER TABLE `subjects` DISABLE KEYS */;
INSERT INTO `subjects` VALUES (1,'25CSE0202','Programming in Java',100,40,4),(2,'25CSE0201','Data Structures & Algorithms',100,40,4),(3,'25CSE0203','Database Management Systems',100,40,3),(4,'25CSE0204','Operating Systems',100,40,3),(5,'25CSE0205','Computer Networks',100,40,3);
/*!40000 ALTER TABLE `subjects` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-11 12:38:22
