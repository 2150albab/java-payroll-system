-- MySQL dump 10.13  Distrib 8.0.19, for Win64 (x86_64)
--
-- Host: localhost    Database: payroll_system
-- ------------------------------------------------------
-- Server version	5.7.44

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
-- Table structure for table `cuti`
--

DROP TABLE IF EXISTS `cuti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cuti` (
  `id_cuti` int(11) NOT NULL AUTO_INCREMENT,
  `id_karyawan` varchar(50) NOT NULL,
  `tanggal` bigint(20) NOT NULL,
  `jumlah_hari` int(2) NOT NULL,
  `keterangan` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`id_cuti`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cuti`
--

LOCK TABLES `cuti` WRITE;
/*!40000 ALTER TABLE `cuti` DISABLE KEYS */;
INSERT INTO `cuti` VALUES (6,'KR4',1772989200000,1,''),(7,'KR4',1772298000000,2,'Edit 2');
/*!40000 ALTER TABLE `cuti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jabatan`
--

DROP TABLE IF EXISTS `jabatan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `jabatan` (
  `id_jabatan` varchar(50) NOT NULL,
  `nama` varchar(50) NOT NULL,
  `gaji_pokok` double NOT NULL,
  `tunjangan` double NOT NULL,
  `gaji_perjam` double NOT NULL,
  PRIMARY KEY (`id_jabatan`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jabatan`
--

LOCK TABLES `jabatan` WRITE;
/*!40000 ALTER TABLE `jabatan` DISABLE KEYS */;
INSERT INTO `jabatan` VALUES ('JB1','Direktur',8000000,1500000,29629.62),('JB2','CTO',6000000,1300000,22222.22),('JB3','Manager',4600000,1000000,17037.04),('JB4','Software Engginer',5000000,1500000,18518.51),('JB5','Customer Support',2000000,500000,7407.4),('JB6','IT Support',3500000,1000000,12962.96),('JB7','Office Boy',5200000,1000000,19259.26);
/*!40000 ALTER TABLE `jabatan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `karyawan`
--

DROP TABLE IF EXISTS `karyawan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `karyawan` (
  `id_karyawan` varchar(50) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `alamat` varchar(200) NOT NULL,
  `agama` varchar(10) NOT NULL,
  `id_jabatan` varchar(50) NOT NULL,
  `tanggal_lahir` bigint(11) NOT NULL,
  `tanggal_masuk` bigint(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `karyawan`
--

LOCK TABLES `karyawan` WRITE;
/*!40000 ALTER TABLE `karyawan` DISABLE KEYS */;
INSERT INTO `karyawan` VALUES ('KR1','User KR1','Limo Kota Kota Depok','Islam','JB4',991396538762,1780246800000),('KR2','User KR2','Lenteng Agung Kota Jakarta Selatan','Islam','JB2',959832752000,1749661200000),('KR3','User KR3','Bekasi','Islam','JB1',936271517000,1748797200000),('KR4','User KR4','Kota Depok','Islam','JB3',928429200000,1750698000000),('KR12','ulil albab','jakarta','Islam','JB5',640803600000,1767200400000),('KR5','zahir','jakarta','Islam','JB4',640803600000,1767200400000),('KR6','shabit','jakarta','Islam','JB4',640803600000,1767200400000),('KR7','doni','jakarta','Islam','JB4',640803600000,1767200400000),('KR8','dono','jakarta','Islam','JB4',640803600000,1767200400000),('KR9','kasino','jakarta','Islam','JB6',640803600000,1767200400000),('KR10','duwi','jakarta','Islam','JB6',640803600000,1767200400000),('KR11','dani','jakarta','Islam','JB6',640803600000,1767200400000),('KR13','danang','jakarta','Islam','JB6',640803600000,1767200400000),('KR14','alu','jakarta','Islam','JB5',640803600000,1767200400000),('KR15','thiam','jakarta','Islam','JB5',640803600000,1767200400000),('KR16','madilog','jakarta','Islam','JB5',640803600000,1767200400000);
/*!40000 ALTER TABLE `karyawan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `keterlambatan`
--

DROP TABLE IF EXISTS `keterlambatan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `keterlambatan` (
  `id_keterlambatan` int(11) NOT NULL AUTO_INCREMENT,
  `id_karyawan` varchar(50) NOT NULL,
  `jam` int(11) NOT NULL,
  `tanggal` bigint(20) NOT NULL,
  `keterangan` varchar(200) NOT NULL,
  PRIMARY KEY (`id_keterlambatan`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `keterlambatan`
--

LOCK TABLES `keterlambatan` WRITE;
/*!40000 ALTER TABLE `keterlambatan` DISABLE KEYS */;
INSERT INTO `keterlambatan` VALUES (3,'KR1',2,1767200400000,'Kendaraan bermasalah'),(5,'KR2',1,1767233313997,''),(6,'KR1',1,1767233313997,'Kendaraan bermasalah'),(7,'KR1',1,1767275756755,''),(8,'KR4',1,1767200400000,'Hujan');
/*!40000 ALTER TABLE `keterlambatan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `laporan_penggajian`
--

DROP TABLE IF EXISTS `laporan_penggajian`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `laporan_penggajian` (
  `id_laporan_penggajian` int(11) NOT NULL AUTO_INCREMENT,
  `id_karyawan` varchar(50) NOT NULL,
  `nama_karyawan` varchar(50) NOT NULL,
  `nama_jabatan` varchar(50) NOT NULL,
  `gaji_pokok` double NOT NULL,
  `tunjangan` double NOT NULL,
  `total_lembur` double NOT NULL,
  `total_potongan` double NOT NULL,
  `gaji_bersih` double NOT NULL,
  `tanggal` bigint(20) NOT NULL,
  PRIMARY KEY (`id_laporan_penggajian`)
) ENGINE=InnoDB AUTO_INCREMENT=88 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `laporan_penggajian`
--

LOCK TABLES `laporan_penggajian` WRITE;
/*!40000 ALTER TABLE `laporan_penggajian` DISABLE KEYS */;
INSERT INTO `laporan_penggajian` VALUES (83,'KR12','ulil albab','Customer Support',2000000,500000,7407.41,0,2507407.41,1782221884084),(84,'KR1','User KR1','Software Engginer',5000000,1500000,0,0,6500000,1782221884084),(85,'KR2','User KR2','CTO',6000000,1300000,0,0,7300000,1782221884084),(86,'KR3','User KR3','Direktur',8000000,1500000,0,0,9500000,1782221884084),(87,'KR4','User KR4','Manager',4600000,1000000,0,0,5600000,1782221884084);
/*!40000 ALTER TABLE `laporan_penggajian` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lembur`
--

DROP TABLE IF EXISTS `lembur`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lembur` (
  `id_lembur` int(11) NOT NULL AUTO_INCREMENT,
  `id_karyawan` varchar(50) NOT NULL,
  `jam` int(11) NOT NULL,
  `tanggal` bigint(20) NOT NULL,
  `keterangan` varchar(200) NOT NULL,
  PRIMARY KEY (`id_lembur`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lembur`
--

LOCK TABLES `lembur` WRITE;
/*!40000 ALTER TABLE `lembur` DISABLE KEYS */;
INSERT INTO `lembur` VALUES (1,'KR1',1,1768237200000,''),(2,'KR2',1,1767200400000,''),(3,'KR1',1,1767200400000,''),(4,'KR3',1,1767200400000,''),(5,'KR4',2,1767200400000,''),(6,'KR12',1,1780333200000,''),(7,'KR1',1,1782826759557,'ijin kuliah');
/*!40000 ALTER TABLE `lembur` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `penggajian`
--

DROP TABLE IF EXISTS `penggajian`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `penggajian` (
  `id_penggajian` int(11) NOT NULL AUTO_INCREMENT,
  `id_karyawan` varchar(50) NOT NULL,
  `id_user` int(11) NOT NULL,
  `total_lembur` double NOT NULL,
  `total_potongan` double NOT NULL,
  `gaji_bersih` double NOT NULL,
  `tanggal` bigint(20) NOT NULL,
  `tanggal_dibuat` bigint(20) NOT NULL,
  PRIMARY KEY (`id_penggajian`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `penggajian`
--

LOCK TABLES `penggajian` WRITE;
/*!40000 ALTER TABLE `penggajian` DISABLE KEYS */;
INSERT INTO `penggajian` VALUES (61,'KR3',1,29629.63,0,9529629.63,1656608400000,1657247549368),(62,'KR1',1,37037.04,18518.52,6518518.5200000005,1656608400000,1657247549375),(63,'KR4',1,34074.07,17037.04,5617037.03,1656608400000,1657247549378),(64,'KR2',1,22222.22,0,7322222.22,1656608400000,1657247549380),(95,'KR12',1,7407.41,0,2507407.41,1780246800000,1782221884084),(96,'KR1',1,0,0,6500000,1780246800000,1782221884084),(97,'KR2',1,0,0,7300000,1780246800000,1782221884084),(98,'KR3',1,0,0,9500000,1780246800000,1782221884084),(99,'KR4',1,0,0,5600000,1780246800000,1782221884084);
/*!40000 ALTER TABLE `penggajian` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `session`
--

DROP TABLE IF EXISTS `session`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `session` (
  `id_session` int(11) NOT NULL AUTO_INCREMENT,
  `id_user` int(11) NOT NULL,
  `login_time` bigint(20) NOT NULL COMMENT 'login time in epoch milliseconds time ',
  PRIMARY KEY (`id_session`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `session`
--

LOCK TABLES `session` WRITE;
/*!40000 ALTER TABLE `session` DISABLE KEYS */;
INSERT INTO `session` VALUES (4,1,1782221838398);
/*!40000 ALTER TABLE `session` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id_user` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  PRIMARY KEY (`id_user`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'admin','admin'),(2,'admin2','admin'),(3,'admin4','admin3'),(4,'admin3','admin3');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'payroll_system'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-07-15 11:49:34
