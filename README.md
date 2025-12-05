# 🎓 在线教育系统

> 一个功能完善的Spring Boot在线教育平台，支持课程管理、教师管理、学生管理、作业批改、成绩统计等完整教学流程

开发不易给个关注给条路

![输入图片说明](qrcode_for_gh_861ecb234cd0_430.jpg)


![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.6-green)
![MyBatis Plus](https://img.shields.io/badge/MyBatis%20Plus-3.2.0-blue)
![MySQL](https://img.shields.io/badge/MySQL-5.7-orange)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 📋 项目简介

本项目是一个基于Spring Boot框架开发的在线教育管理系统，提供完整的教学管理功能，包括课程管理、教师管理、学生管理、作业批改、成绩统计等。系统采用前后端分离架构，界面美观，操作便捷。

### 🌐 项目地址

- **后台管理系统**: https://gitee.com/yanhuaichuan/ysyqd.git
- **前台学生端**: https://gitee.com/yanhuaichuan/qianduan-qiantai.git

## ✨ 系统功能

### 🏫 核心功能模块

| 模块名称 | 功能描述 |
|---------|---------|
| **用户管理** | 管理员、教师、学生三级权限管理 |
| **课程管理** | 课程发布、课程分类、课程信息维护 |
| **教师管理** | 教师信息管理、教学安排、课程分配 |
| **学生管理** | 学生信息管理、课程报名、学习进度 |
| **作业管理** | 作业发布、提交、批改、成绩统计 |
| **成绩管理** | 成绩录入、查询、统计分析 |
| **课表管理** | 课程安排、教室分配、时间调度 |
| **考勤管理** | 学生签到、请假、考勤统计 |
| **留言板** | 师生互动、问题咨询、反馈收集 |
| **通知公告** | 系统通知、课程公告、重要信息发布 |

### 📊 数据库表结构

系统包含以下主要数据表：
- `guanliyuan` - 管理员表
- `jiaoshi` - 教师表  
- `xuesheng` - 学生表
- `kecheng` - 课程表
- `kebiao` - 课表表
- `baomingkecheng` - 课程报名表
- `buzhizuoye` - 作业表
- `chengji` - 成绩表
- `qiandaoqiantui` - 考勤表
- `liuyanban` - 留言板表
- `xinwentongzhi` - 通知公告表

## 🛠️ 技术栈

### 后端技术
- **框架**: Spring Boot 2.6.6
- **ORM**: MyBatis Plus 3.2.0
- **数据库**: MySQL 5.7
- **安全**: JWT Token认证
- **工具库**: Hutool、FastJSON
- **文件处理**: Apache POI
- **图片处理**: Thumbnailator

### 前端技术
- **框架**: Vue.js
- **UI组件**: Element UI
- **构建工具**: Webpack
- **HTTP客户端**: Axios

### 开发工具
- **IDE**: IntelliJ IDEA
- **项目管理**: Maven
- **数据库工具**: Navicat
- **版本控制**: Git

## 🚀 快速开始

### 环境要求

- JDK 1.8+
- MySQL 5.7+
- Maven 3.6+
- Node.js 14+ (前端)

### 📥 项目下载

```bash
# 克隆后端项目
git clone https://gitee.com/yanhuaichuan/ysyqd.git backend

# 克隆前端项目
git clone https://gitee.com/yanhuaichuan/qianduan-qiantai.git frontend
```

### 🗄️ 数据库配置

1. 创建数据库
```sql
CREATE DATABASE zaixianjiaoyu CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 导入数据库脚本
```bash
mysql -u root -p zaixianjiaoyu < database/zaixianjiaoyu.sql
```

3. 修改数据库配置
编辑 `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/zaixianjiaoyu?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8
    username: root
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 🔧 后端启动

1. 编译项目
```bash
cd backend
mvn clean compile
```

2. 运行项目
```bash
mvn spring-boot:run
```

或者直接在IDE中运行 `OnlineStudyApplication.java`

3. 访问后端API
```
http://localhost:8080
```

### 🎨 前端启动

1. 安装依赖
```bash
cd frontend
npm install
```

2. 启动开发服务器
```bash
npm run serve
```

3. 访问前端界面
```
http://localhost:8081
```

## 📖 使用说明

### 管理员登录
- **用户名**: admin
- **密码**: admin
- **权限**: 系统管理、用户管理、课程管理、数据统计

### 教师功能
- 课程管理：发布课程、设置课程信息
- 学生管理：查看学生信息、管理班级
- 作业管理：发布作业、批改作业
- 成绩管理：录入成绩、统计分析
- 考勤管理：查看学生考勤情况

### 学生功能
- 课程选择：浏览课程、报名学习
- 学习中心：查看课程资料、提交作业
- 成绩查询：查看个人成绩、学习进度
- 个人信息：修改个人信息、查看通知

## 🔧 项目结构

```
houduan/
├── src/main/java/com/example/
│   ├── controller/          # 控制器层
│   ├── service/            # 服务层
│   ├── dao/                # 数据访问层
│   ├── entity/             # 实体类
│   ├── common/             # 通用组件
│   ├── utils/              # 工具类
│   └── exception/          # 异常处理
├── src/main/resources/     # 资源文件
│   ├── application.yml     # 配置文件
│   └── static/             # 静态资源
├── database/               # 数据库脚本
└── pom.xml                # Maven配置
```

## 🎯 API接口文档

### 用户认证接口
- `POST /api/login` - 用户登录
- `POST /api/logout` - 用户登出
- `GET /api/user/info` - 获取用户信息

### 课程管理接口
- `GET /api/courses` - 获取课程列表
- `POST /api/courses` - 创建课程
- `PUT /api/courses/{id}` - 更新课程
- `DELETE /api/courses/{id}` - 删除课程

### 学生管理接口
- `GET /api/students` - 获取学生列表
- `POST /api/students` - 添加学生
- `PUT /api/students/{id}` - 更新学生信息

### 作业管理接口
- `GET /api/homeworks` - 获取作业列表
- `POST /api/homeworks` - 发布作业
- `PUT /api/homeworks/{id}` - 批改作业

## 🐛 常见问题

### Q: 数据库连接失败
**A**: 检查MySQL服务是否启动，数据库配置是否正确

### Q: 端口被占用
**A**: 修改 `application.yml` 中的 `server.port` 配置

### Q: 前端无法连接后端
**A**: 检查后端服务是否正常启动，跨域配置是否正确

### Q: 文件上传失败
**A**: 检查文件存储路径权限，文件大小限制配置

## 🤝 贡献指南

1. Fork 本项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 📞 联系方式

- **作者**: 项目开发团队
- **邮箱**: contact@example.com
- **项目地址**: [Gitee](https://gitee.com/yanhuaichuan/ysyqd)

## 🙏 致谢

感谢所有为本项目做出贡献的开发者！

---

⭐ 如果这个项目对你有帮助，请给个Star支持一下！