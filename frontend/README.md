# Vue 3 + Vite

# 综合测评管理系统 - 前端

## 项目简介
综合测评管理系统前端是基于Vue 3构建的现代化Web应用，为用户提供直观、高效的综合测评管理界面，支持学生信息管理、测评数据录入、统计分析等功能。

## 技术栈
- **前端框架**: Vue 3
- **构建工具**: Vite 7.1.2
- **UI组件库**: Element Plus 2.11.2
- **状态管理**: Pinia 3.0.3
- **路由管理**: Vue Router 4.5.1
- **HTTP客户端**: Axios 1.11.0
- **图表可视化**: ECharts 5.6.0 + Vue-ECharts 7.0.3
- **图标库**: Element Plus Icons Vue 2.3.2

## 项目结构
```
frontend/
├── src/
│   ├── api/            # API接口定义
│   ├── assets/         # 静态资源文件
│   ├── components/     # 公共组件
│   ├── router/         # 路由配置
│   ├── store/          # 状态管理
│   ├── utils/          # 工具函数
│   ├── views/          # 页面组件
│   ├── App.vue         # 应用根组件
│   ├── main.js         # 应用入口文件
│   └── style.css       # 全局样式文件
├── public/             # 静态资源目录
├── .env.development    # 开发环境配置
├── index.html          # HTML入口文件
├── package.json        # 项目依赖配置
└── vite.config.js      # Vite配置文件
```

## 核心功能
1. **用户登录与认证**: 支持不同角色（学生、教师、管理员）登录
2. **学生信息管理**: 学生基本信息的查询、修改
3. **测评数据录入**: 支持多种测评指标的数据录入
4. **测评结果展示**: 直观展示测评结果和排名
5. **数据统计分析**: 通过图表展示各类数据统计结果
6. **文件上传下载**: 支持相关文件的上传和下载功能

## 环境要求
- Node.js 16.0+ 或 18.0+
- npm 7.0+ 或 yarn 1.22+

## 快速开始

### 1. 克隆项目
```bash
git clone [项目仓库地址]
cd 综测平台/frontend
```

### 2. 安装依赖
```bash
# 使用npm
npm install

# 或者使用yarn
# yarn install
```

### 3. 启动开发服务器
```bash
# 使用npm
npm run dev

# 或者使用yarn
# yarn dev
```

开发服务器启动后，可通过浏览器访问：`http://localhost:5173`

### 4. 构建生产版本
```bash
# 使用npm
npm run build

# 或者使用yarn
# yarn build
```

构建后的文件将生成在 `dist` 目录中，可以部署到任何静态文件服务器。

### 5. 预览生产版本
```bash
# 使用npm
npm run preview

# 或者使用yarn
# yarn preview
```

## 配置说明

### 代理配置
项目在 `vite.config.js` 中配置了代理，将 `/api` 路径的请求代理到后端服务：
```javascript
proxy: {
  '/api': {
    target: 'http://localhost:8080',
    changeOrigin: true,
  }
}
```

### 环境变量
开发环境配置文件：`.env.development`

## 开发指南

### 组件开发
1. 公共组件应放在 `components` 目录下
2. 页面组件应放在 `views` 目录下
3. 使用Element Plus组件库保持UI一致性

### API接口
所有API接口定义应放在 `api` 目录下，使用Axios进行HTTP请求

### 路由管理
路由配置放在 `router` 目录下，支持动态路由和权限控制

### 状态管理
使用Pinia管理全局状态，状态定义放在 `store` 目录下

## 代码规范
- 遵循Vue 3 Composition API风格
- 使用TypeScript类型定义（如有需要）
- 组件命名采用PascalCase或kebab-case
- 变量和函数命名采用camelCase

## 常见问题
1. **依赖安装失败**：尝试清除npm缓存后重新安装
   ```bash
   npm cache clean --force
   npm install
   ```
2. **代理配置问题**：如果后端服务地址或端口变更，需要修改 `vite.config.js` 中的代理配置
3. **跨域问题**：确保后端服务已配置CORS允许前端域名访问

## 联系方式
如有问题，请联系项目负责人。
