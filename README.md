# 个人记账管理系统

一个基于 Spring Boot 的个人记账 Web 应用，支持流水记录、分类管理、预算控制和月度统计。

## 技术栈

| 层次 | 技术 |
|------|------|
| 后端框架 | Spring Boot 4.0.7 (Java 21) |
| ORM | MyBatis Spring Boot Starter 4.0.1 |
| 数据库 | MySQL 8.0 |
| 认证 | JWT (jjwt 0.12.6) + BCrypt 密码加密 |
| API 文档 | SpringDoc OpenAPI 3.0.2 |
| 前端 | 原生 HTML + CSS + JavaScript（静态页面） |
| 构建工具 | Maven |
| 其他 | Lombok, Spring Validation, Logback |

## 快速开始

### 前置条件

- JDK 21+
- Maven 3.8+
- MySQL 8.0+

### 1. 创建数据库

```sql
CREATE DATABASE wallet DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 导入表结构

项目中未包含建表 SQL，以下是所需的数据表结构：

```sql
-- 用户表
CREATE TABLE `user` (
    `id`          INT          AUTO_INCREMENT PRIMARY KEY,
    `username`    VARCHAR(50)  NOT NULL UNIQUE,
    `password_hash` VARCHAR(255) NOT NULL,
    `email`       VARCHAR(100),
    `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP
);

-- 分类表
CREATE TABLE `category` (
    `id`         INT          AUTO_INCREMENT PRIMARY KEY,
    `user_id`    INT          NOT NULL,
    `name`       VARCHAR(50)  NOT NULL,
    `type`       VARCHAR(10)  NOT NULL COMMENT 'income/expense',
    `sort_order` INT          DEFAULT 0,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
);

-- 流水表
CREATE TABLE `transaction` (
    `id`               INT          AUTO_INCREMENT PRIMARY KEY,
    `user_id`          INT          NOT NULL,
    `category_id`      INT          NOT NULL,
    `amount`           DECIMAL(10,2) NOT NULL,
    `type`             VARCHAR(10)  NOT NULL COMMENT 'income/expense',
    `note`             VARCHAR(255),
    `transaction_date` DATE         NOT NULL,
    `created_at`       DATETIME     DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`)     REFERENCES `user`(`id`),
    FOREIGN KEY (`category_id`) REFERENCES `category`(`id`)
);

