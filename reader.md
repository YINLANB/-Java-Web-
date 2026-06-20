# House2 项目说明文档

## 项目简介

**House2** 是一个基于 Java Web 的房屋租赁费用管理系统，用于记录和管理房屋的租金、水费、电费等信息。

## 技术栈

- **后端**: Java Servlet + JDBC
- **前端**: JSP + HTML + CSS + jQuery
- **数据库**: MySQL 8.0
- **开发工具**: IntelliJ IDEA

## 项目结构

```
house2/
├── src/                          # Java 源代码
│   └── com/eddie/house2/
│       ├── bean/                 # 实体类
│       │   ├── Record.java       # 费用记录实体
│       │   ├── User.java         # 用户实体
│       │   └── MyTime.java       # 时间工具类
│       ├── dao/                  # 数据访问层
│       │   ├── BaseDao.java      # 基础 DAO
│       │   ├── RecordDao.java    # 记录 DAO 接口
│       │   ├── UserDao.java      # 用户 DAO 接口
│       │   └── impl/             # DAO 实现
│       ├── service/              # 业务逻辑层
│       │   ├── RecordService.java
│       │   ├── UserService.java
│       │   └── impl/
│       ├── servlet/              # 控制器层
│       │   ├── BaseServlet.java
│       │   ├── RecordServlet.java
│       │   └── UserServlet.java
│       └── utils/                # 工具类
│           ├── JDBCUtils.java
│           └── WebUtils.java
├── web/                          # Web 资源
│   ├── index.jsp                 # 首页
│   ├── pages/                    # JSP 页面
│   │   ├── login.jsp             # 登录页
│   │   ├── register.jsp          # 注册页
│   │   ├── main.jsp              # 主页
│   │   ├── show.jsp              # 数据展示页
│   │   ├── add.jsp               # 添加记录页
│   │   ├── update.jsp            # 更新记录页
│   │   └── message.jsp           # 消息提示页
│   └── static/                   # 静态资源
│       ├── css/
│       └── js/
└── house2.sql                    # 数据库脚本
```

## 功能模块

### 1. 用户管理
- 用户登录
- 用户注册
- 会话管理

### 2. 费用记录管理
- **查看记录**: 按年月查询费用记录
- **添加记录**: 批量添加每月的租金、水费、电费
- **更新记录**: 修改指定记录的费用信息
- **删除记录**: 删除指定的费用记录

## 数据库设计

### 用户表 (user)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | INT | 主键，自增 |
| username | VARCHAR(10) | 用户名 |
| pwd | VARCHAR(20) | 密码 |

### 费用记录表 (YYYY_MM)
按月份分表存储，如 `2023_10`、`2023_11` 等

| 字段 | 类型 | 说明 |
|------|------|------|
| id | INT | 主键，自增 |
| rent | DOUBLE | 租金 |
| waterFee | DOUBLE | 水费 |
| powerFee | DOUBLE | 电费 |

## 页面流程

```
登录/注册 → 主页 → 选择月份 → 查看记录
                  ↓
              添加记录
                  ↓
              更新记录
                  ↓
              删除记录
```

## 配置说明

1. **数据库配置**: 修改 `JDBCUtils.java` 中的数据库连接信息
2. **部署**: 将项目部署到 Tomcat 等 Web 服务器
3. **初始化**: 执行 `house2.sql` 创建数据库和表

## 默认账户

| 用户名 | 密码 |
|--------|------|
| eddie | eddie |
| root | root |

## 注意事项

1. 数据库表名按月份动态创建，需确保表存在
2. 建议在生产环境中修改默认密码
3. 项目使用原生 JDBC，注意 SQL 注入防护
