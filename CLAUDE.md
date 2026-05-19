# TripGuideGuard - 旅游攻略分享与内容合规管理平台

## 项目概述

基于 **Vue 3 + Spring Boot** 的旅游攻略分享与内容合规管理平台（课设项目）。
核心功能：用户发布旅游攻略 → 敏感词自动检测 → 管理员审核 → 展示。

## 技术栈

| 层级 | 技术 |
|------|------|
| 前端 | Vue 3 + Vite + Element Plus + Vue Router + Axios |
| 后端 | Spring Boot 2.7.18 + MyBatis-Plus 3.5.3.1 + Spring Security |
| 认证 | JWT（Hutool-jwt） |
| 数据库 | MySQL 8.0 |
| 构建 | Maven（后端）+ npm（前端） |

## 项目结构

```
TripGuideGuard/
├── sql/
│   └── init.sql                          # 建库建表 + 初始敏感词数据
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/tripguide/
│       │   ├── TripGuideApplication.java # Spring Boot 启动类
│       │   ├── entity/                   # 实体：User, Article, SensitiveWord
│       │   ├── mapper/                   # MyBatis-Plus BaseMapper
│       │   ├── dto/                      # LoginDTO, RegisterDTO, ArticleDTO, Result
│       │   ├── service/                  # 接口
│       │   │   └── impl/                 # 实现：UserServiceImpl, ArticleServiceImpl, SensitiveWordServiceImpl
│       │   ├── controller/               # UserController, ArticleController, AdminController
│       │   ├── config/                   # SecurityConfig, JwtFilter, WebConfig(CORS),
│       │   │                             # MybatisPlusConfig, MetaObjectHandlerConfig,
│       │   │                             # GlobalExceptionHandler, DataInitializer
│       │   └── util/
│       │       └── JwtUtil.java          # JWT 生成与解析
│       └── resources/
│           └── application.yml
├── frontend/
│   ├── index.html
│   ├── package.json
│   ├── vite.config.js                    # 开发代理 /api → localhost:8080
│   └── src/
│       ├── main.js                       # 入口：注册 Element Plus + Router
│       ├── App.vue                       # 根组件：导航栏 + 路由出口
│       ├── api/index.js                  # Axios 封装（拦截器：注入Token、统一错误提示）
│       ├── router/index.js               # 路由：/, /login, /register, /article/:id,
│       │                                 #       /publish, /my-articles, /admin
│       ├── utils/index.js                # formatTime 等工具函数
│       └── views/
│           ├── Home.vue                  # 首页：攻略卡片列表 + 搜索
│           ├── Login.vue                 # 登录
│           ├── Register.vue              # 注册
│           ├── Publish.vue               # 发布攻略
│           ├── ArticleDetail.vue         # 攻略详情
│           ├── MyArticles.vue            # 我的攻略（含审核状态）
│           └── Admin.vue                 # 审核管理（仅管理员可访问）
└── CLAUDE.md
```

## 功能模块

### 1. 用户模块
- 注册（用户名 + 昵称 + 密码，BCrypt 加密）
- 登录（返回 JWT Token，存入 localStorage）
- 角色：USER（普通用户）/ ADMIN（管理员）
- 管理员账号 `admin/123456` 由 DataInitializer 在首次启动时自动创建

### 2. 攻略模块
- 发布攻略（标题 + 摘要 + 内容）
- 首页列表（分页 + 关键词搜索，仅展示已通过审核的）
- 攻略详情（浏览量 +1）
- 我的攻略（查看自己的攻略及审核状态）

### 3. 内容审核模块
- 敏感词库：数据库 `sensitive_word` 表维护
- 发布时自动检测标题+内容是否包含敏感词（contains 匹配）
- 审核管理页（仅 ADMIN）：待审核列表、通过、拒绝（填写原因）

## 数据库（3 张表）

| 表 | 说明 | 核心字段 |
|----|------|----------|
| `user` | 用户 | id, username, password, nickname, role(USER/ADMIN), status |
| `article` | 攻略 | id, title, content, summary, user_id, status(PENDING/APPROVED/REJECTED), reject_reason, view_count |
| `sensitive_word` | 敏感词 | id, word |

## API 接口

| 方法 | 路径 | 说明 | 鉴权 |
|------|------|------|------|
| POST | /api/user/login | 登录 | 无 |
| POST | /api/user/register | 注册 | 无 |
| GET | /api/user/info | 当前用户信息 | 登录 |
| POST | /api/article/publish | 发布攻略 | 登录 |
| GET | /api/article/list | 攻略列表 | 登录 |
| GET | /api/article/detail/{id} | 攻略详情 | 登录 |
| GET | /api/article/my | 我的攻略 | 登录 |
| GET | /api/admin/articles/pending | 待审核列表 | ADMIN |
| POST | /api/admin/articles/approve/{id} | 审核通过 | ADMIN |
| POST | /api/admin/articles/reject/{id} | 审核拒绝 | ADMIN |

## 启动指南

### 前置条件
- JDK 8+、Maven 3.x、Node.js 18+、MySQL 8.0

### 1. 初始化数据库
执行 `sql/init.sql`，创建数据库 `trip_guide` 及表结构，插入初始敏感词。

### 2. 修改数据库连接（如需要）
编辑 `backend/src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/trip_guide?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
    username: root
    password: root   # 改成你的密码
```

### 3. 启动后端（端口 8080）
```bash
cd backend
mvn spring-boot:run
```
首次启动时自动创建管理员账号 `admin / 123456`。

### 4. 启动前端（端口 3000）
```bash
cd frontend
npm install
npm run dev
```

### 5. 访问
浏览器打开 `http://localhost:3000`

## 开发约定

- 保持代码简洁，不做过度设计
- 优先实现核心流程，适合课设答辩展示
- 前后端统一 JSON 响应格式：`{ code: 200, message: "success", data: ... }`
- 异常统一由 GlobalExceptionHandler 处理
