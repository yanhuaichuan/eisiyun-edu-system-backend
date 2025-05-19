/*
 Navicat Premium Data Transfer

 Source Server         : MacPro本机MySQL服务
 Source Server Type    : MySQL
 Source Server Version : 90200
 Source Host           : localhost:3306
 Source Schema         : zaixianjiaoyu

 Target Server Type    : MySQL
 Target Server Version : 90200
 File Encoding         : 65001

 Date: 19/05/2025 11:16:08
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for baomingkecheng
-- ----------------------------
DROP TABLE IF EXISTS `baomingkecheng`;
CREATE TABLE `baomingkecheng` (
  `id` int NOT NULL AUTO_INCREMENT,
  `baomingbianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengbianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `leixing` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengmingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kebaorenshu` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `baomingrenshu` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshigonghao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshixingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshidianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `yonghuming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xueshengxingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xueshengdianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `issh` varchar(10) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT '0',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `userId` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of baomingkecheng
-- ----------------------------
BEGIN;
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (11, '202408286221', '202405157469', '线上课程', '课程1', '2', '1', '001', '林书豪', '13623256544', '001', '王柏弘', '13748589658', '1', '1', '2025-02-15 17:54:03', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (12, '202503157729', '202405157469', '线上课程', '课程2', '1', NULL, '001', '林书豪', '13623256544', 'xiaoyi', '7', '8', '5676889', '1', '2025-03-15 10:37:07', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (14, '20250315961', '202405156651', '线上课程', '课程2', '0', NULL, '001', '林书豪', '13623256544', 'xiaoyi', '柴歌', '13233125473', NULL, '1', '2025-03-15 15:09:21', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (16, '202503157273', '202405156651', '线上课程', '课程2', '0', NULL, '001', '林书豪', '13623256544', 'xiaoyi', '柴', '13233125473', NULL, '1', '2025-03-15 15:28:48', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (20, '202504038882', '202405156651', '线上课程', '课程2', '0', NULL, '001', '林书豪', '13623256544', '001', '王柏弘', '13748589658', NULL, '0', '2025-04-03 15:57:29', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (26, '2025040858997', '2025040553018', NULL, '初中数学题', NULL, NULL, NULL, NULL, NULL, '001', 'dd王柏弘', NULL, NULL, '0', '2025-04-08 15:38:14', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (27, '2025041521309', '2025041560718', NULL, '重生之我在汉堡王搓Java', NULL, NULL, '系统-admin', '系统-admin', '系统-admin', '001', 'dd王柏弘', NULL, NULL, '0', '2025-04-15 17:45:16', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (28, '2025041873558', '2025041560718', NULL, '重生之我在汉堡王搓Java', NULL, NULL, '系统-admin', '系统-admin', '系统-admin', 'xiaoyi', '柴歌', NULL, NULL, '0', '2025-04-18 13:21:46', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (29, '2025041814851', '2025040553018', NULL, '初中数学题', NULL, NULL, NULL, NULL, NULL, 'xiaoyi', '柴歌', NULL, NULL, '0', '2025-04-18 13:28:10', '12');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (30, '2025041867554', '2025041560718', NULL, '重生之我在汉堡王搓Java', NULL, NULL, '系统-admin', '系统-admin', '系统-admin', 'chy123', 'coffer', NULL, NULL, '0', '2025-04-18 13:48:22', '14');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (31, '2025041820045', '2025040553018', NULL, '初中数学题', NULL, NULL, NULL, NULL, NULL, 'chy123', 'coffer', NULL, NULL, '0', '2025-04-18 14:00:14', '14');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (32, '2025041853678', '2025041814587', NULL, '师大化学课', NULL, NULL, '系统-admin', '系统-admin', '系统-admin', '001', 'dd王柏弘', NULL, NULL, '0', '2025-04-18 18:41:05', '11');
INSERT INTO `baomingkecheng` (`id`, `baomingbianhao`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `kebaorenshu`, `baomingrenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `yonghuming`, `xueshengxingming`, `xueshengdianhua`, `beizhu`, `issh`, `addtime`, `userId`) VALUES (33, '2025041816701', '2025041814587', NULL, '师大化学课', NULL, NULL, '系统-admin', '系统-admin', '系统-admin', 'chy123', 'coffer', NULL, NULL, '0', '2025-04-18 18:49:07', '14');
COMMIT;

-- ----------------------------
-- Table structure for bianhuantu
-- ----------------------------
DROP TABLE IF EXISTS `bianhuantu`;
CREATE TABLE `bianhuantu` (
  `id` int NOT NULL AUTO_INCREMENT,
  `mingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `tupian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of bianhuantu
-- ----------------------------
BEGIN;
INSERT INTO `bianhuantu` (`id`, `mingcheng`, `tupian`, `addtime`) VALUES (1, 'P名称', '/files/download/73', '2025-02-15 15:20:01');
INSERT INTO `bianhuantu` (`id`, `mingcheng`, `tupian`, `addtime`) VALUES (2, 'C名称', '/files/download/74', '2025-02-15 15:20:01');
INSERT INTO `bianhuantu` (`id`, `mingcheng`, `tupian`, `addtime`) VALUES (3, 'N名称', '/files/download/72', '2025-02-15 15:20:01');
INSERT INTO `bianhuantu` (`id`, `mingcheng`, `tupian`, `addtime`) VALUES (4, 'Q名称', '/files/download/75', '2025-02-15 15:20:01');
INSERT INTO `bianhuantu` (`id`, `mingcheng`, `tupian`, `addtime`) VALUES (5, 'H名称', '/files/download/76', '2025-02-15 15:20:01');
INSERT INTO `bianhuantu` (`id`, `mingcheng`, `tupian`, `addtime`) VALUES (7, 'E名称', '/files/download/71', '2025-03-15 10:13:18');
INSERT INTO `bianhuantu` (`id`, `mingcheng`, `tupian`, `addtime`) VALUES (8, 'A', '/files/download/98', '2025-04-18 14:50:30');
COMMIT;

-- ----------------------------
-- Table structure for buzhizuoye
-- ----------------------------
DROP TABLE IF EXISTS `buzhizuoye`;
CREATE TABLE `buzhizuoye` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `kecheng` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `zhangjie` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `zuoye` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `fabushijian` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `gonghao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `mingzi` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `addtime` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of buzhizuoye
-- ----------------------------
BEGIN;
INSERT INTO `buzhizuoye` (`id`, `kecheng`, `zhangjie`, `zuoye`, `fabushijian`, `gonghao`, `mingzi`, `addtime`) VALUES (1, '线上课程', '第一张', '完成练习3', '2025-03-15', '001', NULL, '2025-03-15 11:15:26');
INSERT INTO `buzhizuoye` (`id`, `kecheng`, `zhangjie`, `zuoye`, `fabushijian`, `gonghao`, `mingzi`, `addtime`) VALUES (2, '1', '1', '完成练习', '2025-03-15', '001', NULL, '2025-03-15 16:29:53');
COMMIT;

-- ----------------------------
-- Table structure for chengjixinxi
-- ----------------------------
DROP TABLE IF EXISTS `chengjixinxi`;
CREATE TABLE `chengjixinxi` (
  `id` int NOT NULL AUTO_INCREMENT,
  `chengjibianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengbianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengmingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `yonghuming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xueshengxingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `zuoyeqingkuang` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `chengji` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xuefen` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshigonghao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshixingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshidianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of chengjixinxi
-- ----------------------------
BEGIN;
INSERT INTO `chengjixinxi` (`id`, `chengjibianhao`, `kechengbianhao`, `kechengmingcheng`, `yonghuming`, `xueshengxingming`, `zuoyeqingkuang`, `chengji`, `xuefen`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `addtime`) VALUES (3, '202408286933', '202405156651', '123', '001', '王柏弘', '很好', '80', '5', '001', '林书豪', '13623256544', '1', '2025-02-15 17:21:38');
INSERT INTO `chengjixinxi` (`id`, `chengjibianhao`, `kechengbianhao`, `kechengmingcheng`, `yonghuming`, `xueshengxingming`, `zuoyeqingkuang`, `chengji`, `xuefen`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `addtime`) VALUES (4, '20240828702', '202405156651', '123', '001', '王柏弘', '1', '50', '2', '001', '林书豪', '13623256544', '1', '2025-02-15 17:25:08');
INSERT INTO `chengjixinxi` (`id`, `chengjibianhao`, `kechengbianhao`, `kechengmingcheng`, `yonghuming`, `xueshengxingming`, `zuoyeqingkuang`, `chengji`, `xuefen`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `addtime`) VALUES (5, '202408285038', '202405157469', '线上课程', '001', '王柏弘', '1', '55', '5', '001', '林书豪', '13623256544', '4', '2025-02-15 17:56:03');
INSERT INTO `chengjixinxi` (`id`, `chengjibianhao`, `kechengbianhao`, `kechengmingcheng`, `yonghuming`, `xueshengxingming`, `zuoyeqingkuang`, `chengji`, `xuefen`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `addtime`) VALUES (6, '202503157128', '202405157469', '线上课程', 'xiaoyi', '7', '完成', '97', NULL, '001', '林书豪', '13623256544', NULL, '2025-03-15 13:16:56');
COMMIT;

-- ----------------------------
-- Table structure for collect
-- ----------------------------
DROP TABLE IF EXISTS `collect`;
CREATE TABLE `collect` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int DEFAULT NULL,
  `shangpinxinxiID` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=latin1 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of collect
-- ----------------------------
BEGIN;
INSERT INTO `collect` (`id`, `user_id`, `shangpinxinxiID`) VALUES (24, 11, 3);
INSERT INTO `collect` (`id`, `user_id`, `shangpinxinxiID`) VALUES (25, 11, 2);
INSERT INTO `collect` (`id`, `user_id`, `shangpinxinxiID`) VALUES (26, 12, 3);
COMMIT;

-- ----------------------------
-- Table structure for course_comment
-- ----------------------------
DROP TABLE IF EXISTS `course_comment`;
CREATE TABLE `course_comment` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `course_no` varchar(255) COLLATE utf8mb4_general_ci NOT NULL,
  `content` text COLLATE utf8mb4_general_ci NOT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `yonghuming` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ----------------------------
-- Records of course_comment
-- ----------------------------
BEGIN;
INSERT INTO `course_comment` (`id`, `course_no`, `content`, `create_time`, `yonghuming`) VALUES (16, '2025041814587', '324234', '2025-04-18 22:25:36', '001');
INSERT INTO `course_comment` (`id`, `course_no`, `content`, `create_time`, `yonghuming`) VALUES (17, '2025041814587', '23432432', '2025-04-18 23:13:51', NULL);
INSERT INTO `course_comment` (`id`, `course_no`, `content`, `create_time`, `yonghuming`) VALUES (18, '2025041814587', '23432', '2025-04-18 23:15:48', 'chy123');
INSERT INTO `course_comment` (`id`, `course_no`, `content`, `create_time`, `yonghuming`) VALUES (19, '2025041814587', '43543', '2025-04-18 23:16:46', 'chy123');
INSERT INTO `course_comment` (`id`, `course_no`, `content`, `create_time`, `yonghuming`) VALUES (20, '202405156651', '34543', '2025-04-20 16:00:35', '001');
INSERT INTO `course_comment` (`id`, `course_no`, `content`, `create_time`, `yonghuming`) VALUES (21, '202405156651', '65765', '2025-04-20 16:00:38', '001');
COMMIT;

-- ----------------------------
-- Table structure for danxuanti
-- ----------------------------
DROP TABLE IF EXISTS `danxuanti`;
CREATE TABLE `danxuanti` (
  `id` int NOT NULL AUTO_INCREMENT,
  `shitibianhao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `kecheng` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `timu` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangA` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangB` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangC` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangD` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `daan` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `jiexi` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `addtime` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of danxuanti
-- ----------------------------
BEGIN;
INSERT INTO `danxuanti` (`id`, `shitibianhao`, `kecheng`, `timu`, `xuanxiangA`, `xuanxiangB`, `xuanxiangC`, `xuanxiangD`, `daan`, `jiexi`, `addtime`) VALUES (1, '99111', '3', '测试A+B等于几', '4', '3', 'AB', 'BA', 'C', '会尽快', '2025-03-15 12:37:43');
INSERT INTO `danxuanti` (`id`, `shitibianhao`, `kecheng`, `timu`, `xuanxiangA`, `xuanxiangB`, `xuanxiangC`, `xuanxiangD`, `daan`, `jiexi`, `addtime`) VALUES (2, '20250415776454', NULL, 'Java数据类型', 'Demo', 'Ajax', 'varchar', 'Enum', 'D', 'Enum。jdk.1.6有', '2025-04-15 17:04:42');
COMMIT;

-- ----------------------------
-- Table structure for duoxuanti
-- ----------------------------
DROP TABLE IF EXISTS `duoxuanti`;
CREATE TABLE `duoxuanti` (
  `id` int NOT NULL AUTO_INCREMENT,
  `shitibianhao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `kecheng` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `timu` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangA` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangB` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangC` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `xuanxiangD` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `daan` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `jiexi` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `addtime` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of duoxuanti
-- ----------------------------
BEGIN;
INSERT INTO `duoxuanti` (`id`, `shitibianhao`, `kecheng`, `timu`, `xuanxiangA`, `xuanxiangB`, `xuanxiangC`, `xuanxiangD`, `daan`, `jiexi`, `addtime`) VALUES (1, '0013', '3', '下列哪些是水果', '西红柿', '八角', '芒果', '香菜', '香蕉', '西红柿不是水果', '2025-03-15 12:40:14');
INSERT INTO `duoxuanti` (`id`, `shitibianhao`, `kecheng`, `timu`, `xuanxiangA`, `xuanxiangB`, `xuanxiangC`, `xuanxiangD`, `daan`, `jiexi`, `addtime`) VALUES (2, '20250415972842', NULL, '下列属于Java数据关键字', 'Java', 'pro', 'short', 'public', 'CD', '无', '2025-04-15 17:08:19');
COMMIT;

-- ----------------------------
-- Table structure for edithomework
-- ----------------------------
DROP TABLE IF EXISTS `edithomework`;
CREATE TABLE `edithomework` (
  `id` int NOT NULL AUTO_INCREMENT,
  `timu_id` varchar(255) COLLATE utf8mb4_general_ci NOT NULL,
  `homework_id` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `answer` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci,
  `status` enum('正确','错误','未填充') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '未填充',
  `timu_type` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=63 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ----------------------------
-- Records of edithomework
-- ----------------------------
BEGIN;
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (1, '1', '1', 'A', '正确', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (2, '1', '1', 'BD', '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (3, '1', '1', '234', '错误', 'TKT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (4, '1', '1', '32432', '错误', 'PDT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (5, '1', '2', 'C', '正确', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (6, '1', '2', '[A]', '错误', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (7, '1', '2', 'insert', '正确', 'TKT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (8, '1', '2', '1', '错误', 'PDT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (35, '2', '12', NULL, '未填充', 'TKT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (36, '2', '12', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (37, '2', '12', NULL, '未填充', 'PDT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (38, '2', '12', NULL, '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (39, '2', '13', NULL, '未填充', 'TKT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (40, '2', '13', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (41, '2', '13', NULL, '未填充', 'PDT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (42, '2', '13', NULL, '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (43, '1', '14', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (44, '1', '14', NULL, '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (45, '1', '15', NULL, '未填充', 'TKT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (46, '1', '15', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (47, '1', '15', NULL, '未填充', 'PDT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (48, '1', '15', NULL, '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (49, '2', '16', 'delete', '正确', 'TKT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (50, '2', '16', 'D', '正确', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (51, '2', '16', '可以', '错误', 'PDT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (52, '2', '16', '[D]', '错误', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (53, '1', '17', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (54, '1', '17', NULL, '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (55, '1', '18', NULL, '未填充', 'TKT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (56, '1', '18', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (57, '1', '18', NULL, '未填充', 'PDT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (58, '1', '18', NULL, '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (59, '2', '19', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (60, '2', '19', NULL, '未填充', 'DUT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (61, '2', '20', NULL, '未填充', 'DXT');
INSERT INTO `edithomework` (`id`, `timu_id`, `homework_id`, `answer`, `status`, `timu_type`) VALUES (62, '2', '20', NULL, '未填充', 'DUT');
COMMIT;

-- ----------------------------
-- Table structure for file
-- ----------------------------
DROP TABLE IF EXISTS `file`;
CREATE TABLE `file` (
  `id` int NOT NULL AUTO_INCREMENT,
  `originName` varchar(255) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `fileName` varchar(255) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=104 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of file
-- ----------------------------
BEGIN;
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (1, 'bht1.jpg', 'bht1.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (2, 'bht2.jpg', 'bht2.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (3, 'bht3.jpg', 'bht3.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (4, 'bht4.jpg', 'bht4.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (5, 'bht5.jpg', 'bht5.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (6, 'jiaoshi1.jpg', 'jiaoshi1.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (7, 'jiaoshi2.jpg', 'jiaoshi2.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (8, 'jiaoshi3.jpg', 'jiaoshi3.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (9, 'jiaoshi4.jpg', 'jiaoshi4.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (10, 'jiaoshi5.jpg', 'jiaoshi5.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (11, 'jiaoshi6.jpg', 'jiaoshi6.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (12, 'jiaoshi7.jpg', 'jiaoshi7.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (13, 'jiaoshi8.jpg', 'jiaoshi8.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (14, 'jiaoshi9.jpg', 'jiaoshi9.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (15, 'jiaoshi10.jpg', 'jiaoshi10.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (16, 'xuesheng1.jpg', 'xuesheng1.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (17, 'xuesheng2.jpg', 'xuesheng2.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (18, 'xuesheng3.jpg', 'xuesheng3.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (19, 'xuesheng4.jpg', 'xuesheng4.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (20, 'xuesheng5.jpg', 'xuesheng5.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (21, 'xuesheng6.jpg', 'xuesheng6.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (22, 'xuesheng7.jpg', 'xuesheng7.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (23, 'xuesheng8.jpg', 'xuesheng8.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (24, 'xuesheng9.jpg', 'xuesheng9.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (25, 'xuesheng10.jpg', 'xuesheng10.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (26, 'kecheng1.jpg', 'kecheng1.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (27, 'kecheng2.jpg', 'kecheng2.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (28, 'kecheng3.jpg', 'kecheng3.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (29, 'kecheng4.jpg', 'kecheng4.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (30, 'kecheng5.jpg', 'kecheng5.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (31, 'kecheng6.jpg', 'kecheng6.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (32, 'kecheng7.jpg', 'kecheng7.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (33, 'kecheng8.jpg', 'kecheng8.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (34, 'kecheng9.jpg', 'kecheng9.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (35, 'kecheng10.jpg', 'kecheng10.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (36, '123.jpg', '1231715760011466.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (37, '6666.jpg', '66661715760114530.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (38, 'bg - 副本.jpg', 'bg - 副本1715760184419.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (39, 'bg - 副本.jpg', 'bg - 副本1715760216908.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (40, 'OIP-C (5)1714015557657.jpg', 'OIP-C (5)17140155576571724835328785.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (41, 'R-C (3).jpg', 'R-C (3)1724835367009.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (42, 'OIP-C (1).jpg', 'OIP-C (1)1724835373228.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (43, 'OIP-C.jpg', 'OIP-C1724835379821.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (44, 'R-C (3).jpg', 'R-C (3)1724835386900.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (45, 'OIP-C (1).jpg', 'OIP-C (1)1724835430087.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (46, 'R-C (3).jpg', 'R-C (3)1724835434802.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (47, 'OIP-C.jpg', 'OIP-C1724835439969.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (48, 'u=1676065055,2828606542&fm=253&gp=0.jpg', 'u=1676065055,2828606542&fm=253&gp=01724835466211.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (49, 'u=2388638869,4221373505&fm=253&gp=0.jpg', 'u=2388638869,4221373505&fm=253&gp=01724835470545.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (50, 'u=2388638869,4221373505&fm=253&gp=0.jpg', 'u=2388638869,4221373505&fm=253&gp=01724835505188.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (51, '780.jpg', '7801724835553855.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (52, '729a9117d1af984d2c579da2d623b702.jpg', '729a9117d1af984d2c579da2d623b7021724835561353.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (53, '1738.jpg_wh860.jpg', '1738.jpg_wh8601724836664152.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (54, '3194.jpg_wh860.jpg', '3194.jpg_wh8601724836668675.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (55, 'BDD5AA2F69FB8F10E72596AE0CE_BBF6638F_16746.jpg', 'BDD5AA2F69FB8F10E72596AE0CE_BBF6638F_167461724836675253.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (56, 'd17517ec8fa044b299433ad676b0eb22.jpg', 'd17517ec8fa044b299433ad676b0eb221724836684894.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (57, '6313.jpg_wh860.jpg', '6313.jpg_wh8601724836690219.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (58, '微信图片_20250314230250.jpg', '微信图片_202503142302501741966842275.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (59, '微信图片_20241209145143.jpg', '微信图片_202412091451431741966862381.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (60, '微信图片_20241209145143.jpg', '微信图片_202412091451431741966873125.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (61, '微信图片_20250314230250.jpg', '微信图片_202503142302501742004473000.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (62, '微信图片_20241209145143.jpg', '微信图片_202412091451431742004796985.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (63, '78603119c01ddf3983e091030d5e3aa.jpg', '78603119c01ddf3983e091030d5e3aa1743670305073.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (64, '78603119c01ddf3983e091030d5e3aa.jpg', '78603119c01ddf3983e091030d5e3aa1743670319325.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (65, 'ba45f8d6ecb98a6a676d74d5681fd2c.jpg', 'ba45f8d6ecb98a6a676d74d5681fd2c1743670402247.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (66, '78603119c01ddf3983e091030d5e3aa.jpg', '78603119c01ddf3983e091030d5e3aa1743670545417.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (67, '993c12135bc9102f2411a7388ce4051.jpg', '993c12135bc9102f2411a7388ce40511743671049514.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (68, '993c12135bc9102f2411a7388ce4051.jpg', '993c12135bc9102f2411a7388ce40511743671094753.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (69, '993c12135bc9102f2411a7388ce4051.jpg', '993c12135bc9102f2411a7388ce40511743671185370.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (70, '993c12135bc9102f2411a7388ce4051.jpg', '993c12135bc9102f2411a7388ce40511743671272086.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (71, '25chongci1920.jpg', '25chongci19201743740090161.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (72, '2024ykwhk1920.jpg', '2024ykwhk19201743740099140.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (73, '1742457318084.jpg', '17424573180841743740338957.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (74, '1743078056332.jpg', '17430780563321743740344425.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (75, '1743078089615.jpg', '17430780896151743740349417.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (76, '1743078145764.jpg', '17430781457641743740353719.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (77, 'demo1.mp4', 'demo11743754416992.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (78, 'demo1.mp4', 'demo11743754681983.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (79, 'demo1.mp4', 'demo11743754730268.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (80, 'demo1.mp4', 'demo11743754811946.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (81, 'demo2.mp4', 'demo21743755149202.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (82, 'demo1.mp4', 'demo11743755157703.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (83, 'demo2.mp4', 'demo21743755658750.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (84, 'demo1.mp4', 'demo11743839774123.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (85, 'demo1.mp4', 'demo11743839785059.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (86, 'demo1.mp4', 'demo11743839829097.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (87, 'demo1.mp4', 'demo11743840281672.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (88, 'demo2.mp4', 'demo21743842543942.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (89, '1743078145764.jpg', '17430781457641743842675542.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (90, 'demo1.mp4', 'demo11743842693989.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (91, 'demo1.mp4', 'demo11744093845870.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (92, 'demo2.mp4', 'demo21744099272605.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (93, 'demo2.mp4', 'demo21744099368985.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (94, 'demo1.mp4', 'demo11744099462030.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (95, 'jyjjs-720260.jpg', 'jyjjs-7202601744707172239.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (96, 'demo1.mp4', 'demo11744707200140.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (97, 'e50e6caba27d3332a7d05804dad1cf5.jpg', 'e50e6caba27d3332a7d05804dad1cf51744954843557.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (98, 'yydh.jpg', 'yydh1744959028740.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (99, 'yydh.jpg', 'yydh1744961607447.jpg');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (100, 'demo1.mp4', 'demo11744961647840.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (101, 'Screen-2025-05-08-163202.mp4', 'Screen-2025-05-08-1632021746712014438.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (102, 'Screen-2025-05-08-163202.mp4', 'Screen-2025-05-08-1632021746712443902.mp4');
INSERT INTO `file` (`id`, `originName`, `fileName`) VALUES (103, '1', '1');
COMMIT;

-- ----------------------------
-- Table structure for guanliyuan
-- ----------------------------
DROP TABLE IF EXISTS `guanliyuan`;
CREATE TABLE `guanliyuan` (
  `id` int NOT NULL AUTO_INCREMENT,
  `yonghuming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `mima` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `status` varchar(10) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT '0',
  `level` varchar(10) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT '管理员',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of guanliyuan
-- ----------------------------
BEGIN;
INSERT INTO `guanliyuan` (`id`, `yonghuming`, `mima`, `status`, `level`, `addtime`) VALUES (1, 'admin', '21232f297a57a5a743894a0e4a801fc3', '0', '管理员', '2025-02-15 15:20:01');
COMMIT;

-- ----------------------------
-- Table structure for homework
-- ----------------------------
DROP TABLE IF EXISTS `homework`;
CREATE TABLE `homework` (
  `id` int NOT NULL AUTO_INCREMENT,
  `kecheng_id` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `zhangjie_id` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `shijuan_id` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `user_id` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `status` enum('未提交','已提交') COLLATE utf8mb4_general_ci NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ----------------------------
-- Records of homework
-- ----------------------------
BEGIN;
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (1, '4', '8', '4', '11', '2025-04-10 00:00:00', '已提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (2, '4', '9', '3', '11', '2025-04-10 00:00:00', '已提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (12, '5', '11', '5', '11', '2025-04-15 17:45:16', '未提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (13, '5', '11', '5', '12', '2025-04-18 13:21:45', '未提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (14, '4', '8', '1', '12', '2025-04-18 13:28:09', '未提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (15, '4', '9', '3', '12', '2025-04-18 13:28:09', '未提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (16, '5', '11', '5', '14', '2025-04-18 13:48:22', '已提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (17, '4', '8', '1', '14', '2025-04-18 14:00:14', '未提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (18, '4', '9', '3', '14', '2025-04-18 14:00:14', '未提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (19, '6', '12', '6', '11', '2025-04-18 18:41:04', '未提交');
INSERT INTO `homework` (`id`, `kecheng_id`, `zhangjie_id`, `shijuan_id`, `user_id`, `create_time`, `status`) VALUES (20, '6', '12', '6', '14', '2025-04-18 18:49:07', '未提交');
COMMIT;

-- ----------------------------
-- Table structure for jiaoshi
-- ----------------------------
DROP TABLE IF EXISTS `jiaoshi`;
CREATE TABLE `jiaoshi` (
  `id` int NOT NULL AUTO_INCREMENT,
  `jiaoshigonghao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `mima` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshixingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xingbie` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshishenfenzheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshidianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiguan` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `zhaopian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `level` varchar(10) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT '教师',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of jiaoshi
-- ----------------------------
BEGIN;
INSERT INTO `jiaoshi` (`id`, `jiaoshigonghao`, `mima`, `jiaoshixingming`, `xingbie`, `jiaoshishenfenzheng`, `jiaoshidianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (7, '008', 'dc5c7986daef50c1e02ab09b442ee34f', '梅西', '0', '330327198805060222', '18956482221', '安徽', '/files/download/50', '无', '教师', '2025-02-15 15:20:01');
INSERT INTO `jiaoshi` (`id`, `jiaoshigonghao`, `mima`, `jiaoshixingming`, `xingbie`, `jiaoshishenfenzheng`, `jiaoshidianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (8, '012', 'dc5c7986daef50c1e02ab09b442ee34f', '连小云', '1', '330327198805060222', '13052154877', '山西', '/files/download/48', '无', '教师', '2025-02-15 15:20:01');
INSERT INTO `jiaoshi` (`id`, `jiaoshigonghao`, `mima`, `jiaoshixingming`, `xingbie`, `jiaoshishenfenzheng`, `jiaoshidianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (9, '017', 'dc5c7986daef50c1e02ab09b442ee34f', '姚明', '1', '330327198501020300', '13544655202', '云南', '/files/download/47', 'ok', '教师', '2025-02-15 15:20:01');
INSERT INTO `jiaoshi` (`id`, `jiaoshigonghao`, `mima`, `jiaoshixingming`, `xingbie`, `jiaoshishenfenzheng`, `jiaoshidianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (10, '031', 'dc5c7986daef50c1e02ab09b442ee34f', '杨颖', '0', '330327198708070789', '17706641413', '湖南', '/files/download/46', '暂无', '教师', '2025-02-15 15:20:01');
INSERT INTO `jiaoshi` (`id`, `jiaoshigonghao`, `mima`, `jiaoshixingming`, `xingbie`, `jiaoshishenfenzheng`, `jiaoshidianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (11, '001', 'dc5c7986daef50c1e02ab09b442ee34f', '林书豪', '1', '330327199504059511', '13623256544', '天津', '/files/download/45', '', '教师', '2025-02-15 15:20:01');
COMMIT;

-- ----------------------------
-- Table structure for jiaoshileixing
-- ----------------------------
DROP TABLE IF EXISTS `jiaoshileixing`;
CREATE TABLE `jiaoshileixing` (
  `id` int NOT NULL AUTO_INCREMENT,
  `leixing` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of jiaoshileixing
-- ----------------------------
BEGIN;
INSERT INTO `jiaoshileixing` (`id`, `leixing`, `beizhu`, `addtime`) VALUES (9, '音乐室', '暂无', '2025-02-15 15:20:01');
INSERT INTO `jiaoshileixing` (`id`, `leixing`, `beizhu`, `addtime`) VALUES (10, '美术室', '无', '2025-02-15 15:20:01');
INSERT INTO `jiaoshileixing` (`id`, `leixing`, `beizhu`, `addtime`) VALUES (11, '多媒体教室', '无', '2025-02-15 15:20:01');
COMMIT;

-- ----------------------------
-- Table structure for jiaoshixinxi
-- ----------------------------
DROP TABLE IF EXISTS `jiaoshixinxi`;
CREATE TABLE `jiaoshixinxi` (
  `id` int NOT NULL AUTO_INCREMENT,
  `jiaoshibianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshimingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `leixing` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `didian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of jiaoshixinxi
-- ----------------------------
BEGIN;
INSERT INTO `jiaoshixinxi` (`id`, `jiaoshibianhao`, `jiaoshimingcheng`, `leixing`, `didian`, `beizhu`, `addtime`) VALUES (2, '202405151176', '教室1', '多媒体教室', '21213', NULL, '2025-02-15 15:26:58');
INSERT INTO `jiaoshixinxi` (`id`, `jiaoshibianhao`, `jiaoshimingcheng`, `leixing`, `didian`, `beizhu`, `addtime`) VALUES (3, '202405154928', '教室2', '美术室', '123123', NULL, '2025-02-15 15:27:07');
COMMIT;

-- ----------------------------
-- Table structure for kebiao
-- ----------------------------
DROP TABLE IF EXISTS `kebiao`;
CREATE TABLE `kebiao` (
  `id` int NOT NULL AUTO_INCREMENT,
  `kebiaobianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengbianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengmingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshigonghao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshixingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshidianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshibianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshimingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `leixing` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `didian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `shangkeshijian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of kebiao
-- ----------------------------
BEGIN;
INSERT INTO `kebiao` (`id`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `jiaoshibianhao`, `jiaoshimingcheng`, `leixing`, `didian`, `shangkeshijian`, `beizhu`, `addtime`) VALUES (2, '202405159350', '202405157469', '12312', '001', '林书豪', '13623256544', '202405154928', '教室2', '美术室', '123123', '2025-02-15 12:00:00.0', NULL, '2025-02-15 15:28:31');
INSERT INTO `kebiao` (`id`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `jiaoshibianhao`, `jiaoshimingcheng`, `leixing`, `didian`, `shangkeshijian`, `beizhu`, `addtime`) VALUES (4, '20240828598', '202405156651', '123', '001', '林书豪', '13623256544', '202405151176', '教室1', '多媒体教室', '21213', '2024-08-36 02:00:00.0', '准时上课', '2025-02-15 17:24:41');
INSERT INTO `kebiao` (`id`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `jiaoshibianhao`, `jiaoshimingcheng`, `leixing`, `didian`, `shangkeshijian`, `beizhu`, `addtime`) VALUES (6, '202503152319', '202405156651', '123', '001', '林书豪', '13623256544', '202405151176', '教室1', '多媒体教室', '21213', '2024-08-30 02:00:00.0', NULL, '2025-03-15 10:39:34');
COMMIT;

-- ----------------------------
-- Table structure for kecheng
-- ----------------------------
DROP TABLE IF EXISTS `kecheng`;
CREATE TABLE `kecheng` (
  `id` int NOT NULL AUTO_INCREMENT,
  `kechengbianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `leixing` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengmingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `tupian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `miaoshu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kebaorenshu` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshigonghao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshixingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshidianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `issh` varchar(10) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT '0',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of kecheng
-- ----------------------------
BEGIN;
INSERT INTO `kecheng` (`id`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `tupian`, `miaoshu`, `kebaorenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `issh`, `addtime`) VALUES (2, '202405157469', '线上课程', '课程1', '/files/download/52', '12312', '1', '001', '林书豪', '13623256544', NULL, '1', '2025-02-15 15:27:41');
INSERT INTO `kecheng` (`id`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `tupian`, `miaoshu`, `kebaorenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `issh`, `addtime`) VALUES (3, '202405156651', '线上课程', '课程2', '/files/download/51', '123', '0', '001', '林书豪', '13623256544', NULL, '1', '2025-02-15 15:30:39');
INSERT INTO `kecheng` (`id`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `tupian`, `miaoshu`, `kebaorenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `issh`, `addtime`) VALUES (4, '2025040553018', NULL, '初中数学题', '/files/download/89', '测试', NULL, NULL, NULL, NULL, '2222', '1', '2025-04-05 16:45:01');
INSERT INTO `kecheng` (`id`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `tupian`, `miaoshu`, `kebaorenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `issh`, `addtime`) VALUES (5, '2025041560718', NULL, '重生之我在汉堡王搓Java', '/files/download/95', '在校教育', NULL, '系统-admin', '系统-admin', '系统-admin', '测试', '1', '2025-04-15 16:53:26');
INSERT INTO `kecheng` (`id`, `kechengbianhao`, `leixing`, `kechengmingcheng`, `tupian`, `miaoshu`, `kebaorenshu`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `beizhu`, `issh`, `addtime`) VALUES (6, '2025041814587', NULL, '师大化学课', '/files/download/99', 'sm', NULL, '系统-admin', '系统-admin', '系统-admin', '测试', '1', '2025-04-18 15:34:15');
COMMIT;

-- ----------------------------
-- Table structure for liuyanban
-- ----------------------------
DROP TABLE IF EXISTS `liuyanban`;
CREATE TABLE `liuyanban` (
  `id` int NOT NULL AUTO_INCREMENT,
  `yonghuming` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `cheng` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `touxiang` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `biaoti` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `neirong` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `huifu` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '0',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `parent` int DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of liuyanban
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for panduanti
-- ----------------------------
DROP TABLE IF EXISTS `panduanti`;
CREATE TABLE `panduanti` (
  `id` int NOT NULL AUTO_INCREMENT,
  `shitibianhao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `kecheng` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `timu` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `daan` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `jiexi` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `addtime` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of panduanti
-- ----------------------------
BEGIN;
INSERT INTO `panduanti` (`id`, `shitibianhao`, `kecheng`, `timu`, `daan`, `jiexi`, `addtime`) VALUES (1, '0999', '3', '水果是不是香蕉', '否', NULL, '2025-03-15 12:44:19');
INSERT INTO `panduanti` (`id`, `shitibianhao`, `kecheng`, `timu`, `daan`, `jiexi`, `addtime`) VALUES (2, '2025041554843', NULL, 'Demo.clazz是否可以编辑', '否', NULL, '2025-04-15 17:14:58');
COMMIT;

-- ----------------------------
-- Table structure for pinglun
-- ----------------------------
DROP TABLE IF EXISTS `pinglun`;
CREATE TABLE `pinglun` (
  `id` int NOT NULL AUTO_INCREMENT,
  `pinglunneirong` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `pingfen` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `biao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `pinglunren` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `shujuid` varchar(255) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of pinglun
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for qiandaoqiantui
-- ----------------------------
DROP TABLE IF EXISTS `qiandaoqiantui`;
CREATE TABLE `qiandaoqiantui` (
  `id` int NOT NULL AUTO_INCREMENT,
  `bianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kebiaobianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengbianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengmingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshibianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshimingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshigonghao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshixingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `qiandaoshijian` datetime DEFAULT NULL,
  `qiantuishijian` datetime DEFAULT NULL,
  `yonghuming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xueshengxingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of qiandaoqiantui
-- ----------------------------
BEGIN;
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (2, '202405157651', '202405159350', '202405157469', '12312', '202405154928', '教室2', '001', '林书豪', '2024-08-27 12:00:00', '2025-02-15 12:00:00', '001', '王柏弘', '1', '2025-02-15 15:37:26');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (4, '202405155003', '202405158664', '202405157469', '12312', '202405154928', '教室2', '001', '林书豪', '2024-08-27 12:00:00', '2025-02-15 12:02:00', '001', '王柏弘', '1', '2025-02-15 16:03:44');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (5, '202503151176', '202408287288', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', NULL, NULL, 'xiaoyi', '柴歌', NULL, '2025-03-15 10:26:06');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (6, '202503157138', '202408287288', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', NULL, NULL, 'xiaoyi', '柴歌', NULL, '2025-03-15 10:27:29');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (7, '202503154681', '202408287288', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', NULL, NULL, 'xiaoyi', '柴歌', NULL, '2025-03-15 10:33:00');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (8, '202503155396', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 01:45:51', NULL, 'xiaoyi', '柴歌', NULL, '2025-03-15 13:45:52');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (9, '202503154274', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 01:46:07', NULL, 'xiaoyi', '柴歌', NULL, '2025-03-15 13:46:08');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (10, '202503154281', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 01:54:19', NULL, 'xiaoyi', '柴歌', NULL, '2025-03-15 13:54:20');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (11, '202503152683', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 02:32:29', '2025-03-15 02:32:46', 'xiaoyi', '柴歌', NULL, '2025-03-15 14:32:33');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (12, '202503158908', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 03:32:52', '2025-03-15 03:33:05', 'xiaoyi', '柴歌', NULL, '2025-03-15 15:32:53');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (13, '202503157337', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 04:16:52', '2025-03-15 04:17:07', 'xiaoyi', '柴歌', NULL, '2025-03-15 16:16:53');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (14, '202503154728', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 04:27:00', '2025-03-15 04:27:13', 'xiaoyi', '柴歌', NULL, '2025-03-15 16:27:03');
INSERT INTO `qiandaoqiantui` (`id`, `bianhao`, `kebiaobianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshibianhao`, `jiaoshimingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `qiandaoshijian`, `qiantuishijian`, `yonghuming`, `xueshengxingming`, `beizhu`, `addtime`) VALUES (15, '202503154757', '202503152319', '202405156651', '123', '202405151176', '教室1', '001', '林书豪', '2025-03-15 04:51:57', '2025-03-15 04:52:09', 'xiaoyi', '柴歌', NULL, '2025-03-15 16:51:58');
COMMIT;

-- ----------------------------
-- Table structure for question
-- ----------------------------
DROP TABLE IF EXISTS `question`;
CREATE TABLE `question` (
  `ID` bigint NOT NULL AUTO_INCREMENT,
  `shijuan_id` bigint DEFAULT NULL COMMENT '试卷 ID',
  `timu_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '题目ID',
  `timu_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '题目类型',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ----------------------------
-- Records of question
-- ----------------------------
BEGIN;
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (4, 4, '1', 'DXT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (7, 3, '1', 'TKT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (8, 3, '1', 'DXT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (9, 3, '1', 'PDT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (10, 3, '1', 'DUT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (11, 5, '2', 'TKT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (12, 5, '2', 'DXT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (13, 5, '2', 'PDT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (14, 5, '2', 'DUT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (15, 6, '2', 'DXT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (16, 6, '2', 'DUT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (17, 7, '2', 'DXT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (20, 1, '1', 'DXT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (21, 1, '1', 'DUT');
INSERT INTO `question` (`ID`, `shijuan_id`, `timu_id`, `timu_type`) VALUES (22, 8, '2', 'DUT');
COMMIT;

-- ----------------------------
-- Table structure for shijuan
-- ----------------------------
DROP TABLE IF EXISTS `shijuan`;
CREATE TABLE `shijuan` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `shijuanbianhao` varchar(20) COLLATE utf8mb4_general_ci NOT NULL COMMENT '试卷编号',
  `kecheng` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `zhangjie` bigint NOT NULL COMMENT '章节 ID',
  `shijuanmingcheng` varchar(100) COLLATE utf8mb4_general_ci NOT NULL COMMENT '试卷名称',
  `faburen` varchar(50) COLLATE utf8mb4_general_ci NOT NULL COMMENT '发布人',
  `created_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ----------------------------
-- Records of shijuan
-- ----------------------------
BEGIN;
INSERT INTO `shijuan` (`id`, `shijuanbianhao`, `kecheng`, `zhangjie`, `shijuanmingcheng`, `faburen`, `created_time`, `updated_time`, `create_by`) VALUES (1, '2025040657229', '202405156651', 8, '212', '系统-admin', '2025-04-06 16:16:18', '2025-04-19 08:54:33', 'admin');
INSERT INTO `shijuan` (`id`, `shijuanbianhao`, `kecheng`, `zhangjie`, `shijuanmingcheng`, `faburen`, `created_time`, `updated_time`, `create_by`) VALUES (3, '2025040621388', '202405156651', 9, '3435', '系统-admin', '2025-04-06 16:49:38', '2025-04-19 08:54:33', 'admin');
INSERT INTO `shijuan` (`id`, `shijuanbianhao`, `kecheng`, `zhangjie`, `shijuanmingcheng`, `faburen`, `created_time`, `updated_time`, `create_by`) VALUES (4, '2025040830808', '2025040553018', 5, '计算机应用题', '系统-admin', '2025-04-08 14:11:10', '2025-04-19 08:54:33', 'admin');
INSERT INTO `shijuan` (`id`, `shijuanbianhao`, `kecheng`, `zhangjie`, `shijuanmingcheng`, `faburen`, `created_time`, `updated_time`, `create_by`) VALUES (5, '2025041532657', '2025041560718', 11, 'Java开发基础第一章试题', '系统-admin', '2025-04-15 17:15:57', '2025-04-19 08:54:33', 'admin');
INSERT INTO `shijuan` (`id`, `shijuanbianhao`, `kecheng`, `zhangjie`, `shijuanmingcheng`, `faburen`, `created_time`, `updated_time`, `create_by`) VALUES (6, '2025041875309', '2025041814587', 12, '化学第一章作业', '系统-admin', '2025-04-18 15:35:37', '2025-04-19 08:54:33', 'admin');
INSERT INTO `shijuan` (`id`, `shijuanbianhao`, `kecheng`, `zhangjie`, `shijuanmingcheng`, `faburen`, `created_time`, `updated_time`, `create_by`) VALUES (7, '202504198593', '2025041814587', 12, '3243243242', '系统-admin', '2025-04-19 08:26:12', '2025-04-19 08:54:29', 'admin');
INSERT INTO `shijuan` (`id`, `shijuanbianhao`, `kecheng`, `zhangjie`, `shijuanmingcheng`, `faburen`, `created_time`, `updated_time`, `create_by`) VALUES (8, '202504197954', '2025041560718', 11, 'demo1221', '林书豪', '2025-04-19 08:56:15', '2025-04-19 08:56:15', '001');
COMMIT;

-- ----------------------------
-- Table structure for tiankongti
-- ----------------------------
DROP TABLE IF EXISTS `tiankongti`;
CREATE TABLE `tiankongti` (
  `id` int NOT NULL AUTO_INCREMENT,
  `shitibianhao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `kecheng` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `timu` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `daan` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `jiexi` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,
  `addtime` datetime DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of tiankongti
-- ----------------------------
BEGIN;
INSERT INTO `tiankongti` (`id`, `shitibianhao`, `kecheng`, `timu`, `daan`, `jiexi`, `addtime`) VALUES (1, '0342', '3', 'sql语句增加的是什么', 'insert', NULL, '2025-03-15 12:43:13');
INSERT INTO `tiankongti` (`id`, `shitibianhao`, `kecheng`, `timu`, `daan`, `jiexi`, `addtime`) VALUES (2, '20250415212122', NULL, 'MySQL删除命令是？', 'delete', 'w', '2025-04-15 17:11:22');
COMMIT;

-- ----------------------------
-- Table structure for xinwentongzhi
-- ----------------------------
DROP TABLE IF EXISTS `xinwentongzhi`;
CREATE TABLE `xinwentongzhi` (
  `id` int NOT NULL AUTO_INCREMENT,
  `biaoti` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `leibie` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `neirong` longtext CHARACTER SET gb2312 COLLATE gb2312_chinese_ci,
  `dianjilv` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `dianzan_d` int DEFAULT '0',
  `dianzan_c` int DEFAULT '0',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=46 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of xinwentongzhi
-- ----------------------------
BEGIN;
INSERT INTO `xinwentongzhi` (`id`, `biaoti`, `leibie`, `neirong`, `dianjilv`, `dianzan_d`, `dianzan_c`, `addtime`) VALUES (40, '学习帮助', '学习指导', '<p>帮助学生更好地学习</p>', '80', 0, 0, '2025-02-15 15:20:01');
INSERT INTO `xinwentongzhi` (`id`, `biaoti`, `leibie`, `neirong`, `dianjilv`, `dianzan_d`, `dianzan_c`, `addtime`) VALUES (41, '系统公告', '系统公告', '<p style=\"text-align: center;\">系统公告</p>', '87', 0, 0, '2025-02-15 15:20:01');
INSERT INTO `xinwentongzhi` (`id`, `biaoti`, `leibie`, `neirong`, `dianjilv`, `dianzan_d`, `dianzan_c`, `addtime`) VALUES (42, '报名需知', '报名需知', '<p style=\"text-align: center;\">报名需知</p>', '98', 0, 0, '2025-02-15 15:20:01');
INSERT INTO `xinwentongzhi` (`id`, `biaoti`, `leibie`, `neirong`, `dianjilv`, `dianzan_d`, `dianzan_c`, `addtime`) VALUES (43, '练习指导', '学习指导', NULL, '0', 0, 0, '2025-04-18 14:35:19');
COMMIT;

-- ----------------------------
-- Table structure for xuesheng
-- ----------------------------
DROP TABLE IF EXISTS `xuesheng`;
CREATE TABLE `xuesheng` (
  `id` int NOT NULL AUTO_INCREMENT,
  `yonghuming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `mima` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xueshengxingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xingbie` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xueshengshenfenzheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `xueshengdianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiguan` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `zhaopian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `level` varchar(10) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT '学生',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of xuesheng
-- ----------------------------
BEGIN;
INSERT INTO `xuesheng` (`id`, `yonghuming`, `mima`, `xueshengxingming`, `xingbie`, `xueshengshenfenzheng`, `xueshengdianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (11, '001', 'dc5c7986daef50c1e02ab09b442ee34f', 'dd王柏弘', '女', '142633199006063010', '13748589658', '黑龙江省', '/files/download/70', 'abc', '学生', '2025-02-15 15:20:01');
INSERT INTO `xuesheng` (`id`, `yonghuming`, `mima`, `xueshengxingming`, `xingbie`, `xueshengshenfenzheng`, `xueshengdianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (12, 'xiaoyi', '12665bdf05d55516db7088eee8acc96e', '柴歌', '男', '142623200305233048', '13233125473', '襄汾市', '/files/download/61', NULL, '学生', '2025-03-14 23:17:11');
INSERT INTO `xuesheng` (`id`, `yonghuming`, `mima`, `xueshengxingming`, `xingbie`, `xueshengshenfenzheng`, `xueshengdianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (13, 'yanhc1', 'ec15d2dac5e75106077894975030823c', '颜韩', '男', NULL, '17377392911', NULL, NULL, NULL, '学生', '2025-03-15 11:07:16');
INSERT INTO `xuesheng` (`id`, `yonghuming`, `mima`, `xueshengxingming`, `xingbie`, `xueshengshenfenzheng`, `xueshengdianhua`, `jiguan`, `zhaopian`, `beizhu`, `level`, `addtime`) VALUES (14, 'chy123', 'ca688386dc8c92725fc9be9ef2497141', 'coffer', '女', NULL, '13233125473', '山西省', '', '', '学生', '2025-04-18 13:38:52');
COMMIT;

-- ----------------------------
-- Table structure for yuyuejiaoshi
-- ----------------------------
DROP TABLE IF EXISTS `yuyuejiaoshi`;
CREATE TABLE `yuyuejiaoshi` (
  `id` int NOT NULL AUTO_INCREMENT,
  `yuyuebianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengbianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `kechengmingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshigonghao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshixingming` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshidianhua` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshibianhao` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `leixing` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `jiaoshimingcheng` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `didian` varchar(50) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `shangkeshijian` datetime DEFAULT NULL,
  `beizhu` varchar(500) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `issh` varchar(10) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT '待审核',
  `shhf` varchar(200) CHARACTER SET gb2312 COLLATE gb2312_chinese_ci DEFAULT NULL,
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=gb2312 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of yuyuejiaoshi
-- ----------------------------
BEGIN;
INSERT INTO `yuyuejiaoshi` (`id`, `yuyuebianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `jiaoshibianhao`, `leixing`, `jiaoshimingcheng`, `didian`, `shangkeshijian`, `beizhu`, `issh`, `shhf`, `addtime`) VALUES (2, '202405159967', '202405157469', '12312', '001', '林书豪', '13623256544', '202405154928', '美术室', '教室2', '123123', '2024-08-22 12:00:00', NULL, '已通过', '123123', '2025-02-15 15:27:50');
INSERT INTO `yuyuejiaoshi` (`id`, `yuyuebianhao`, `kechengbianhao`, `kechengmingcheng`, `jiaoshigonghao`, `jiaoshixingming`, `jiaoshidianhua`, `jiaoshibianhao`, `leixing`, `jiaoshimingcheng`, `didian`, `shangkeshijian`, `beizhu`, `issh`, `shhf`, `addtime`) VALUES (3, '202405155757', '202405156651', '123', '001', '林书豪', '13623256544', '202405151176', '多媒体教室', '教室1', '21213', '2024-08-30 02:00:00', NULL, '待审核', NULL, '2025-02-15 16:02:37');
COMMIT;

-- ----------------------------
-- Table structure for zhangjie
-- ----------------------------
DROP TABLE IF EXISTS `zhangjie`;
CREATE TABLE `zhangjie` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) COLLATE utf8mb4_general_ci NOT NULL COMMENT '章节名称',
  `description` text COLLATE utf8mb4_general_ci COMMENT '章节描述',
  `kechengbianhao` varchar(50) COLLATE utf8mb4_general_ci NOT NULL COMMENT '课程编号',
  `videoUrl` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '视频链接',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ----------------------------
-- Records of zhangjie
-- ----------------------------
BEGIN;
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (2, '章节2', '这是章节2的描述', 'KC001', 'http://localhost:8888/files/download/82');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (3, '1', '32', '23432', 'http://localhost:8888/files/download/81');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (4, 'ewr', 'ewrew', 'q13232', 'http://localhost:8888/files/download/83');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (5, '第一章', '11', '202405156651', '/files/download/87');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (6, '第二章', '222', '202405156651', '/files/download/86');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (7, '测试一章', '111', '202405157469', 'http://localhost:8888/files/download/88');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (8, '模拟测试第一章', '111', '2025040553018', 'http://localhost:8888/files/download/93');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (9, '模拟测试第二章', '模拟测试第二章', '2025040553018', 'http://localhost:8888/files/download/91');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (10, '测试章节第三章', '11', '2025040553018', 'http://localhost:8888/files/download/94');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (11, 'Java第一章', '3233', '2025041560718', 'http://localhost:8888/files/download/96');
INSERT INTO `zhangjie` (`id`, `name`, `description`, `kechengbianhao`, `videoUrl`) VALUES (12, '化学第一章', '测试', '2025041814587', 'http://localhost:8888/files/download/100');
COMMIT;

-- ----------------------------
-- Table structure for zjkcbind
-- ----------------------------
DROP TABLE IF EXISTS `zjkcbind`;
CREATE TABLE `zjkcbind` (
  `id` int NOT NULL AUTO_INCREMENT,
  `kcId` int DEFAULT NULL,
  `zjId` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ----------------------------
-- Records of zjkcbind
-- ----------------------------
BEGIN;
INSERT INTO `zjkcbind` (`id`, `kcId`, `zjId`) VALUES (3, 3, 5);
INSERT INTO `zjkcbind` (`id`, `kcId`, `zjId`) VALUES (4, 3, 6);
INSERT INTO `zjkcbind` (`id`, `kcId`, `zjId`) VALUES (5, 2, 7);
INSERT INTO `zjkcbind` (`id`, `kcId`, `zjId`) VALUES (7, 4, 8);
INSERT INTO `zjkcbind` (`id`, `kcId`, `zjId`) VALUES (8, 4, 9);
INSERT INTO `zjkcbind` (`id`, `kcId`, `zjId`) VALUES (9, 5, 11);
INSERT INTO `zjkcbind` (`id`, `kcId`, `zjId`) VALUES (10, 6, 12);
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
