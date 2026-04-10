-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: jiaju159819z5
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
-- Current Database: `jiaju159819z5`
--

/*!40000 DROP DATABASE IF EXISTS `jiaju159819z5`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `jiaju159819z5` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `jiaju159819z5`;

--
-- Table structure for table `changjingchufa`
--

DROP TABLE IF EXISTS `changjingchufa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changjingchufa` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `shebeileixing` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  `xinghao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `changjingmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '场景名称',
  `liandongdongzuo` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联动动作',
  `liandongzhiling` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联动指令',
  `chufashijian` datetime DEFAULT NULL COMMENT '触发时间',
  `shebeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '设备图片',
  `chengyuanzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员账号',
  `chengyuanxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员姓名',
  `fangkezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客账号',
  `fangkexingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场景触发';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changjingchufa`
--

LOCK TABLES `changjingchufa` WRITE;
/*!40000 ALTER TABLE `changjingchufa` DISABLE KEYS */;
INSERT INTO `changjingchufa` VALUES (1,'2026-03-19 07:58:04','智能摄像头','安防设备','CV901','观影模式','灯光调暗、音响开启、电视打开','主灯关闭、氛围灯20%亮度、电视开机、家庭影院自动配对','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian1.jpg,upload/changjingchufa_shebeitupian2.jpg,upload/changjingchufa_shebeitupian3.jpg','008','李静','104','王静'),(2,'2026-03-19 07:58:04','智能空气净化器','净化设备','AP201','取暖模式','地暖启动、空调制热','地暖开启中档、空调辅助制热、保持室温22℃','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian2.jpg,upload/changjingchufa_shebeitupian3.jpg,upload/changjingchufa_shebeitupian4.jpg','003','林书豪','103','李军'),(3,'2026-03-19 07:58:04','智能热水器','热水设备','HW501','夜间起夜模式','地脚灯弱光亮起、不扰眠灯光','床下感应灯10%亮度、走廊灯柔和亮起、不触发主灯','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian3.jpg,upload/changjingchufa_shebeitupian4.jpg,upload/changjingchufa_shebeitupian5.jpg','002','张明','108','刘敏'),(4,'2026-03-19 07:58:04','智能灯泡','照明设备','BL301','回家模式','灯光开启、空调启动、窗帘打开','执行全屋照明50%亮度、空调26℃制冷、窗帘自动拉开','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian4.jpg,upload/changjingchufa_shebeitupian5.jpg,upload/changjingchufa_shebeitupian6.jpg','004','王强','101','张雨'),(5,'2026-03-19 07:58:04','智能空调','温控设备','AC801','办公模式','台灯开启、空调调温、降噪模式','护眼台灯自动亮起、空调26℃、音响切换降噪模式','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian5.jpg,upload/changjingchufa_shebeitupian6.jpg,upload/changjingchufa_shebeitupian7.jpg','005','赵阳','102','赵芳'),(6,'2026-03-19 07:58:04','智能门锁','门禁设备','SL2026','通风模式','空调关闭、新风系统启动','关闭室内空调、新风自动开启中档换气、空气净化启动','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian6.jpg,upload/changjingchufa_shebeitupian7.jpg,upload/changjingchufa_shebeitupian8.jpg','006','董珊','105','王磊'),(7,'2026-03-19 07:58:04','智能烤箱','厨电设备','OV601','空气净化模式','空气净化器启动、新风增氧','净化器自动开到中档、新风系统开启、联动显示室内空气质量','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian7.jpg,upload/changjingchufa_shebeitupian8.jpg,upload/changjingchufa_shebeitupian1.jpg','007','陈浩','107','陈明'),(8,'2026-03-19 07:58:04','智能洗碗机','厨电设备','DW701','沐浴模式','浴霸开启、排风扇待命、暖光灯打开','浴霸暖风启动、浴室暖光灯点亮、排风扇待机状态','2026-03-19 15:58:04','upload/changjingchufa_shebeitupian8.jpg,upload/changjingchufa_shebeitupian1.jpg,upload/changjingchufa_shebeitupian2.jpg','001','朱琳','106','李静');
/*!40000 ALTER TABLE `changjingchufa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `changjingguanli`
--

DROP TABLE IF EXISTS `changjingguanli`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `changjingguanli` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `changjingmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '场景名称',
  `chufatiaojian` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '触发条件',
  `liandongdongzuo` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '联动动作',
  `liandongzhiling` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '联动指令',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='场景管理';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `changjingguanli`
--

LOCK TABLES `changjingguanli` WRITE;
/*!40000 ALTER TABLE `changjingguanli` DISABLE KEYS */;
INSERT INTO `changjingguanli` VALUES (1,'2026-03-19 07:58:04','观影模式','点击影院按键','灯光调暗、音响开启、电视打开','主灯关闭、氛围灯20%亮度、电视开机、家庭影院自动配对'),(2,'2026-03-19 07:58:04','取暖模式','室内温度低于18℃','地暖启动、空调制热','地暖开启中档、空调辅助制热、保持室温22℃'),(3,'2026-03-19 07:58:04','夜间起夜模式','床下人体感应','地脚灯弱光亮起、不扰眠灯光','床下感应灯10%亮度、走廊灯柔和亮起、不触发主灯'),(4,'2026-03-19 07:58:04','回家模式','开门指纹验证成功','灯光开启、空调启动、窗帘打开','执行全屋照明50%亮度、空调26℃制冷、窗帘自动拉开'),(5,'2026-03-19 07:58:04','办公模式','书桌人体感应','台灯开启、空调调温、降噪模式','护眼台灯自动亮起、空调26℃、音响切换降噪模式'),(6,'2026-03-19 07:58:04','通风模式','窗户打开传感器','空调关闭、新风系统启动','关闭室内空调、新风自动开启中档换气、空气净化启动'),(7,'2026-03-19 07:58:04','空气净化模式','PM2.5超标','空气净化器启动、新风增氧','净化器自动开到中档、新风系统开启、联动显示室内空气质量'),(8,'2026-03-19 07:58:04','沐浴模式','浴室人体感应','浴霸开启、排风扇待命、暖光灯打开','浴霸暖风启动、浴室暖光灯点亮、排风扇待机状态');
/*!40000 ALTER TABLE `changjingguanli` ENABLE KEYS */;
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
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(26,'fLoginBackgroundImg','',NULL,3),(27,'fRegisterBackgroudImg','',NULL,3),(28,'fTopLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiatingchengyuan`
--

DROP TABLE IF EXISTS `jiatingchengyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiatingchengyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `chengyuanzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '成员账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `chengyuanxingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '成员姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `shoujihao` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机号',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `chengyuanzhanghao` (`chengyuanzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='家庭成员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiatingchengyuan`
--

LOCK TABLES `jiatingchengyuan` WRITE;
/*!40000 ALTER TABLE `jiatingchengyuan` DISABLE KEYS */;
INSERT INTO `jiatingchengyuan` VALUES (11,'2026-03-19 07:58:04','008','123456','李静','男','13567890123','upload/jiatingchengyuan_touxiang1.jpg',0),(12,'2026-03-19 07:58:04','003','123456','林书豪','男','13987654321','upload/jiatingchengyuan_touxiang2.jpg',0),(13,'2026-03-19 07:58:04','002','123456','张明','男','13187654321','upload/jiatingchengyuan_touxiang3.jpg',0),(14,'2026-03-19 07:58:04','004','123456','王强','男','13678901234','upload/jiatingchengyuan_touxiang4.jpg',0),(15,'2026-03-19 07:58:04','005','123456','赵阳','男','13812345678','upload/jiatingchengyuan_touxiang5.jpg',0),(16,'2026-03-19 07:58:04','006','123456','董珊','男','13276543210','upload/jiatingchengyuan_touxiang6.jpg',0),(17,'2026-03-19 07:58:04','007','123456','陈浩','男','15212345678','upload/jiatingchengyuan_touxiang7.jpg',0),(18,'2026-03-19 07:58:04','001','123456','朱琳','男','13012345678','upload/jiatingchengyuan_touxiang8.jpg',0);
/*!40000 ALTER TABLE `jiatingchengyuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `linshifangke`
--

DROP TABLE IF EXISTS `linshifangke`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `linshifangke` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fangkezhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '访客账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `fangkexingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '访客姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `shoujihao` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机号',
  `shebeileixing` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `fangkezhanghao` (`fangkezhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='临时访客';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `linshifangke`
--

LOCK TABLES `linshifangke` WRITE;
/*!40000 ALTER TABLE `linshifangke` DISABLE KEYS */;
INSERT INTO `linshifangke` VALUES (21,'2026-03-19 07:58:04','104','123456','王静','男','13456789012','安防设备','upload/linshifangke_touxiang1.jpg',0),(22,'2026-03-19 07:58:04','103','123456','李军','男','13445678901','净化设备','upload/linshifangke_touxiang2.jpg',0),(23,'2026-03-19 07:58:04','108','123456','刘敏','男','13434567890','热水设备','upload/linshifangke_touxiang3.jpg',0),(24,'2026-03-19 07:58:04','101','123456','张雨','男','13589012345','照明设备','upload/linshifangke_touxiang4.jpg',0),(25,'2026-03-19 07:58:04','102','123456','赵芳','男','13423456789','温控设备','upload/linshifangke_touxiang5.jpg',0),(26,'2026-03-19 07:58:04','105','123456','王磊','男','13567890123','门禁设备','upload/linshifangke_touxiang6.jpg',0),(27,'2026-03-19 07:58:04','107','123456','陈明','男','13523456789','厨电设备','upload/linshifangke_touxiang7.jpg',0),(28,'2026-03-19 07:58:04','106','123456','李静','男','13489012345','厨电设备','upload/linshifangke_touxiang8.jpg',0);
/*!40000 ALTER TABLE `linshifangke` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `messages`
--

DROP TABLE IF EXISTS `messages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `messages` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '留言人id',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '留言内容',
  `cpicture` longtext COLLATE utf8mb4_unicode_ci COMMENT '留言图片',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `rpicture` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复图片',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统问题';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `messages`
--

LOCK TABLES `messages` WRITE;
/*!40000 ALTER TABLE `messages` DISABLE KEYS */;
INSERT INTO `messages` VALUES (1,'2026-03-19 07:58:05',1,'用户名1','upload/messages_avatarurl1.jpg','留言内容1','upload/messages_cpicture1.jpg','回复内容1','upload/messages_rpicture1.jpg'),(2,'2026-03-19 07:58:05',2,'用户名2','upload/messages_avatarurl2.jpg','留言内容2','upload/messages_cpicture2.jpg','回复内容2','upload/messages_rpicture2.jpg'),(3,'2026-03-19 07:58:05',3,'用户名3','upload/messages_avatarurl3.jpg','留言内容3','upload/messages_cpicture3.jpg','回复内容3','upload/messages_rpicture3.jpg'),(4,'2026-03-19 07:58:05',4,'用户名4','upload/messages_avatarurl4.jpg','留言内容4','upload/messages_cpicture4.jpg','回复内容4','upload/messages_rpicture4.jpg'),(5,'2026-03-19 07:58:05',5,'用户名5','upload/messages_avatarurl5.jpg','留言内容5','upload/messages_cpicture5.jpg','回复内容5','upload/messages_rpicture5.jpg'),(6,'2026-03-19 07:58:05',6,'用户名6','upload/messages_avatarurl6.jpg','留言内容6','upload/messages_cpicture6.jpg','回复内容6','upload/messages_rpicture6.jpg'),(7,'2026-03-19 07:58:05',7,'用户名7','upload/messages_avatarurl7.jpg','留言内容7','upload/messages_cpicture7.jpg','回复内容7','upload/messages_rpicture7.jpg'),(8,'2026-03-19 07:58:05',8,'用户名8','upload/messages_avatarurl8.jpg','留言内容8','upload/messages_cpicture8.jpg','回复内容8','upload/messages_rpicture8.jpg');
/*!40000 ALTER TABLE `messages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shebeiguzhangpaicha`
--

DROP TABLE IF EXISTS `shebeiguzhangpaicha`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shebeiguzhangpaicha` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fankuibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '反馈编号',
  `shebeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `shebeileixing` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  `xinghao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `fankuishijian` datetime DEFAULT NULL COMMENT '反馈时间',
  `guzhangpaicha` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '故障排查',
  `wentichuli` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '问题处理',
  `shebeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '设备图片',
  `chengyuanzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员账号',
  `chengyuanxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员姓名',
  `fangkezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客账号',
  `fangkexingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备故障排查';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shebeiguzhangpaicha`
--

LOCK TABLES `shebeiguzhangpaicha` WRITE;
/*!40000 ALTER TABLE `shebeiguzhangpaicha` DISABLE KEYS */;
INSERT INTO `shebeiguzhangpaicha` VALUES (1,'2026-03-19 07:58:05','反馈编号1','智能摄像头','安防设备','CV901','2026-03-19 15:58:05','夜视功能失效','更换红外补光灯并升级固件','upload/shebeiguzhangpaicha_shebeitupian1.jpg,upload/shebeiguzhangpaicha_shebeitupian2.jpg,upload/shebeiguzhangpaicha_shebeitupian3.jpg','008','李静','104','王静'),(2,'2026-03-19 07:58:05','反馈编号2','智能空气净化器','净化设备','AP201','2026-03-19 15:58:05','指示灯闪烁报警','更换复合滤芯并重置报警程序','upload/shebeiguzhangpaicha_shebeitupian2.jpg,upload/shebeiguzhangpaicha_shebeitupian3.jpg,upload/shebeiguzhangpaicha_shebeitupian4.jpg','003','林书豪','103','李军'),(3,'2026-03-19 07:58:05','反馈编号3','智能热水器','热水设备','HW501','2026-03-19 15:58:05','出水温度波动','更换温控阀并清洗内胆水垢','upload/shebeiguzhangpaicha_shebeitupian3.jpg,upload/shebeiguzhangpaicha_shebeitupian4.jpg,upload/shebeiguzhangpaicha_shebeitupian5.jpg','002','张明','108','刘敏'),(4,'2026-03-19 07:58:05','反馈编号4','智能灯泡','照明设备','BL301','2026-03-19 15:58:05','亮度忽明忽暗','更换稳压驱动模块并检查线路','upload/shebeiguzhangpaicha_shebeitupian4.jpg,upload/shebeiguzhangpaicha_shebeitupian5.jpg,upload/shebeiguzhangpaicha_shebeitupian6.jpg','004','王强','101','张雨'),(5,'2026-03-19 07:58:05','反馈编号5','智能空调','温控设备','AC801','2026-03-19 15:58:05','外机噪音过大','紧固外机螺丝并清洗外机散热片','upload/shebeiguzhangpaicha_shebeitupian5.jpg,upload/shebeiguzhangpaicha_shebeitupian6.jpg,upload/shebeiguzhangpaicha_shebeitupian7.jpg','005','赵阳','102','赵芳'),(6,'2026-03-19 07:58:05','反馈编号6','智能门锁','门禁设备','SL2026','2026-03-19 15:58:05','指纹识别迟钝','清洁指纹识别模块并重新录入指纹','upload/shebeiguzhangpaicha_shebeitupian6.jpg,upload/shebeiguzhangpaicha_shebeitupian7.jpg,upload/shebeiguzhangpaicha_shebeitupian8.jpg','006','董珊','105','王磊'),(7,'2026-03-19 07:58:05','反馈编号7','智能烤箱','厨电设备','OV601','2026-03-19 15:58:05','升温速度缓慢','更换加热管并校准温控探头','upload/shebeiguzhangpaicha_shebeitupian7.jpg,upload/shebeiguzhangpaicha_shebeitupian8.jpg,upload/shebeiguzhangpaicha_shebeitupian1.jpg','007','陈浩','107','陈明'),(8,'2026-03-19 07:58:05','反馈编号8','智能洗碗机','厨电设备','DW701','2026-03-19 15:58:05','餐具残留水渍','调整水压参数并清洗喷淋臂','upload/shebeiguzhangpaicha_shebeitupian8.jpg,upload/shebeiguzhangpaicha_shebeitupian1.jpg,upload/shebeiguzhangpaicha_shebeitupian2.jpg','001','朱琳','106','李静');
/*!40000 ALTER TABLE `shebeiguzhangpaicha` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shebeikongzhi`
--

DROP TABLE IF EXISTS `shebeikongzhi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shebeikongzhi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `shebeileixing` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  `xinghao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `dengguangkaiguan` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '灯光开关',
  `wendudiaojie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '温度调节',
  `yunxingshijian` datetime DEFAULT NULL COMMENT '运行时间',
  `tingzhishijian` datetime DEFAULT NULL COMMENT '停止时间',
  `shebeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '设备图片',
  `chengyuanzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员账号',
  `chengyuanxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员姓名',
  `fangkezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客账号',
  `fangkexingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备控制';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shebeikongzhi`
--

LOCK TABLES `shebeikongzhi` WRITE;
/*!40000 ALTER TABLE `shebeikongzhi` DISABLE KEYS */;
INSERT INTO `shebeikongzhi` VALUES (1,'2026-03-19 07:58:04','智能摄像头','安防设备','CV901','开','温度调节1','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian1.jpg,upload/shebeikongzhi_shebeitupian2.jpg,upload/shebeikongzhi_shebeitupian3.jpg','008','李静','104','王静'),(2,'2026-03-19 07:58:04','智能空气净化器','净化设备','AP201','开','温度调节2','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian2.jpg,upload/shebeikongzhi_shebeitupian3.jpg,upload/shebeikongzhi_shebeitupian4.jpg','003','林书豪','103','李军'),(3,'2026-03-19 07:58:04','智能热水器','热水设备','HW501','开','温度调节3','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian3.jpg,upload/shebeikongzhi_shebeitupian4.jpg,upload/shebeikongzhi_shebeitupian5.jpg','002','张明','108','刘敏'),(4,'2026-03-19 07:58:04','智能灯泡','照明设备','BL301','开','温度调节4','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian4.jpg,upload/shebeikongzhi_shebeitupian5.jpg,upload/shebeikongzhi_shebeitupian6.jpg','004','王强','101','张雨'),(5,'2026-03-19 07:58:04','智能空调','温控设备','AC801','开','温度调节5','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian5.jpg,upload/shebeikongzhi_shebeitupian6.jpg,upload/shebeikongzhi_shebeitupian7.jpg','005','赵阳','102','赵芳'),(6,'2026-03-19 07:58:04','智能门锁','门禁设备','SL2026','开','温度调节6','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian6.jpg,upload/shebeikongzhi_shebeitupian7.jpg,upload/shebeikongzhi_shebeitupian8.jpg','006','董珊','105','王磊'),(7,'2026-03-19 07:58:04','智能烤箱','厨电设备','OV601','开','温度调节7','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian7.jpg,upload/shebeikongzhi_shebeitupian8.jpg,upload/shebeikongzhi_shebeitupian1.jpg','007','陈浩','107','陈明'),(8,'2026-03-19 07:58:04','智能洗碗机','厨电设备','DW701','开','温度调节8','2026-03-19 15:58:04','2026-03-19 15:58:04','upload/shebeikongzhi_shebeitupian8.jpg,upload/shebeikongzhi_shebeitupian1.jpg,upload/shebeikongzhi_shebeitupian2.jpg','001','朱琳','106','李静');
/*!40000 ALTER TABLE `shebeikongzhi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shebeileixing`
--

DROP TABLE IF EXISTS `shebeileixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shebeileixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shebeileixing` (`shebeileixing`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shebeileixing`
--

LOCK TABLES `shebeileixing` WRITE;
/*!40000 ALTER TABLE `shebeileixing` DISABLE KEYS */;
INSERT INTO `shebeileixing` VALUES (1,'2026-03-19 07:58:04','安防设备'),(2,'2026-03-19 07:58:04','净化设备'),(3,'2026-03-19 07:58:04','热水设备'),(4,'2026-03-19 07:58:04','照明设备'),(5,'2026-03-19 07:58:04','温控设备'),(6,'2026-03-19 07:58:04','门禁设备'),(7,'2026-03-19 07:58:04','厨电设备'),(8,'2026-03-19 07:58:04','设备类型8');
/*!40000 ALTER TABLE `shebeileixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shebeiwentifankui`
--

DROP TABLE IF EXISTS `shebeiwentifankui`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shebeiwentifankui` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `fankuibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '反馈编号',
  `shebeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `shebeileixing` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  `xinghao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `fankuishijian` datetime DEFAULT NULL COMMENT '反馈时间',
  `shiyongwenti` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '使用问题',
  `shebeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '设备图片',
  `chengyuanzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员账号',
  `chengyuanxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '成员姓名',
  `fangkezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客账号',
  `fangkexingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '访客姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `fankuibianhao` (`fankuibianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备问题反馈';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shebeiwentifankui`
--

LOCK TABLES `shebeiwentifankui` WRITE;
/*!40000 ALTER TABLE `shebeiwentifankui` DISABLE KEYS */;
INSERT INTO `shebeiwentifankui` VALUES (1,'2026-03-19 07:58:04','1111111111','智能摄像头','安防设备','CV901','2026-03-19 15:58:04','夜视功能失效','upload/shebeiwentifankui_shebeitupian1.jpg,upload/shebeiwentifankui_shebeitupian2.jpg,upload/shebeiwentifankui_shebeitupian3.jpg','008','李静','104','王静','是',''),(2,'2026-03-19 07:58:04','2222222222','智能空气净化器','净化设备','AP201','2026-03-19 15:58:04','指示灯闪烁报警','upload/shebeiwentifankui_shebeitupian2.jpg,upload/shebeiwentifankui_shebeitupian3.jpg,upload/shebeiwentifankui_shebeitupian4.jpg','003','林书豪','103','李军','是',''),(3,'2026-03-19 07:58:04','3333333333','智能热水器','热水设备','HW501','2026-03-19 15:58:04','出水温度波动','upload/shebeiwentifankui_shebeitupian3.jpg,upload/shebeiwentifankui_shebeitupian4.jpg,upload/shebeiwentifankui_shebeitupian5.jpg','002','张明','108','刘敏','是',''),(4,'2026-03-19 07:58:04','4444444444','智能灯泡','照明设备','BL301','2026-03-19 15:58:04','亮度忽明忽暗','upload/shebeiwentifankui_shebeitupian4.jpg,upload/shebeiwentifankui_shebeitupian5.jpg,upload/shebeiwentifankui_shebeitupian6.jpg','004','王强','101','张雨','是',''),(5,'2026-03-19 07:58:04','5555555555','智能空调','温控设备','AC801','2026-03-19 15:58:04','外机噪音过大','upload/shebeiwentifankui_shebeitupian5.jpg,upload/shebeiwentifankui_shebeitupian6.jpg,upload/shebeiwentifankui_shebeitupian7.jpg','005','赵阳','102','赵芳','是',''),(6,'2026-03-19 07:58:04','6666666666','智能门锁','门禁设备','SL2026','2026-03-19 15:58:04','指纹识别迟钝','upload/shebeiwentifankui_shebeitupian6.jpg,upload/shebeiwentifankui_shebeitupian7.jpg,upload/shebeiwentifankui_shebeitupian8.jpg','006','董珊','105','王磊','是',''),(7,'2026-03-19 07:58:04','7777777777','智能烤箱','厨电设备','OV601','2026-03-19 15:58:04','升温速度缓慢','upload/shebeiwentifankui_shebeitupian7.jpg,upload/shebeiwentifankui_shebeitupian8.jpg,upload/shebeiwentifankui_shebeitupian1.jpg','007','陈浩','107','陈明','是',''),(8,'2026-03-19 07:58:04','8888888888','智能洗碗机','厨电设备','DW701','2026-03-19 15:58:04','餐具残留水渍','upload/shebeiwentifankui_shebeitupian8.jpg,upload/shebeiwentifankui_shebeitupian1.jpg,upload/shebeiwentifankui_shebeitupian2.jpg','001','朱琳','106','李静','是','');
/*!40000 ALTER TABLE `shebeiwentifankui` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shebeixinxi`
--

DROP TABLE IF EXISTS `shebeixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shebeixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备名称',
  `shebeileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备类型',
  `xinghao` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '型号',
  `nenghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '能耗',
  `yunxingzhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '运行状态',
  `shebeimiaoshu` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备描述',
  `shebeitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '设备图片',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shebeixinxi`
--

LOCK TABLES `shebeixinxi` WRITE;
/*!40000 ALTER TABLE `shebeixinxi` DISABLE KEYS */;
INSERT INTO `shebeixinxi` VALUES (1,'2026-03-19 07:58:04','智能摄像头','安防设备','CV901','0.6','已运行','24小时运行','upload/shebeixinxi_shebeitupian1.jpg,upload/shebeixinxi_shebeitupian2.jpg,upload/shebeixinxi_shebeitupian3.jpg'),(2,'2026-03-19 07:58:04','智能空气净化器','净化设备','AP201','1.5','已运行','每日持续使用','upload/shebeixinxi_shebeitupian2.jpg,upload/shebeixinxi_shebeitupian3.jpg,upload/shebeixinxi_shebeitupian4.jpg'),(3,'2026-03-19 07:58:04','智能热水器','热水设备','HW501','18.2','已运行','早晚高峰使用','upload/shebeixinxi_shebeitupian3.jpg,upload/shebeixinxi_shebeitupian4.jpg,upload/shebeixinxi_shebeitupian5.jpg'),(4,'2026-03-19 07:58:04','智能灯泡','照明设备','BL301','0.3','已运行','夜间感应使用','upload/shebeixinxi_shebeitupian4.jpg,upload/shebeixinxi_shebeitupian5.jpg,upload/shebeixinxi_shebeitupian6.jpg'),(5,'2026-03-19 07:58:04','智能空调','温控设备','AC801','12.8','已运行','夏季高频使用','upload/shebeixinxi_shebeitupian5.jpg,upload/shebeixinxi_shebeitupian6.jpg,upload/shebeixinxi_shebeitupian7.jpg'),(6,'2026-03-19 07:58:04','智能门锁','门禁设备','SL2026','0.8','已运行','每日高频使用','upload/shebeixinxi_shebeitupian6.jpg,upload/shebeixinxi_shebeitupian7.jpg,upload/shebeixinxi_shebeitupian8.jpg'),(7,'2026-03-19 07:58:04','智能烤箱','厨电设备','OV601','15.6','已运行','周末偶尔使用','upload/shebeixinxi_shebeitupian7.jpg,upload/shebeixinxi_shebeitupian8.jpg,upload/shebeixinxi_shebeitupian1.jpg'),(8,'2026-03-19 07:58:04','智能洗碗机','厨电设备','DW701','4.8','已运行','每日饭后使用','upload/shebeixinxi_shebeitupian8.jpg,upload/shebeixinxi_shebeitupian1.jpg,upload/shebeixinxi_shebeitupian2.jpg');
/*!40000 ALTER TABLE `shebeixinxi` ENABLE KEYS */;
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
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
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
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='家庭管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-03-19 07:58:05','admin','admin','upload/image1.jpg','管理员');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yunweizhichirenyuan`
--

DROP TABLE IF EXISTS `yunweizhichirenyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yunweizhichirenyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yunweizhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '运维账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `yunweixingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '运维姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `shoujihao` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机号',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yunweizhanghao` (`yunweizhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='运维支持人员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yunweizhichirenyuan`
--

LOCK TABLES `yunweizhichirenyuan` WRITE;
/*!40000 ALTER TABLE `yunweizhichirenyuan` DISABLE KEYS */;
INSERT INTO `yunweizhichirenyuan` VALUES (31,'2026-03-19 07:58:04','3002','123456','徐敏','男','13456789012','upload/yunweizhichirenyuan_touxiang1.jpg',0),(32,'2026-03-19 07:58:04','3008','123456','郑涛','男','13445678901','upload/yunweizhichirenyuan_touxiang2.jpg',0),(33,'2026-03-19 07:58:04','3004','123456','杨丽','男','13434567890','upload/yunweizhichirenyuan_touxiang3.jpg',0),(34,'2026-03-19 07:58:04','3005','123456','黄军','男','13589012345','upload/yunweizhichirenyuan_touxiang4.jpg',0),(35,'2026-03-19 07:58:04','3001','123456','高杰','男','13423456789','upload/yunweizhichirenyuan_touxiang5.jpg',0),(36,'2026-03-19 07:58:04','3003','123456','谢伟','男','13567890123','upload/yunweizhichirenyuan_touxiang6.jpg',0),(37,'2026-03-19 07:58:04','3006','123456','刘强','男','13523456789','upload/yunweizhichirenyuan_touxiang7.jpg',0),(38,'2026-03-19 07:58:04','3007','123456','吴敏','男','13489012345','upload/yunweizhichirenyuan_touxiang8.jpg',0);
/*!40000 ALTER TABLE `yunweizhichirenyuan` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-24 17:43:24
