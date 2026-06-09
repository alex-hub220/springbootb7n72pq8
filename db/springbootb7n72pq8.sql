-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: springbootb7n72pq8
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `springbootb7n72pq8`
--

/*!40000 DROP DATABASE IF EXISTS `springbootb7n72pq8`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `springbootb7n72pq8` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `springbootb7n72pq8`;

--
-- Table structure for table `baofeijilu`
--

DROP TABLE IF EXISTS `baofeijilu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `baofeijilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baofeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报废编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `baofeiriqi` date DEFAULT NULL COMMENT '报废日期',
  `baofeiyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '报废原因',
  `chuzhifangshi` longtext COLLATE utf8mb4_unicode_ci COMMENT '处置方式',
  `jilushijian` datetime DEFAULT NULL COMMENT '记录时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `baofeibianhao` (`baofeibianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='报废记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `baofeijilu`
--

LOCK TABLES `baofeijilu` WRITE;
/*!40000 ALTER TABLE `baofeijilu` DISABLE KEYS */;
INSERT INTO `baofeijilu` VALUES (1,'2026-03-29 13:22:14','报废编号1','资产编号1','钢琴','乐器','2026-03-29','无','处置方式1','2026-03-29 21:22:14'),(2,'2026-03-29 13:22:14','报废编号2','资产编号2','投影仪','电子设备','2026-03-29','无','处置方式2','2026-03-29 21:22:14'),(3,'2026-03-29 13:22:14','报废编号3','资产编号3','化学试剂柜','分离设备','2026-03-29','无','处置方式3','2026-03-29 21:22:14'),(4,'2026-03-29 13:22:14','报废编号4','资产编号4','超净工作台','净化设备','2026-03-29','无','处置方式4','2026-03-29 21:22:14'),(5,'2026-03-29 13:22:14','报废编号5','资产编号5','生物安全柜','电器设备','2026-03-29','无','处置方式5','2026-03-29 21:22:14'),(6,'2026-03-29 13:22:14','报废编号6','资产编号6','图书扫描仪','电子设备','2026-03-29','无','处置方式6','2026-03-29 21:22:14'),(7,'2026-03-29 13:22:14','报废编号7','资产编号7','服务器','电子设备','2026-03-29','无','处置方式7','2026-03-29 21:22:14'),(8,'2026-03-29 13:22:14','报废编号8','资产编号8','显微镜','实验仪器','2026-03-29','无','处置方式8','2026-03-29 21:22:14');
/*!40000 ALTER TABLE `baofeijilu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `caigouxinxi`
--

DROP TABLE IF EXISTS `caigouxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `caigouxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `caigoubianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '采购编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `zichanshuliang` int(11) DEFAULT NULL COMMENT '采购数量',
  `caigoudingdan` longtext COLLATE utf8mb4_unicode_ci COMMENT '采购订单',
  `caigoushijian` datetime DEFAULT NULL COMMENT '采购时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `caigoubianhao` (`caigoubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='采购信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `caigouxinxi`
--

LOCK TABLES `caigouxinxi` WRITE;
/*!40000 ALTER TABLE `caigouxinxi` DISABLE KEYS */;
INSERT INTO `caigouxinxi` VALUES (1,'2026-03-29 13:22:14','1111111111','钢琴','乐器',15,'','2026-03-29 21:22:14'),(2,'2026-03-29 13:22:14','2222222222','投影仪','电子设备',5,'','2026-03-29 21:22:14'),(3,'2026-03-29 13:22:14','3333333333','化学试剂柜','分离设备',29,'','2026-03-29 21:22:14'),(4,'2026-03-29 13:22:14','4444444444','超净工作台','净化设备',18,'','2026-03-29 21:22:14'),(5,'2026-03-29 13:22:14','5555555555','生物安全柜','电器设备',24,'','2026-03-29 21:22:14'),(6,'2026-03-29 13:22:14','6666666666','图书扫描仪','电子设备',21,'','2026-03-29 21:22:14'),(7,'2026-03-29 13:22:14','7777777777','服务器','电子设备',26,'','2026-03-29 21:22:14'),(8,'2026-03-29 13:22:14','8888888888','显微镜','实验仪器',9,'','2026-03-29 21:22:14');
/*!40000 ALTER TABLE `caigouxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chexiaoweixiu`
--

DROP TABLE IF EXISTS `chexiaoweixiu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chexiaoweixiu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baoxiubianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '撤销编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `chexiaoshijian` datetime DEFAULT NULL COMMENT '撤销时间',
  `chexiaoshuoming` longtext COLLATE utf8mb4_unicode_ci COMMENT '撤销说明',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `baoxiubianhao` (`baoxiubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='撤销维修';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chexiaoweixiu`
--

LOCK TABLES `chexiaoweixiu` WRITE;
/*!40000 ALTER TABLE `chexiaoweixiu` DISABLE KEYS */;
INSERT INTO `chexiaoweixiu` VALUES (1,'2026-03-29 13:22:14','撤销编号1','资产编号1','钢琴','乐器','006','郑晓琳','2026-03-29 21:22:14','无','是',''),(2,'2026-03-29 13:22:14','撤销编号2','资产编号2','投影仪','电子设备','004','胡宇','2026-03-29 21:22:14','无','是',''),(3,'2026-03-29 13:22:14','撤销编号3','资产编号3','化学试剂柜','分离设备','001','赵阳','2026-03-29 21:22:14','无','是',''),(4,'2026-03-29 13:22:14','撤销编号4','资产编号4','超净工作台','净化设备','008','王若曦','2026-03-29 21:22:14','无','是',''),(5,'2026-03-29 13:22:14','撤销编号5','资产编号5','生物安全柜','电器设备','002','孙雨晴','2026-03-29 21:22:14','制冷效果差','是',''),(6,'2026-03-29 13:22:14','撤销编号6','资产编号6','图书扫描仪','电子设备','003','董珊','2026-03-29 21:22:14','无','是',''),(7,'2026-03-29 13:22:14','撤销编号7','资产编号7','服务器','电子设备','005','李静','2026-03-29 21:22:14','频繁重启','是',''),(8,'2026-03-29 13:22:14','撤销编号8','资产编号8','显微镜','实验仪器','007','高雪','2026-03-29 21:22:14','无','是','');
/*!40000 ALTER TABLE `chexiaoweixiu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pandianjilu`
--

DROP TABLE IF EXISTS `pandianjilu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `pandianjilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `pandianbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '盘点编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `pandianshuliang` int(11) DEFAULT NULL COMMENT '盘点数量',
  `zichanshuliang` int(11) DEFAULT NULL COMMENT '资产数量',
  `pandianchayi` longtext COLLATE utf8mb4_unicode_ci COMMENT '盘点差异',
  `pandianbeizhu` longtext COLLATE utf8mb4_unicode_ci COMMENT '盘点备注',
  `pandianshijian` datetime DEFAULT NULL COMMENT '盘点时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `pandianbianhao` (`pandianbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='盘点记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pandianjilu`
--

LOCK TABLES `pandianjilu` WRITE;
/*!40000 ALTER TABLE `pandianjilu` DISABLE KEYS */;
INSERT INTO `pandianjilu` VALUES (1,'2026-03-29 13:22:14','1111111111','钢琴','乐器',1,15,'账面无，实物有1台','待查明原因后处理','2026-03-29 21:22:14'),(2,'2026-03-29 13:22:14','2222222222','投影仪','电子设备',2,5,'无','已回收','2026-03-29 21:22:14'),(3,'2026-03-29 13:22:14','3333333333','化学试剂柜','分离设备',3,29,'无','无','2026-03-29 21:22:14'),(4,'2026-03-29 13:22:14','4444444444','超净工作台','净化设备',4,18,'无','无','2026-03-29 21:22:14'),(5,'2026-03-29 13:22:14','5555555555','生物安全柜','电器设备',5,24,'无','无','2026-03-29 21:22:14'),(6,'2026-03-29 13:22:14','6666666666','图书扫描仪','电子设备',6,21,'无','无','2026-03-29 21:22:14'),(7,'2026-03-29 13:22:14','7777777777','服务器','电子设备',7,26,'无','无','2026-03-29 21:22:14'),(8,'2026-03-29 13:22:14','8888888888','显微镜','实验仪器',8,9,'无','调拨审批中','2026-03-29 21:22:14');
/*!40000 ALTER TABLE `pandianjilu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `quxiaobaofei`
--

DROP TABLE IF EXISTS `quxiaobaofei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `quxiaobaofei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baofeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '取消编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `quxiaoshijian` datetime DEFAULT NULL COMMENT '取消时间',
  `quxiaoshuoming` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消说明',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `baofeibianhao` (`baofeibianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='取消报废';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `quxiaobaofei`
--

LOCK TABLES `quxiaobaofei` WRITE;
/*!40000 ALTER TABLE `quxiaobaofei` DISABLE KEYS */;
INSERT INTO `quxiaobaofei` VALUES (1,'2026-03-29 13:22:14','取消编号1','资产编号1','钢琴','乐器','2026-03-29 21:22:14','无','006','郑晓琳','是',''),(2,'2026-03-29 13:22:14','取消编号2','资产编号2','投影仪','电子设备','2026-03-29 21:22:14','无','004','胡宇','是',''),(3,'2026-03-29 13:22:14','取消编号3','资产编号3','化学试剂柜','分离设备','2026-03-29 21:22:14','无','001','赵阳','是',''),(4,'2026-03-29 13:22:14','取消编号4','资产编号4','超净工作台','净化设备','2026-03-29 21:22:14','无','008','王若曦','是',''),(5,'2026-03-29 13:22:14','取消编号5','资产编号5','生物安全柜','电器设备','2026-03-29 21:22:14','无','002','孙雨晴','是',''),(6,'2026-03-29 13:22:14','取消编号6','资产编号6','图书扫描仪','电子设备','2026-03-29 21:22:14','无','003','董珊','是',''),(7,'2026-03-29 13:22:14','取消编号7','资产编号7','服务器','电子设备','2026-03-29 21:22:14','无','005','李静','是',''),(8,'2026-03-29 13:22:14','取消编号8','资产编号8','显微镜','实验仪器','2026-03-29 21:22:14','无','007','高雪','是','');
/*!40000 ALTER TABLE `quxiaobaofei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `quxiaoshenqing`
--

DROP TABLE IF EXISTS `quxiaoshenqing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `quxiaoshenqing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jieyongbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '取消编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `lianxidianhua` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `quxiaoshijian` datetime DEFAULT NULL COMMENT '取消时间',
  `quxiaoshuoming` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消说明',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `jieyongbianhao` (`jieyongbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='取消申请';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `quxiaoshenqing`
--

LOCK TABLES `quxiaoshenqing` WRITE;
/*!40000 ALTER TABLE `quxiaoshenqing` DISABLE KEYS */;
INSERT INTO `quxiaoshenqing` VALUES (1,'2026-03-29 13:22:14','取消编号1','资产编号1','钢琴','乐器','006','郑晓琳','13765432109','2026-03-29 21:22:14','教学演出','是',''),(2,'2026-03-29 13:22:14','取消编号2','资产编号2','投影仪','电子设备','004','胡宇','13890123456','2026-03-29 21:22:14','教学','是',''),(3,'2026-03-29 13:22:14','取消编号3','资产编号3','化学试剂柜','分离设备','001','赵阳','15212345678','2026-03-29 21:22:14','仓储','是',''),(4,'2026-03-29 13:22:14','取消编号4','资产编号4','超净工作台','净化设备','008','王若曦','13987654321','2026-03-29 21:22:14','实验','是',''),(5,'2026-03-29 13:22:14','取消编号5','资产编号5','生物安全柜','电器设备','002','孙雨晴','13567890123','2026-03-29 21:22:14','办公','是',''),(6,'2026-03-29 13:22:14','取消编号6','资产编号6','图书扫描仪','电子设备','003','董珊','15267890123','2026-03-29 21:22:14','图书数字化','是',''),(7,'2026-03-29 13:22:14','取消编号7','资产编号7','服务器','电子设备','005','李静','13187654321','2026-03-29 21:22:14','数据中心','是',''),(8,'2026-03-29 13:22:14','取消编号8','资产编号8','显微镜','实验仪器','007','高雪','13812345678','2026-03-29 21:22:14','科研','是','');
/*!40000 ALTER TABLE `quxiaoshenqing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `syslog`
--

DROP TABLE IF EXISTS `syslog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `syslog` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `operation` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户操作',
  `method` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请求方法',
  `params` longtext COLLATE utf8mb4_unicode_ci COMMENT '请求参数',
  `time` bigint(20) DEFAULT NULL COMMENT '请求时长(毫秒)',
  `ip` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT 'IP地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `syslog`
--

LOCK TABLES `syslog` WRITE;
/*!40000 ALTER TABLE `syslog` DISABLE KEYS */;
/*!40000 ALTER TABLE `syslog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(500) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1,'admin','users','管理员','6qk1e6b0v9w1axplqz9s7tj033905wmm','2026-03-29 13:37:27','2026-03-29 14:37:27');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-03-29 13:22:14','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `weixiujilu`
--

DROP TABLE IF EXISTS `weixiujilu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `weixiujilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `weixiubianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '维修编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `weixiushijian` datetime DEFAULT NULL COMMENT '维修时间',
  `qingkuangshuoming` longtext COLLATE utf8mb4_unicode_ci COMMENT '情况说明',
  `weixiufeiyong` int(11) DEFAULT NULL COMMENT '维修费用',
  `weixiujilu` longtext COLLATE utf8mb4_unicode_ci COMMENT '维修记录',
  `weihujianyi` longtext COLLATE utf8mb4_unicode_ci COMMENT '维护建议',
  PRIMARY KEY (`id`),
  UNIQUE KEY `weixiubianhao` (`weixiubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='维修记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `weixiujilu`
--

LOCK TABLES `weixiujilu` WRITE;
/*!40000 ALTER TABLE `weixiujilu` DISABLE KEYS */;
INSERT INTO `weixiujilu` VALUES (1,'2026-03-29 13:22:14','1111111111','资产编号1','钢琴','乐器','006','郑晓琳','2026-03-29 21:22:14','无',66,'无','维护建议1'),(2,'2026-03-29 13:22:14','2222222222','资产编号2','投影仪','电子设备','004','胡宇','2026-03-29 21:22:14','无',92,'无','维护建议2'),(3,'2026-03-29 13:22:14','3333333333','资产编号3','化学试剂柜','分离设备','001','赵阳','2026-03-29 21:22:14','无',44,'无','维护建议3'),(4,'2026-03-29 13:22:14','4444444444','资产编号4','超净工作台','净化设备','008','王若曦','2026-03-29 21:22:14','无',53,'无','维护建议4'),(5,'2026-03-29 13:22:14','5555555555','资产编号5','生物安全柜','电器设备','002','孙雨晴','2026-03-29 21:22:14','制冷效果差',49,'2022-07-22加氟，2023-06-10清洗滤网','维护建议5'),(6,'2026-03-29 13:22:14','6666666666','资产编号6','图书扫描仪','电子设备','003','董珊','2026-03-29 21:22:14','无',58,'无','维护建议6'),(7,'2026-03-29 13:22:14','7777777777','资产编号7','服务器','电子设备','005','李静','2026-03-29 21:22:14','频繁重启',24,'2023-03-16更换电源','维护建议7'),(8,'2026-03-29 13:22:14','8888888888','资产编号8','显微镜','实验仪器','007','高雪','2026-03-29 21:22:14','无',46,'无','维护建议8');
/*!40000 ALTER TABLE `weixiujilu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '账号',
  `xingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '姓名',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xingbie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `lianxidianhua` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhanghao` (`zhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (11,'2026-03-29 13:22:14','006','郑晓琳','123456','女','13765432109','upload/yonghu_touxiang1.jpg',0),(12,'2026-03-29 13:22:14','004','胡宇','123456','女','13890123456','upload/yonghu_touxiang2.jpg',0),(13,'2026-03-29 13:22:14','001','赵阳','123456','男','15212345678','upload/yonghu_touxiang3.jpg',0),(14,'2026-03-29 13:22:14','008','王若曦','123456','女','13987654321','upload/yonghu_touxiang4.jpg',0),(15,'2026-03-29 13:22:14','002','孙雨晴','123456','男','13567890123','upload/yonghu_touxiang5.jpg',0),(16,'2026-03-29 13:22:14','003','董珊','123456','男','15267890123','upload/yonghu_touxiang6.jpg',0),(17,'2026-03-29 13:22:14','005','李静','123456','男','13187654321','upload/yonghu_touxiang7.jpg',0),(18,'2026-03-29 13:22:14','007','高雪','123456','男','13812345678','upload/yonghu_touxiang8.jpg',0);
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zichanbaofei`
--

DROP TABLE IF EXISTS `zichanbaofei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zichanbaofei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baofeibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报废编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `baofeishijian` datetime DEFAULT NULL COMMENT '报废时间',
  `baofeijilu` longtext COLLATE utf8mb4_unicode_ci COMMENT '报废记录',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `baofeibianhao` (`baofeibianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资产报废';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zichanbaofei`
--

LOCK TABLES `zichanbaofei` WRITE;
/*!40000 ALTER TABLE `zichanbaofei` DISABLE KEYS */;
INSERT INTO `zichanbaofei` VALUES (1,'2026-03-29 13:22:14','1111111111','资产编号1','钢琴','乐器','2026-03-29 21:22:14','无','006','郑晓琳','是',''),(2,'2026-03-29 13:22:14','2222222222','资产编号2','投影仪','电子设备','2026-03-29 21:22:14','无','004','胡宇','是',''),(3,'2026-03-29 13:22:14','3333333333','资产编号3','化学试剂柜','分离设备','2026-03-29 21:22:14','无','001','赵阳','是',''),(4,'2026-03-29 13:22:14','4444444444','资产编号4','超净工作台','净化设备','2026-03-29 21:22:14','无','008','王若曦','是',''),(5,'2026-03-29 13:22:14','5555555555','资产编号5','生物安全柜','电器设备','2026-03-29 21:22:14','无','002','孙雨晴','是',''),(6,'2026-03-29 13:22:14','6666666666','资产编号6','图书扫描仪','电子设备','2026-03-29 21:22:14','无','003','董珊','是',''),(7,'2026-03-29 13:22:14','7777777777','资产编号7','服务器','电子设备','2026-03-29 21:22:14','无','005','李静','是',''),(8,'2026-03-29 13:22:14','8888888888','资产编号8','显微镜','实验仪器','2026-03-29 21:22:14','无','007','高雪','是','');
/*!40000 ALTER TABLE `zichanbaofei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zichanbaoxiu`
--

DROP TABLE IF EXISTS `zichanbaoxiu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zichanbaoxiu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `baoxiubianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报修编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `lianxidianhua` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `baoxiushijian` datetime DEFAULT NULL COMMENT '报修时间',
  `qingkuangshuoming` longtext COLLATE utf8mb4_unicode_ci COMMENT '情况说明',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `baoxiubianhao` (`baoxiubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资产报修';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zichanbaoxiu`
--

LOCK TABLES `zichanbaoxiu` WRITE;
/*!40000 ALTER TABLE `zichanbaoxiu` DISABLE KEYS */;
INSERT INTO `zichanbaoxiu` VALUES (1,'2026-03-29 13:22:14','1111111111','资产编号1','钢琴','乐器','006','郑晓琳','13765432109','2026-03-29 21:22:14','无','是',''),(2,'2026-03-29 13:22:14','2222222222','资产编号2','投影仪','电子设备','004','胡宇','13890123456','2026-03-29 21:22:14','无','是',''),(3,'2026-03-29 13:22:14','3333333333','资产编号3','化学试剂柜','分离设备','001','赵阳','15212345678','2026-03-29 21:22:14','无','是',''),(4,'2026-03-29 13:22:14','4444444444','资产编号4','超净工作台','净化设备','008','王若曦','13987654321','2026-03-29 21:22:14','无','是',''),(5,'2026-03-29 13:22:14','5555555555','资产编号5','生物安全柜','电器设备','002','孙雨晴','13567890123','2026-03-29 21:22:14','制冷效果差','是',''),(6,'2026-03-29 13:22:14','6666666666','资产编号6','图书扫描仪','电子设备','003','董珊','15267890123','2026-03-29 21:22:14','无','是',''),(7,'2026-03-29 13:22:14','7777777777','资产编号7','服务器','电子设备','005','李静','13187654321','2026-03-29 21:22:14','频繁重启','是',''),(8,'2026-03-29 13:22:14','8888888888','资产编号8','显微镜','实验仪器','007','高雪','13812345678','2026-03-29 21:22:14','无','是','');
/*!40000 ALTER TABLE `zichanbaoxiu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zichandiaobo`
--

DROP TABLE IF EXISTS `zichandiaobo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zichandiaobo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `diaobobianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '调拨编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `diaoboshijian` datetime DEFAULT NULL COMMENT '调拨时间',
  `diaoboshuoming` longtext COLLATE utf8mb4_unicode_ci COMMENT '调拨说明',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `diaobobianhao` (`diaobobianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资产调拨';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zichandiaobo`
--

LOCK TABLES `zichandiaobo` WRITE;
/*!40000 ALTER TABLE `zichandiaobo` DISABLE KEYS */;
INSERT INTO `zichandiaobo` VALUES (1,'2026-03-29 13:22:14','1111111111','资产编号1','钢琴','乐器','2026-03-29 21:22:14','无','006','郑晓琳','是',''),(2,'2026-03-29 13:22:14','2222222222','资产编号2','投影仪','电子设备','2026-03-29 21:22:14','无','004','胡宇','是',''),(3,'2026-03-29 13:22:14','3333333333','资产编号3','化学试剂柜','分离设备','2026-03-29 21:22:14','无','001','赵阳','是',''),(4,'2026-03-29 13:22:14','4444444444','资产编号4','超净工作台','净化设备','2026-03-29 21:22:14','无','008','王若曦','是',''),(5,'2026-03-29 13:22:14','5555555555','资产编号5','生物安全柜','电器设备','2026-03-29 21:22:14','无','002','孙雨晴','是',''),(6,'2026-03-29 13:22:14','6666666666','资产编号6','图书扫描仪','电子设备','2026-03-29 21:22:14','无','003','董珊','是',''),(7,'2026-03-29 13:22:14','7777777777','资产编号7','服务器','电子设备','2026-03-29 21:22:14','无','005','李静','是',''),(8,'2026-03-29 13:22:14','8888888888','资产编号8','显微镜','实验仪器','2026-03-29 21:22:14','拟调拨至新成立的研究中心','007','高雪','是','');
/*!40000 ALTER TABLE `zichandiaobo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zichanguihai`
--

DROP TABLE IF EXISTS `zichanguihai`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zichanguihai` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jieyongbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '借用编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `lianxidianhua` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `jieyongshijian` datetime DEFAULT NULL COMMENT '借用时间',
  `yongtu` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `guihaishijian` datetime DEFAULT NULL COMMENT '归还时间',
  `guihaibeizhu` longtext COLLATE utf8mb4_unicode_ci COMMENT '归还备注',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资产归还';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zichanguihai`
--

LOCK TABLES `zichanguihai` WRITE;
/*!40000 ALTER TABLE `zichanguihai` DISABLE KEYS */;
INSERT INTO `zichanguihai` VALUES (1,'2026-03-29 13:22:14','借用编号1','资产编号1','钢琴','乐器','006','郑晓琳','13765432109','2026-03-29 21:22:14','教学演出','2026-03-29 21:22:14','无','是',''),(2,'2026-03-29 13:22:14','借用编号2','资产编号2','投影仪','电子设备','004','胡宇','13890123456','2026-03-29 21:22:14','教学','2026-03-29 21:22:14','已归还至资产处','是',''),(3,'2026-03-29 13:22:14','借用编号3','资产编号3','化学试剂柜','分离设备','001','赵阳','15212345678','2026-03-29 21:22:14','仓储','2026-03-29 21:22:14','无','是',''),(4,'2026-03-29 13:22:14','借用编号4','资产编号4','超净工作台','净化设备','008','王若曦','13987654321','2026-03-29 21:22:14','实验','2026-03-29 21:22:14','无','是',''),(5,'2026-03-29 13:22:14','借用编号5','资产编号5','生物安全柜','电器设备','002','孙雨晴','13567890123','2026-03-29 21:22:14','办公','2026-03-29 21:22:14','无','是',''),(6,'2026-03-29 13:22:14','借用编号6','资产编号6','图书扫描仪','电子设备','003','董珊','15267890123','2026-03-29 21:22:14','图书数字化','2026-03-29 21:22:14','无','是',''),(7,'2026-03-29 13:22:14','借用编号7','资产编号7','服务器','电子设备','005','李静','13187654321','2026-03-29 21:22:14','数据中心','2026-03-29 21:22:14','无','是',''),(8,'2026-03-29 13:22:14','借用编号8','资产编号8','显微镜','实验仪器','007','高雪','13812345678','2026-03-29 21:22:14','科研','2026-03-29 21:22:14','无','是','');
/*!40000 ALTER TABLE `zichanguihai` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zichanleibie`
--

DROP TABLE IF EXISTS `zichanleibie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zichanleibie` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zichanleibie` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '资产类别',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zichanleibie` (`zichanleibie`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资产类别';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zichanleibie`
--

LOCK TABLES `zichanleibie` WRITE;
/*!40000 ALTER TABLE `zichanleibie` DISABLE KEYS */;
INSERT INTO `zichanleibie` VALUES (1,'2026-03-29 13:22:14','乐器'),(2,'2026-03-29 13:22:14','电子设备'),(3,'2026-03-29 13:22:14','分离设备'),(4,'2026-03-29 13:22:14','净化设备'),(5,'2026-03-29 13:22:14','电器设备'),(6,'2026-03-29 13:22:14','实验仪器'),(7,'2026-03-29 13:22:14','资产类别7'),(8,'2026-03-29 13:22:14','资产类别8');
/*!40000 ALTER TABLE `zichanleibie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zichanshiyong`
--

DROP TABLE IF EXISTS `zichanshiyong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zichanshiyong` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jieyongbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '借用编号',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `zichanleibie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `lianxidianhua` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `jieyongshijian` datetime DEFAULT NULL COMMENT '借用时间',
  `yongtu` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `jieyongbianhao` (`jieyongbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资产使用';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zichanshiyong`
--

LOCK TABLES `zichanshiyong` WRITE;
/*!40000 ALTER TABLE `zichanshiyong` DISABLE KEYS */;
INSERT INTO `zichanshiyong` VALUES (1,'2026-03-29 13:22:14','1111111111','资产编号1','钢琴','乐器','006','郑晓琳','13765432109','2026-03-29 21:22:14','教学演出','是',''),(2,'2026-03-29 13:22:14','2222222222','资产编号2','投影仪','电子设备','004','胡宇','13890123456','2026-03-29 21:22:14','教学','是',''),(3,'2026-03-29 13:22:14','3333333333','资产编号3','化学试剂柜','分离设备','001','赵阳','15212345678','2026-03-29 21:22:14','仓储','是',''),(4,'2026-03-29 13:22:14','4444444444','资产编号4','超净工作台','净化设备','008','王若曦','13987654321','2026-03-29 21:22:14','实验','是',''),(5,'2026-03-29 13:22:14','5555555555','资产编号5','生物安全柜','电器设备','002','孙雨晴','13567890123','2026-03-29 21:22:14','办公','是',''),(6,'2026-03-29 13:22:14','6666666666','资产编号6','图书扫描仪','电子设备','003','董珊','15267890123','2026-03-29 21:22:14','图书数字化','是',''),(7,'2026-03-29 13:22:14','7777777777','资产编号7','服务器','电子设备','005','李静','13187654321','2026-03-29 21:22:14','数据中心','是',''),(8,'2026-03-29 13:22:14','8888888888','资产编号8','显微镜','实验仪器','007','高雪','13812345678','2026-03-29 21:22:14','科研','是','');
/*!40000 ALTER TABLE `zichanshiyong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zichanxinxi`
--

DROP TABLE IF EXISTS `zichanxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zichanxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zichanbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产编号',
  `zichanmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产名称',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `zichanleibie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产类别',
  `guigexinghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格型号',
  `caigoujine` double DEFAULT NULL COMMENT '采购金额',
  `caigouriqi` date DEFAULT NULL COMMENT '采购日期',
  `shiyongnianxian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '使用年限',
  `zichanshuliang` int(11) DEFAULT NULL COMMENT '资产数量',
  `zichanzhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产状态',
  `cunfangdidian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '存放地点',
  `zichanjingzhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资产净值',
  `weixiucishu` int(11) DEFAULT NULL COMMENT '维修次数',
  `shangciweixiuriqi` date DEFAULT NULL COMMENT '上次维修日期',
  `xiangguanwendang` longtext COLLATE utf8mb4_unicode_ci COMMENT '相关文档',
  `danganjilu` longtext COLLATE utf8mb4_unicode_ci COMMENT '档案记录',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资产信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zichanxinxi`
--

LOCK TABLES `zichanxinxi` WRITE;
/*!40000 ALTER TABLE `zichanxinxi` DISABLE KEYS */;
INSERT INTO `zichanxinxi` VALUES (1,'2026-03-29 13:22:14','资产编号1','钢琴','upload/zichanxinxi_钢琴1.jpg,upload/zichanxinxi_钢琴2.jpg,upload/zichanxinxi_钢琴3.jpg','乐器','A2-4B1',127,'2026-03-29','20年',15,'闲置','艺术楼音乐厅','15000.00',9,'2026-03-29','','档案记录1'),(2,'2026-03-29 13:22:14','资产编号2','投影仪','upload/zichanxinxi_投影仪1.jpg,upload/zichanxinxi_投影仪2.jpg,upload/zichanxinxi_投影仪3.jpg','电子设备','Mastersizer3000',189,'2026-03-29','8年',5,'闲置','经管楼D201','5000.00',10,'2026-03-29','','档案记录2'),(3,'2026-03-29 13:22:14','资产编号3','化学试剂柜','upload/zichanxinxi_化学试剂柜1.jpg,upload/zichanxinxi_化学试剂柜2.jpg,upload/zichanxinxi_化学试剂柜3.jpg','分离设备','HH-S2',167,'2026-03-29','15年',29,'闲置','化工楼C101','2000.00',0,'2026-03-29','','档案记录3'),(4,'2026-03-29 13:22:14','资产编号4','超净工作台','upload/1774791504606_425.jpg','净化设备','DYY-6C',150,'2026-03-29','20年',18,'闲置','生物楼E105','8000.00',22,'2026-03-29','upload/1774791515771_814.doc','超净工作台，DYY-6C，闲置于生物楼E105。'),(5,'2026-03-29 13:22:14','资产编号5','生物安全柜','upload/1774791476929_462.jpg','电器设备','H1650-W',142,'2026-03-29','10年',24,'闲置','行政楼302办公室','3000.00',3,'2026-03-29','upload/1774791458349_748.doc','生物安全柜 H1650-W，闲置，行政楼302办公室。'),(6,'2026-03-29 13:22:14','资产编号6','图书扫描仪','upload/zichanxinxi_图书扫描仪1.jpg,upload/zichanxinxi_图书扫描仪2.jpg,upload/zichanxinxi_图书扫描仪3.jpg','电子设备','T100',88,'2026-03-29','7年',21,'闲置','图书馆三楼','38000.00',12,'2026-03-29','','档案记录6'),(7,'2026-03-29 13:22:14','资产编号7','服务器','upload/zichanxinxi_服务器1.jpg,upload/zichanxinxi_服务器2.jpg,upload/zichanxinxi_服务器3.jpg','电子设备','SW-CJ-2FD',135,'2026-03-29','6年',26,'闲置','数据中心机房','80000.00',1,'2026-03-29','','档案记录7'),(8,'2026-03-29 13:22:14','资产编号8','显微镜','upload/zichanxinxi_显微镜1.jpg,upload/zichanxinxi_显微镜2.jpg,upload/zichanxinxi_显微镜3.jpg','实验仪器','RT-6100',89,'2026-03-29','15年',9,'闲置','材料楼H202','18000.00',13,'2026-03-29','','档案记录8');
/*!40000 ALTER TABLE `zichanxinxi` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-30 19:51:29