-- 预算表
CREATE TABLE `budget` (
    `id`          INT           AUTO_INCREMENT PRIMARY KEY,
    `user_id`     INT           NOT NULL,
    `category_id` INT           COMMENT 'null 表示总预算',
    `amount`      DECIMAL(10,2) NOT NULL,
    `month`       INT           NOT NULL,
    `year`        INT           NOT NULL,
    `created_at`  DATETIME      DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`)     REFERENCES `user`(`id`),
    FOREIGN KEY (`category_id`) REFERENCES `category`(`id`)
);
```

### 3. 修改数据库配置

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/wallet
    username: root
    password: 你的密码
```

### 4. 启动项目

```bash
mvn clean compile
mvn spring-boot:run
```

### 5. 访问页面

- 首页（登录/注册）：`http://localhost:8080/`
- 仪表盘：登录后自动跳转
- Swagger API 文档：`http://localhost:8080/swagger-ui.html`

## 功能模块

### 用户认证
- 注册新用户（用户名 + 密码 + 邮箱）
- 登录获取 JWT Token（24 小时有效）
- BCrypt 密码加密存储

### 分类管理
- 支持支出（expense）和收入（income）两种类型
- 自动分配排序序号
- 新增 / 删除分类

### 流水记账
- 按分类记录收支流水
- 按类型（收入/支出/全部）筛选
- 支持金额、备注、日期
- 新增 / 删除流水

### 预算控制
- 按月度设置总预算或分类预算
- 自动统计已花费金额
- 显示超支 / 正常状态
- 支持删除预算

### 月度统计
- 汇总月度总收入和总支出
- 按分类统计金额及占比
- 同步展示预算执行情况

## API 接口

所有需要认证的接口请求头需携带：

```
Authorization: Bearer <token>
```

### 认证

| 方法 | 路径 | 说明 | 认证 |
|------|------|------|------|
| POST | `/auth/register` | 注册 | 否 |
| POST | `/auth/login` | 登录 | 否 |

**注册请求体：**
```json
{"username": "test", "password": "123456", "email": "test@example.com"}
```

**登录响应：**
```json
{"code": 1, "msg": "success", "data": {"id": 1, "username": "test", "email": "test@example.com", "token": "eyJhbG..."}}
```

### 分类

| 方法 | 路径 | 说明 | 认证 |
|------|------|------|------|
| GET | `/categories` | 分类列表（可选 ?type=income/expense） | 是 |
| GET | `/categories/{id}` | 查询单个分类 | 是 |
| POST | `/categories` | 新增分类 | 是 |
| PUT | `/categories/{id}` | 修改分类 | 是 |
| DELETE | `/categories/{id}` | 删除分类 | 是 |

### 流水

| 方法 | 路径 | 说明 | 认证 |
|------|------|------|------|
| GET | `/transactions` | 全部流水 | 是 |
| GET | `/transactions/{type}` | 按类型筛选（income/expense） | 是 |
| POST | `/transactions` | 新增流水 | 是 |
| PUT | `/transactions/{id}` | 修改流水 | 是 |
| DELETE | `/transactions/{id}` | 删除流水 | 是 |
| GET | `/transactions/stats?month=7&year=2026` | 月度统计 | 是 |

### 预算

| 方法 | 路径 | 说明 | 认证 |
|------|------|------|------|
| GET | `/budgets?month=7&year=2026` | 预算列表 | 是 |
| POST | `/budgets` | 设置预算 | 是 |
| DELETE | `/budgets/{id}` | 删除预算 | 是 |

## 项目结构

```
src/main/java/com/ityihang/
├── config/
│   ├── GlobalExceptionHandler.java   -- 全局异常处理
│   ├── SwaggerConfig.java            -- Swagger 配置
│   └── WebConfig.java                -- CORS + JWT 过滤器注册
├── controller/
│   ├── UserController.java           -- 登录/注册
│   ├── CategoryController.java       -- 分类 CRUD
│   ├── TransactionController.java    -- 流水 CRUD + 统计
│   └── BudgetController.java         -- 预算 CRUD
├── dto/
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── UserResponse.java
│   ├── CategoryRequest.java
│   ├── CategoryResponse.java
│   ├── CategoryStats.java
│   ├── BudgetRequest.java
│   ├── BudgetResponse.java
│   └── MonthlyStatsResponse.java
├── mapper/
│   ├── UserMapper.java
│   ├── CategoryMapper.java
│   ├── TransactionMapper.java
│   └── BudgetMapper.java
├── pojo/
│   ├── User.java
│   ├── Category.java
│   ├── Transaction.java
│   ├── Budget.java
│   └── Result.java                    -- 统一响应封装
├── service/
│   ├── UserService.java
│   ├── CategoryService.java
│   ├── TransactionService.java
│   ├── BudgetService.java
│   └── impl/
│       ├── UserServiceImpl.java
│       ├── CategoryServiceImpl.java
│       ├── TransactionServiceImpl.java
│       └── BudgetServiceImpl.java
└── util/
    ├── JwtUtil.java                   -- JWT 生成与验证
    └── JwtAuthFilter.java             -- 请求认证过滤器

src/main/resources/
├── application.yml                    -- 应用配置
├── logback.xml                        -- 日志配置
├── mapper/
│   ├── CategoryMapper.xml
│   ├── TransactionMapper.xml
│   └── BudgetMapper.xml
└── static/
    ├── index.html                     -- 登录/注册页
    └── dashboard.html                 -- 仪表盘
```

## 统一响应格式

所有接口统一返回以下格式：

```json
{
  "code": 1,          // 1 成功，0 失败
  "msg": "success",   // 错误信息
  "data": {}          // 响应数据
}
```

全局异常处理器会将未捕获的运行时异常转为 `{"code":0, "msg":"错误信息", "data":null}` 格式。

## 日志

- 控制台日志：实时输出到 stdout
- 文件日志：滚动策略，最多保留 30 天，单个文件 10MB
- 日志路径：`D:/tlias-{yyyy-MM-dd}-{i}.log`
- MyBatis SQL 日志：通过 `StdOutImpl` 输出到控制台
