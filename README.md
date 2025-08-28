# 🚗 汽车货品商城系统

一个基于Spring Boot的汽车和货品销售管理系统，支持用户注册、登录、商品浏览、下单和管理后台功能。

## ✨ 主要功能

- 🔐 用户认证与授权（JWT）
- 🚗 汽车商品管理
- 📦 货品库存管理  
- 🛒 在线购物车
- 📋 订单管理系统
- 👨‍💼 管理后台
- 🔒 权限控制

## 🚀 快速启动

### 1. 环境要求
- Java 17+
- Maven 3.6+
- MySQL 8.0+

### 2. 启动应用
```bash
# 克隆项目
git clone [项目地址]

# 进入项目目录
cd cursordemo1

# 启动应用
mvn spring-boot:run
```

### 3. 配置数据库
1. 启动MySQL服务
2. 执行 `docs/database_setup.sql` 脚本
3. 修改 `src/main/resources/application.properties` 中的数据库连接信息

### 4. 访问系统
- 主页：http://localhost:8080/index.html
- 商城：http://localhost:8080/shop.html  
- 管理后台：http://localhost:8080/admin.html

## 📁 项目结构

```
src/main/java/com/example/cursordemo1/
├── config/          # 配置类
├── controller/      # 控制器
├── dto/            # 数据传输对象
├── entity/         # 实体类
├── exception/      # 异常处理
├── repository/     # 数据访问层
├── security/       # 安全配置
├── service/        # 业务逻辑层
└── util/           # 工具类
```

## 🔧 技术栈

- **后端**: Spring Boot 3.5.5, Spring Security, Spring Data JPA
- **数据库**: MySQL 8.0
- **安全**: JWT认证
- **前端**: HTML5, CSS3, JavaScript
- **构建工具**: Maven

## 📚 详细文档

更多详细信息请查看 `docs/` 目录：
- `database_setup.sql` - 数据库初始化脚本
- `启动说明.md` - 详细启动和配置说明

## 🤝 贡献

欢迎提交Issue和Pull Request！

## 📄 许可证

本项目采用MIT许可证。
