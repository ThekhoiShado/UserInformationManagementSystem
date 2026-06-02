# 用户信息管理系统

基于 **Spring Boot 3.2.0** + **MyBatis-Plus** + **MySQL** 构建的用户信息管理系统，提供用户信息的增删改查 RESTful API。

## 技术栈

| 技术            | 版本     | 说明               |
| --------------- | -------- | ------------------ |
| Java            | 17       | 运行环境           |
| Spring Boot     | 3.2.0    | 基础框架           |
| MyBatis-Plus    | 3.5.16   | ORM 框架           |
| MySQL           | 8.0+     | 数据库             |
| Lombok          | 1.18.38  | 简化 POJO 代码     |
| Maven           | 3.x      | 构建工具           |

## 项目结构

```
src/
├── main/
│   ├── java/org/example/userinformationmanagementsystem/
│   │   ├── UserInformationManagementSystemApplication.java   # 启动类
│   │   ├── controller/
│   │   │   ├── HomeController.java          # 欢迎页
│   │   │   ├── MyUserController.java        # 用户 CRUD 接口
│   │   │   └── TestController.java          # 健康检查
│   │   ├── entity/
│   │   │   └── MyUser.java                  # 用户实体类
│   │   ├── mapper/
│   │   │   └── MyUserMapper.java            # 数据访问层接口
│   │   └── service/
│   │       ├── MyUserService.java           # 业务逻辑接口
│   │       └── impl/
│   │           └── MyUserServiceImpl.java   # 业务逻辑实现
│   └── resources/
│       ├── application.properties           # 应用配置
│       ├── application.yml                  # 数据库 & MyBatis-Plus 配置
│       └── mapper/
│           └── MyUserMapper.xml             # MyBatis XML 映射
└── test/                                    # 单元测试
```

### 分层架构

```
Controller 层  →  接收 HTTP 请求，参数校验，返回响应
    ↓
Service 层     →  封装业务逻辑
    ↓
Mapper 层      →  数据访问，继承 MyBatis-Plus BaseMapper
    ↓
Entity 层      →  数据库表映射的 POJO
```

## 数据库表结构

[//]: # (```sql)

[//]: # (CREATE TABLE my_user &#40;)

[//]: # (    id    INT          PRIMARY KEY AUTO_INCREMENT,)

[//]: # (    uname VARCHAR&#40;255&#41; COMMENT '用户名',)

[//]: # (    usex  VARCHAR&#40;10&#41;  COMMENT '性别',)

[//]: # (    age   INT          COMMENT '年龄')

[//]: # (&#41;;)

[//]: # (```)

## API 接口

| 方法   | URL                              | 说明         | 示例请求 / 返回值                     |
| ------ | -------------------------------- | ------------ | ------------------------------------- |
| GET    | `/`                              | 欢迎页       | 返回 `"欢迎使用用户信息管理系统！"`   |
| GET    | `/test`                          | 健康检查     | 返回 `"OK"`                           |
| POST   | `/user/save`                     | 新增用户     | 请求体见下方 → 返回 `{success, message}` |
| GET    | `/user/findAll`                  | 查询所有用户 | 返回 `List<MyUser>`                   |
| GET    | `/user/findByUname?uname=张三`   | 按用户名查询 | 返回 `List<MyUser>`                   |
| GET    | `/user/getOne?id=1`              | 按 ID 查询   | 返回 `MyUser`                         |

### 新增用户请求体示例

```json
{
    "uname": "张三",
    "usex": "男",
    "age": 25
}
```

### 成功响应示例

```json
{
    "success": true,
    "message": "用户保存成功"
}
```

## 快速开始

### 环境要求

- **JDK 17** 或更高版本
- **Maven 3.6** 或更高版本
- **MySQL 8.0** 或更高版本

### 1. 创建数据库

[//]: # (```sql)

[//]: # (CREATE DATABASE IF NOT EXISTS demo_db DEFAULT CHARACTER SET utf8mb4;)

[//]: # ()
[//]: # (USE demo_db;)

[//]: # ()
[//]: # (CREATE TABLE IF NOT EXISTS my_user &#40;)

[//]: # (    id    INT          PRIMARY KEY AUTO_INCREMENT,)

[//]: # (    uname VARCHAR&#40;255&#41;,)

[//]: # (    usex  VARCHAR&#40;10&#41;,)

[//]: # (    age   INT)

[//]: # (&#41;;)
```

### 2. 修改数据库配置

编辑 `src/main/resources/application.yml`，修改为你自己的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/demo_db?useSSL=false&serverTimezone=UTC
    username: 你的用户名
    password: 你的密码
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 3. 运行项目

使用 Maven Wrapper（无需手动安装 Maven）：

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

或者使用已安装的 Maven：

```bash
mvn spring-boot:run
```

### 4. 验证运行

浏览器访问 `http://localhost:8080/test`，看到 `"OK"` 即表示项目启动成功。

访问 `http://localhost:8080/` 可以看到欢迎信息。

## 配置说明

| 配置项                                             | 说明                     | 默认值    |
| -------------------------------------------------- | ------------------------ | --------- |
| `spring.datasource.url`                            | 数据库连接地址           | —         |
| `spring.datasource.username`                       | 数据库用户名             | —         |
| `spring.datasource.password`                       | 数据库密码               | —         |
| `mybatis-plus.mapper-locations`                    | Mapper XML 文件路径      | `classpath:mapper/*.xml` |
| `mybatis-plus.configuration.log-impl`              | SQL 日志输出             | 控制台输出 |
| `mybatis-plus.global-config.db-config.id-type`     | 主键生成策略             | `auto`（自增） |

## 测试

```bash
mvn test
```

项目包含一个基础的 Spring Boot 上下文加载测试，验证应用程序能否正常启动。

## 许可证

本项目仅用于学习用途。
