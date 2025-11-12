/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 8.0.18 : Database - prosoft_projekat
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`prosoft_projekat` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `prosoft_projekat`;

/*Table structure for table `book` */

DROP TABLE IF EXISTS `book`;

CREATE TABLE `book` (
  `idBook` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(100) DEFAULT NULL,
  `author` varchar(100) DEFAULT NULL,
  `genre` enum('FICTION','NON_FICTION') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `pageCount` int(11) DEFAULT NULL,
  `price` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`idBook`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `book` */

insert  into `book`(`idBook`,`title`,`author`,`genre`,`pageCount`,`price`) values 
(1,'Dan sesti','Rastko Petrovic','FICTION',601,400.00),
(2,'1984','Dzordz Orvel','FICTION',300,499.00),
(3,'Zivotinjska farma','Dzordz Orvel','FICTION',250,501.00),
(4,'Uvod u psihoanalizu','Sigmund Frojd','NON_FICTION',400,702.00),
(9,'Razgovori','Epiktet','NON_FICTION',600,1000.00);

/*Table structure for table `customer` */

DROP TABLE IF EXISTS `customer`;

CREATE TABLE `customer` (
  `idCustomer` int(11) NOT NULL AUTO_INCREMENT,
  `firstName` varchar(50) DEFAULT NULL,
  `lastName` varchar(50) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `idCustomerType` int(11) DEFAULT NULL,
  PRIMARY KEY (`idCustomer`),
  UNIQUE KEY `email` (`email`),
  KEY `customerTypeId` (`idCustomerType`),
  CONSTRAINT `customer_ibfk_1` FOREIGN KEY (`idCustomerType`) REFERENCES `customertype` (`idCustomerType`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `customer` */

insert  into `customer`(`idCustomer`,`firstName`,`lastName`,`email`,`idCustomerType`) values 
(1,'Mirko','Mirkovic','mirko@gmail.com',2),
(2,'Zika','Zivkovic','zika@mail.rs',1),
(6,'Milan','Lalic','milan@gmail.com',1);

/*Table structure for table `customertype` */

DROP TABLE IF EXISTS `customertype`;

CREATE TABLE `customertype` (
  `idCustomerType` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL,
  `discount` decimal(5,2) DEFAULT NULL,
  PRIMARY KEY (`idCustomerType`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `customertype` */

insert  into `customertype`(`idCustomerType`,`name`,`discount`) values 
(1,'regular',0.00),
(2,'student',20.00);

/*Table structure for table `employee` */

DROP TABLE IF EXISTS `employee`;

CREATE TABLE `employee` (
  `idEmployee` int(11) NOT NULL AUTO_INCREMENT,
  `firstName` varchar(50) DEFAULT NULL,
  `lastName` varchar(50) DEFAULT NULL,
  `dateOfBirth` date DEFAULT NULL,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`idEmployee`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `employee` */

insert  into `employee`(`idEmployee`,`firstName`,`lastName`,`dateOfBirth`,`username`,`password`) values 
(1,'Pera','Peric','2025-08-04','user','user'),
(2,'Jovan','Jovanovic','2025-10-01','jovan123','jovan123');

/*Table structure for table `employeeshift` */

DROP TABLE IF EXISTS `employeeshift`;

CREATE TABLE `employeeshift` (
  `date` date NOT NULL,
  `idEmployee` int(11) NOT NULL,
  `idShift` int(11) NOT NULL,
  `cashRegister` int(11) DEFAULT NULL,
  PRIMARY KEY (`date`,`idEmployee`,`idShift`),
  KEY `idEmployee` (`idEmployee`),
  KEY `idShift` (`idShift`),
  CONSTRAINT `employeeshift_ibfk_1` FOREIGN KEY (`idEmployee`) REFERENCES `employee` (`idEmployee`),
  CONSTRAINT `employeeshift_ibfk_2` FOREIGN KEY (`idShift`) REFERENCES `shift` (`idShift`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `employeeshift` */

insert  into `employeeshift`(`date`,`idEmployee`,`idShift`,`cashRegister`) values 
('2023-03-03',2,1,1),
('2025-09-16',1,2,1),
('2025-10-08',1,1,3),
('2025-10-08',1,2,1),
('2025-10-09',1,1,2),
('2025-10-13',1,1,1);

/*Table structure for table `receipt` */

DROP TABLE IF EXISTS `receipt`;

CREATE TABLE `receipt` (
  `idReceipt` int(11) NOT NULL AUTO_INCREMENT,
  `totalAmount` decimal(10,2) DEFAULT NULL,
  `timestamp` datetime DEFAULT NULL,
  `discount` decimal(5,2) DEFAULT NULL,
  `idEmployee` int(11) DEFAULT NULL,
  `idCustomer` int(11) DEFAULT NULL,
  PRIMARY KEY (`idReceipt`),
  KEY `employeeId` (`idEmployee`),
  KEY `customerId` (`idCustomer`),
  CONSTRAINT `receipt_ibfk_1` FOREIGN KEY (`idEmployee`) REFERENCES `employee` (`idEmployee`),
  CONSTRAINT `receipt_ibfk_2` FOREIGN KEY (`idCustomer`) REFERENCES `customer` (`idCustomer`)
) ENGINE=InnoDB AUTO_INCREMENT=46 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `receipt` */

insert  into `receipt`(`idReceipt`,`totalAmount`,`timestamp`,`discount`,`idEmployee`,`idCustomer`) values 
(31,1501.00,'2000-01-01 00:00:00',0.00,1,2),
(41,1600.00,'2025-11-12 02:29:00',20.00,1,1),
(42,1299.00,'2025-10-12 02:35:00',0.00,1,2),
(43,501.00,'2025-10-12 15:17:00',0.00,1,2),
(44,0.00,'2025-10-15 20:47:00',0.00,2,6),
(45,561.60,'2025-10-20 12:38:00',20.00,1,1);

/*Table structure for table `receiptitem` */

DROP TABLE IF EXISTS `receiptitem`;

CREATE TABLE `receiptitem` (
  `idReceipt` int(11) NOT NULL,
  `itemNo` int(11) NOT NULL,
  `amount` int(11) DEFAULT NULL,
  `price` decimal(10,2) DEFAULT NULL,
  `idBook` int(11) DEFAULT NULL,
  PRIMARY KEY (`idReceipt`,`itemNo`),
  KEY `book` (`idBook`),
  KEY `itemNo` (`itemNo`),
  CONSTRAINT `receiptitem_ibfk_1` FOREIGN KEY (`idBook`) REFERENCES `book` (`idBook`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `receiptitem` */

insert  into `receiptitem`(`idReceipt`,`itemNo`,`amount`,`price`,`idBook`) values 
(41,0,1,1000.00,9),
(42,0,2,400.00,1),
(42,1,1,499.00,2),
(43,0,1,501.00,3),
(44,0,1,702.00,4),
(45,0,1,702.00,4);

/*Table structure for table `shift` */

DROP TABLE IF EXISTS `shift`;

CREATE TABLE `shift` (
  `idShift` int(11) NOT NULL AUTO_INCREMENT,
  `timeFrom` time DEFAULT NULL,
  `timeTo` time DEFAULT NULL,
  PRIMARY KEY (`idShift`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `shift` */

insert  into `shift`(`idShift`,`timeFrom`,`timeTo`) values 
(1,'08:00:00','15:00:00'),
(2,'15:00:00','22:00:00');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
