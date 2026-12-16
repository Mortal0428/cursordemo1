<div align="center">

# cursordemo1 · 汽车货品商城系统

**基于 Spring Boot 的汽车与货品销售管理系统，支持用户注册登录、商品浏览下单和后台管理。**

[![Stars](https://img.shields.io/github/stars/Mortal0428/cursordemo1?style=flat-square)](https://github.com/Mortal0428/cursordemo1/stargazers)
[![Forks](https://img.shields.io/github/forks/Mortal0428/cursordemo1?style=flat-square)](https://github.com/Mortal0428/cursordemo1/network/members)
[![Last commit](https://img.shields.io/github/last-commit/Mortal0428/cursordemo1?style=flat-square)](https://github.com/Mortal0428/cursordemo1/commits)
[![Repo size](https://img.shields.io/github/repo-size/Mortal0428/cursordemo1?style=flat-square)](https://github.com/Mortal0428/cursordemo1)
[![Top language](https://img.shields.io/github/languages/top/Mortal0428/cursordemo1?style=flat-square)](https://github.com/Mortal0428/cursordemo1)

</div>

## 功能特性

- **用户认证与授权**：注册、登录、登出，基于 Spring Security + JWT 的权限控制（`AuthController`、`SecurityConfig`、`JwtAuthenticationFilter`）。
- **汽车商品管理**：汽车的增删改查、可用列表、搜索、库存调整与数量 / 库存统计（`/api/cars`）。
- **货品库存管理**：货品的增删改查、可用列表、搜索、按分类查询、库存调整与分类统计（`/api/goods`）。
- **订单管理**：商城下单、订单查询（按 ID / 订单号 / 关键词 / 时间范围 / 金额范围）、订单状态修改与订单明细（`/api/orders`）。
- **用户管理**：用户查询、更新、状态修改与注册（`/api/users`）。
- **前端页面**：`src/main/resources/static/` 下包含首页、商城、登录、注册与管理后台页面；原说明中提到的在线购物车以下单流程形式体现在商城页面中。

## 技术栈

| 类别 | 技术 |
| --- | --- |
| 后端框架 | Spring Boot 3.5.5（Web、Data JPA、Security、Validation） |
| 数据库 | MySQL 8.0（mysql-connector-j） |
| 安全 | Spring Security、JWT（jjwt 0.11.5） |
| 前端 | HTML5 / CSS3 / JavaScript |
| 语言与构建 | Java 17、Maven（附带 Maven Wrapper）、Lombok |

## 快速开始

### 环境要求

- Java 17+
- Maven 3.6+（或直接使用仓库自带的 Maven Wrapper）
- MySQL 8.0+

### 配置数据库

1. 启动 MySQL 服务。
2. 执行 [`docs/database_setup.sql`](docs/database_setup.sql) 初始化脚本（创建数据库与数据表）。
3. 修改 `src/main/resources/application.properties` 中的数据库连接信息（`spring.datasource.*`）为你自己的配置；同时建议将 `jwt.secret` 改为你自己的密钥，并避免把真实密码 / 密钥提交到仓库。

### 启动应用

```bash
git clone https://github.com/Mortal0428/cursordemo1.git
cd cursordemo1
./mvnw spring-boot:run
```

也可以在 IntelliJ IDEA 中直接运行 `src/main/java/com/example/cursordemo1/Cursordemo1Application.java`，详见 [`docs/启动说明.md`](docs/启动说明.md)。

### 访问系统

- 主页：http://localhost:8080/index.html
- 商城：http://localhost:8080/shop.html
- 管理后台：http://localhost:8080/admin.html

## 项目结构

```text
cursordemo1/
├── pom.xml                          # Maven 构建配置
├── docs/
│   ├── database_setup.sql           # 数据库初始化脚本
│   └── 启动说明.md                   # 详细启动与配置说明
└── src/main/
    ├── java/com/example/cursordemo1/
    │   ├── config/                  # 配置类（安全、数据初始化等）
    │   ├── controller/              # 控制器（认证 / 汽车 / 货品 / 订单 / 用户）
    │   ├── dto/                     # 数据传输对象
    │   ├── entity/                  # 实体类
    │   ├── exception/               # 全局异常处理
    │   ├── repository/              # 数据访问层（Spring Data JPA）
    │   ├── security/                # JWT 过滤器与用户详情服务
    │   ├── service/                 # 业务逻辑层
    │   └── util/                    # 工具类（JWT、密码生成等）
    └── resources/
        ├── application.properties   # 应用与数据源配置
        └── static/                  # 前端页面（首页 / 商城 / 后台等）
```

## 相关文档

- [`docs/启动说明.md`](docs/启动说明.md)：详细启动步骤、常见问题与功能验证说明。
- [`docs/database_setup.sql`](docs/database_setup.sql)：数据库初始化脚本。
- [`HELP.md`](HELP.md)：Spring Initializr 生成的参考文档链接。

## 贡献

欢迎提交 Issue 和 Pull Request。

## 协议

原主页标注本项目采用 MIT 许可证，但仓库内暂未包含 LICENSE 文件；使用前请以作者补充的协议文件为准，或先联系作者确认授权方式。
