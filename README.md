<div align="center">

# 🎓 大学生综合测评管理系统

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-3.5.18-4FC08D.svg)](https://vuejs.org/)
[![Element Plus](https://img.shields.io/badge/Element%20Plus-2.11.2-409EFF.svg)](https://element-plus.org/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)](https://www.mysql.com/)

_一个现代化的大学生综合素质测评管理平台_

[功能特性](#-功能特性) • [快速开始](#-快速开始) • [技术架构](#-技术架构) • [项目结构](#-项目结构) • [演示](#-演示)

</div>

---

## 📋 目录

- [项目概述](#-项目概述)
- [功能特性](#-功能特性)
- [技术架构](#-技术架构)
- [项目结构](#-项目结构)
- [快速开始](#-快速开始)
- [演示](#-演示)
- [接口文档](#-接口文档)
- [常见问题](#-常见问题)
- [贡献指南](#-贡献指南)
- [许可证](#-许可证)

## 🎯 项目概述

本项目是一个基于 **Spring Boot 3.x + Vue 3.x + Element Plus** 技术栈开发的现代化大学生综合测评管理系统。

### 🌟 核心价值

- **📱 无纸化管理**：告别传统纸质测评，实现全流程数字化
- **🤖 智能化计算**：自动化成绩计算和排名统计
- **📊 可视化分析**：多维度数据分析和图表展示
- **🔐 安全可靠**：基于 JWT 的安全认证和权限管理
- **🎨 现代化界面**：响应式设计，支持多端访问

## ✨ 功能特性

### 👨‍🎓 学生端功能

- **📝 信息管理**：个人信息查看与维护
- **📋 测评填报**：在线填报测评项目，支持证明材料上传
- **📊 成绩查询**：实时查看个人成绩和班级排名
- **📢 申诉处理**：在线提交成绩申诉，跟踪处理进度
- **📰 通知公告**：及时接收系统通知和重要公告

### 👨‍💼 管理端功能

- **👥 学生管理**：学生信息的增删改查，支持批量导入
- **⚙️ 体系配置**：灵活配置测评体系、项目和评分规则
- **📥 数据录入**：批量导入成绩数据，支持多种格式
- **🔍 审核管理**：多级审核流程，确保数据准确性
- **📈 可视化分析**：丰富的图表展示和数据分析功能
- **⚖️ 申诉处理**：高效处理学生申诉，维护公平公正

### 👨‍💻 领导端功能

- **📊 数据驾驶舱**：全局数据概览和关键指标监控
- **🔍 多维分析**：按院系、专业、班级等维度深度分析
- **📄 报表导出**：支持多种格式的数据报表导出

## 🏗️ 技术架构

### 🎨 前端技术栈

```
Vue 3.5.18          # 渐进式JavaScript框架
├── Element Plus    # 基于Vue 3的组件库
├── Vue Router      # 官方路由管理器
├── Pinia          # 新一代状态管理
├── Axios          # HTTP客户端
├── ECharts        # 数据可视化图表库
└── Vite           # 下一代前端构建工具
```

### ⚙️ 后端技术栈

```
Spring Boot 3.1.0   # 企业级应用开发框架
├── Spring Security # 安全框架
├── MyBatis-Plus   # 持久层框架
├── MySQL 8.0+     # 关系型数据库
├── Redis          # 内存数据库
├── JWT            # 无状态认证
├── Hutool         # Java工具类库
└── Lombok         # 代码简化工具
```

### 🏛️ 系统架构

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   前端展示层     │    │   后端服务层     │    │   数据存储层     │
│                │    │                │    │                │
│  Vue 3 + Vite  │◄──►│  Spring Boot   │◄──►│     MySQL      │
│  Element Plus  │    │  Spring Security│    │     Redis      │
│    ECharts     │    │  MyBatis-Plus  │    │                │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 📁 项目结构

```
comprehensive_evaluation/
├── 📁 backend/                 # 后端Spring Boot项目
│   ├── 📁 src/main/java/com/university/
│   │   ├── 📁 controller/      # 控制器层 - REST API接口
│   │   ├── 📁 service/         # 服务层接口
│   │   ├── 📁 service/impl/    # 服务层实现
│   │   ├── 📁 mapper/          # MyBatis数据访问层
│   │   ├── 📁 entity/          # 实体类/数据模型
│   │   ├── 📁 config/          # 配置类
│   │   ├── 📁 utils/           # 工具类
│   │   └── 📄 Application.java # 应用启动类
│   ├── 📁 src/main/resources/
│   │   ├── 📁 mapper/          # MyBatis XML映射文件
│   │   ├── 📄 application.properties # 应用配置
│   │   └── 📄 application-dev.properties # 开发环境配置
│   ├── 📄 pom.xml              # Maven依赖管理
│   └── 📄 README.md            # 后端说明文档
├── 📁 frontend/                # 前端Vue项目
│   ├── 📁 src/
│   │   ├── 📁 components/      # 可复用组件
│   │   ├── 📁 views/           # 页面组件
│   │   ├── 📁 router/          # 路由配置
│   │   ├── 📁 store/           # Pinia状态管理
│   │   ├── 📁 api/             # API接口封装
│   │   ├── 📁 utils/           # 工具函数
│   │   └── 📁 assets/          # 静态资源
│   ├── 📄 package.json         # 前端依赖管理
│   ├── 📄 vite.config.js       # Vite构建配置
│   └── 📄 README.md            # 前端说明文档
└── 📄 README.md                # 项目总体说明
```

## 📋 核心功能模块

<details>
<summary><strong>🔐 用户认证与权限管理</strong></summary>

- **用户认证**：支持用户名/密码登录，JWT 无状态认证
- **角色管理**：学生、管理员、领导三种角色，权限分离
- **权限控制**：基于 Spring Security 的细粒度权限控制
- **密码安全**：BCrypt 加密存储，支持密码重置

</details>

<details>
<summary><strong>👥 学生信息管理</strong></summary>

- **信息维护**：学生基本信息的增删改查
- **批量操作**：支持 Excel 批量导入学生信息
- **多维查询**：按班级、专业、院系、年级等维度查询
- **数据校验**：完整的数据验证和重复性检查

</details>

<details>
<summary><strong>⚙️ 测评体系管理</strong></summary>

- **体系配置**：灵活创建、启用、关闭测评体系
- **周期管理**：按学年和学期管理测评周期
- **模板复用**：支持测评体系模板的复制和修改
- **版本控制**：测评体系的版本管理和历史记录

</details>

<details>
<summary><strong>📊 测评项目管理</strong></summary>

- **项目配置**：测评模块和项目的创建与管理
- **权重设置**：灵活设置项目权重和评分规则
- **批量导入**：支持 Excel 批量导入测评项目
- **规则引擎**：可配置的评分规则和计算公式

</details>

<details>
<summary><strong>📈 成绩管理</strong></summary>

- **成绩录入**：支持手动录入和批量导入
- **审核流程**：多级审核机制，确保数据准确性
- **查询统计**：多维度成绩查询和统计分析
- **数据导出**：支持多种格式的成绩数据导出

</details>

<details>
<summary><strong>🏆 排名计算</strong></summary>

- **自动计算**：基于配置规则自动计算综测总分
- **多维排名**：按班级、专业、院系等维度排名
- **成绩发布**：支持成绩发布与撤回操作
- **历史记录**：完整的成绩变更历史追踪

</details>

<details>
<summary><strong>⚖️ 申诉处理</strong></summary>

- **在线申诉**：学生可在线提交成绩申诉
- **流程管理**：标准化的申诉处理流程
- **状态跟踪**：实时跟踪申诉处理状态
- **结果通知**：自动通知申诉处理结果

</details>

## 🚀 快速开始

### 📋 环境要求

| 组件        | 版本要求 | 说明                |
| ----------- | -------- | ------------------- |
| **Java**    | JDK 17+  | 推荐使用 OpenJDK 17 |
| **MySQL**   | 8.0+     | 数据库服务          |
| **Maven**   | 3.6+     | 后端依赖管理        |
| **Node.js** | 16+      | 前端开发环境        |
| **Redis**   | 6.0+     | 缓存服务（可选）    |

### 🛠️ 安装步骤

#### 1️⃣ 克隆项目

```bash
git clone https://github.com/your-username/comprehensive_evaluation.git
cd comprehensive_evaluation
```

#### 2️⃣ 数据库配置

```sql
-- 创建数据库
CREATE DATABASE university_evaluation CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建用户（可选）
CREATE USER 'eval_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON university_evaluation.* TO 'eval_user'@'localhost';
FLUSH PRIVILEGES;
```

#### 3️⃣ 后端配置与启动

```bash
# 进入后端目录
cd backend

# 修改数据库配置
# 编辑 src/main/resources/application.properties
# spring.datasource.url=jdbc:mysql://localhost:3306/university_evaluation
# spring.datasource.username=eval_user
# spring.datasource.password=your_password

# 安装依赖并启动
mvn clean install
mvn spring-boot:run

# 或者打包后运行
mvn clean package
java -jar target/comprehensive-evaluation-1.0.0.jar
```

#### 4️⃣ 前端配置与启动

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install
# 或使用 yarn
yarn install

# 开发模式启动
npm run dev

# 打包项目
npm run build
```

#### 5️⃣ 访问应用

- **前端地址**：http://localhost:5173
- **后端 API**：http://localhost:8080
- **接口文档**：http://localhost:8080/swagger-ui.html

### 🔑 默认账户

| 角色       | 用户名  | 密码   | 说明         |
| ---------- | ------- | ------ | ------------ |
| 系统管理员 | admin   | 123456 | 拥有所有权限 |
| 普通学生   | student | 123456 | 学生端功能   |
| 教务管理   | teacher | 123456 | 管理端功能   |

> ⚠️ **安全提示**：首次登录后请立即修改默认密码！

## 🎬 演示

### 📸 系统截图

> 🚧 **开发中**：截图将在项目完成后添加

### 🌐 在线演示

> 🚧 **计划中**：在线演示环境正在准备中

### 🎥 功能演示视频

> 📹 **即将发布**：详细的功能演示视频

## 📚 接口文档

项目启动后，可通过以下方式查看 API 文档：

- **Swagger UI**：http://localhost:8080/swagger-ui.html
- **API Docs**：http://localhost:8080/v3/api-docs

### 主要 API 端点

```
POST   /api/auth/login          # 用户登录
GET    /api/students            # 获取学生列表
POST   /api/evaluations         # 创建测评
GET    /api/rankings            # 获取排名信息
POST   /api/appeals             # 提交申诉
```

## ❓ 常见问题

<details>
<summary><strong>Q: 启动时提示数据库连接失败？</strong></summary>

**A:** 请检查以下几点：

1. 确认 MySQL 服务已启动
2. 检查数据库连接配置是否正确
3. 确认数据库用户权限
4. 检查防火墙设置

</details>

<details>
<summary><strong>Q: 前端页面无法访问后端API？</strong></summary>

**A:** 可能的解决方案：

1. 检查后端服务是否正常启动（端口 8080）
2. 确认前端代理配置是否正确
3. 检查跨域配置
4. 查看浏览器控制台错误信息

</details>

<details>
<summary><strong>Q: 如何导入测试数据？</strong></summary>

**A:** 系统提供以下方式：

1. 使用管理员账户登录后，通过"数据管理"模块导入
2. 执行`docs/sql/test_data.sql`脚本
3. 使用 Excel 模板批量导入学生信息

</details>

## 🤝 贡献指南

我们欢迎所有形式的贡献！请遵循以下步骤：

### 🔧 开发流程

1. **Fork** 本仓库
2. 创建特性分支：`git checkout -b feature/AmazingFeature`
3. 提交更改：`git commit -m 'Add some AmazingFeature'`
4. 推送分支：`git push origin feature/AmazingFeature`
5. 提交 **Pull Request**

### 📝 代码规范

- **后端**：遵循阿里巴巴 Java 开发手册
- **前端**：使用 ESLint + Prettier 格式化
- **提交信息**：使用[约定式提交](https://www.conventionalcommits.org/)格式

### 🐛 问题反馈

- 使用[GitHub Issues](https://github.com/your-username/comprehensive_evaluation/issues)报告 Bug
- 提供详细的错误信息和复现步骤
- 建议使用 Issue 模板

## 📄 许可证

本项目基于 [MIT License](LICENSE) 开源协议。

---

<div align="center">

**⭐ 如果这个项目对您有帮助，请给我们一个 Star！⭐**

Made with ❤️ by [Your Team Name]

</div>
