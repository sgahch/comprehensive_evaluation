# 综合测评管理系统 - 后端

## 项目简介
综合测评管理系统后端是基于Spring Boot构建的RESTful API服务，提供学生综合测评相关的核心业务逻辑和数据管理功能。

## 技术栈
- **框架**: Spring Boot 3.1.0
- **开发语言**: Java 17
- **ORM框架**: MyBatis-Plus 3.5.3.2
- **数据访问**: Spring Data JPA
- **安全认证**: Spring Security + JWT
- **数据库**: MySQL
- **缓存**: Redis
- **文档**: SpringDoc OpenAPI (Swagger 3.0)
- **工具库**: Hutool 5.8.22
- **Excel处理**: Apache POI 5.2.3
- **构建工具**: Maven

## 项目结构
```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/university/evaluation/  # Java源代码目录
│   │   └── resources/                        # 资源文件目录
│   └── test/                                 # 测试代码目录
├── pom.xml                                   # Maven依赖配置文件
└── target/                                   # 构建输出目录
```

## 核心功能
1. **用户管理**: 学生、教师、管理员账户管理
2. **权限控制**: 基于角色的权限系统
3. **综合测评**: 学生测评数据录入、计算、查询
4. **数据分析**: 测评结果统计与分析
5. **文件管理**: 文件上传、下载、导出Excel报表

## 配置文件
主要配置文件位于 `src/main/resources/application.yml`，包含以下核心配置：

- 服务器配置：端口8080，上下文路径/api
- 数据库连接信息
- Redis缓存配置
- 文件上传限制
- JWT密钥和过期时间

## 环境要求
- JDK 17或更高版本
- Maven 3.6+ 或 Gradle 7.0+
- MySQL 5.7+ 或 8.0+
- Redis 6.0+

## 快速开始

### 1. 克隆项目
```bash
git clone [项目仓库地址]
cd 综测平台/backend
```

### 2. 配置数据库
1. 创建MySQL数据库：`comprehensive_evaluation`
2. 修改 `application.yml` 中的数据库连接信息

### 3. 配置Redis
修改 `application.yml` 中的Redis连接信息

### 4. 构建项目
```bash
mvn clean package
```

### 5. 运行项目
```bash
java -jar target/comprehensive-evaluation-1.0.0.jar
```

或者直接在IDE中运行 `ComprehensiveEvaluationApplication.java` 类

## API文档
项目启动后，可通过以下地址访问Swagger API文档：
```
http://localhost:8080/api/swagger-ui/index.html
```

## 开发指南

### 代码规范
- 使用Lombok简化代码，避免样板代码
- 遵循Spring Boot最佳实践
- 使用MyBatis-Plus简化数据库操作

### 提交规范
- 提交信息清晰明了，描述修改内容
- 遵循项目的分支管理策略

## 常见问题
1. **端口占用问题**：如果8080端口被占用，可以修改 `application.yml` 中的 `server.port` 配置
2. **数据库连接失败**：检查数据库URL、用户名和密码是否正确
3. **Redis连接失败**：检查Redis服务是否启动以及配置是否正确

## 联系方式
如有问题，请联系项目负责人。