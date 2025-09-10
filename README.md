# 大学生综合测评网站

## 项目概述

本项目是一个基于SpringBoot + Vue + ElementUI技术栈开发的大学生综合测评管理系统，旨在实现测评流程的无纸化、自动化和智能化，为学校的学生综合素质评价提供有力的数据支持。

## 技术架构

### 前端
- 核心框架: Vue 3.x
- UI框架: Element Plus
- 可视化库: Apache ECharts
- 构建工具: Vite
- 路由: Vue Router
- 状态管理: Pinia
- API请求: Axios

### 后端
- 核心框架: Spring Boot 3.x
- 持久层框架: MyBatis-Plus
- 数据库: MySQL 8.x
- 安全框架: Spring Security + JWT
- 缓存: Redis
- 工具库: Hutool, Lombok

## 系统功能

### 学生端
- 个人信息查看
- 测评项目填报与证明材料上传
- 成绩查询与排名查看
- 成绩申诉
- 通知公告查看

### 管理端
- 学生信息管理
- 测评体系配置
- 数据录入与审核
- 综测计算与管理
- 申诉处理
- 数据可视化分析

### 领导端
- 数据驾驶舱
- 多维度查询与分析
- 报表导出

## 项目结构

```
├── backend/           # 后端Spring Boot项目
│   ├── src/main/java/com/university/evaluation/ # 主包
│   │   ├── controller/         # 控制器层
│   │   ├── service/            # 服务层接口
│   │   ├── service/impl/       # 服务层实现
│   │   ├── mapper/             # Mapper接口
│   │   ├── entity/             # 实体类
│   │   └── EvaluationApplication.java # 应用入口
│   ├── src/main/resources/     # 资源文件
│   │   ├── mapper/             # MyBatis映射文件
│   │   └── application.properties # 配置文件
│   └── pom.xml                 # Maven项目描述文件
├── frontend/          # 前端Vue项目
└── docs/              # 项目文档
```

## 功能模块详细说明

### 1. 用户管理
- 用户登录、注册、密码修改
- 角色权限管理

### 2. 学生信息管理
- 学生信息的增删改查
- 批量导入学生信息
- 按班级、专业、院系、年级查询

### 3. 测评体系管理
- 测评体系的创建、启用、关闭
- 按学年和学期管理测评体系

### 4. 测评项目管理
- 测评模块和项目的创建与管理
- 设置项目权重和评分规则
- 批量导入测评项目

### 5. 成绩管理
- 成绩录入与审核
- 批量导入成绩
- 成绩查询和统计

### 6. 总分计算与排名
- 自动计算学生综测总分
- 按班级、专业、院系排名
- 成绩发布与撤回

### 7. 申诉处理
- 学生提交申诉
- 管理员处理申诉
- 申诉状态跟踪

## 快速开始

### 环境要求
- JDK 1.8+ 或 JDK 11+
- MySQL 8.0+
- Maven 3.6+
- Node.js 14+ (前端开发)

### 数据库配置
1. 创建数据库 `university_evaluation`
2. 修改 `backend/src/main/resources/application.properties` 中的数据库连接信息

### 后端启动
```bash
# 进入后端目录
cd backend

# 打包项目
mvn clean package

# 运行项目
java -jar target/evaluation-1.0.0.jar
```

### 前端启动
```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 开发模式运行
npm run serve

# 打包项目
npm run build
```

## 接口文档
项目启动后，访问 http://localhost:8080/api/swagger-ui.html 查看接口文档

## 注意事项
1. 默认的数据库用户名和密码是 `root/root`，请根据实际情况修改
2. 系统初始管理员账户：admin/123456（首次登录后请修改密码）
3. 开发环境下，推荐使用IntelliJ IDEA或Eclipse等IDE进行开发

## License
[MIT](LICENSE)