# yu-picture-backed

一个基于 Spring Boot 的图片管理后端项目，支持用户登录鉴权、图片上传与管理、空间管理、空间成员协作、空间数据分析，以及基于 WebSocket 的图片协同编辑能力。

项目默认以 API 服务形式运行，统一上下文路径为 `/api`，适合作为图床 / 图片素材库 / 团队图片空间的后端服务。

## 项目特性

- 用户注册、登录、登出、管理员管理
- 图片上传、URL 导入、批量上传、批量编辑、审核、删除
- 图片标签分类、颜色检索、列表缓存
- 公共空间 / 私有空间 / 团队空间管理
- 空间成员管理与角色权限控制
- 空间使用情况、分类、标签、大小、成员、排行分析
- WebSocket 图片编辑协同
- 腾讯云 COS 对象存储接入
- 阿里云 AI 扩图能力接入

## 技术栈

- Java 8
- Spring Boot 2.7.6
- MyBatis-Plus 3.5.15
- MySQL
- Redis
- Sa-Token
- Spring Session + Redis
- WebSocket
- Disruptor
- Knife4j
- Hutool
- 腾讯云 COS SDK

## 项目结构

```text
src/main/java/com/yupi/yupicturebacked
├─ annotation          自定义注解
├─ aop                 权限与切面处理
├─ api                 外部能力接入（阿里云 AI、图片搜索）
├─ common              通用响应体与请求基类
├─ config              Web、JSON、MyBatis、COS 等配置
├─ controller          对外接口层
├─ exception           全局异常处理
├─ manager             文件、鉴权、COS、WebSocket 等管理器
├─ mapper              MyBatis Mapper
├─ model               DTO / Entity / VO / Enum
├─ service             业务服务层
└─ utils               工具类

src/main/resources
├─ application.yml         主配置
├─ application-local.yml   本地配置
├─ application-pro.yml     生产配置
├─ mapper/                 MyBatis XML
└─ biz/                    业务配置文件
```

## 主要接口模块

- `UserController`：用户注册、登录、查询、更新、分页查询
- `PictureController`：图片上传、编辑、审核、分页查询、URL 导入、颜色检索、AI 扩图
- `SpaceController`：空间创建、删除、更新、查询、分页查询、空间等级列表
- `SpaceUserController`：空间成员新增、删除、编辑、查询、我的空间成员列表
- `SpaceAnalyzeController`：空间用量、分类、标签、大小、成员、排行分析
- `FileController`：文件测试上传 / 下载
- `MainController`：健康检查

## 运行环境

启动项目前请准备以下环境：

- JDK 8
- Maven 3.6+
- MySQL 5.7+ / 8.x
- Redis 6.x+

## 配置说明

项目默认配置位于 [application.yml](E:/Code/yu-picture-backed/src/main/resources/application.yml:1)。

当前代码中的默认配置包括：

- 服务端口：`8123`
- 接口前缀：`/api`
- 数据库：`jdbc:mysql://localhost:3306/yu_picture`
- Redis：`127.0.0.1:6379`
- Session 存储：Redis
- 文件上传限制：`10MB`

对象存储与 AI 扩图也已在配置文件中预留：

- `cos.client.*`：腾讯云 COS 配置
- `aliYunAi.apiKey`：阿里云 AI Key

建议在本地开发或部署前：

1. 按实际环境修改数据库、Redis、COS、AI 配置。
2. 不要将真实 `secretId`、`secretKey`、`apiKey` 直接提交到公开仓库。
3. 优先改为环境变量或外部配置中心注入敏感信息。

## 数据库初始化

项目提供了建表脚本 [sql/create_table.sql](E:/Code/yu-picture-backed/sql/create_table.sql:1)。

执行示例：

```sql
source sql/create_table.sql;
```

脚本会初始化以下核心表：

- `user`
- `picture`
- `space`
- `space_user`

## 本地启动

### 1. 安装依赖并编译

```bash
mvn clean package -DskipTests
```

### 2. 启动 MySQL 和 Redis

确保本地已有：

- MySQL 数据库 `yu_picture`
- Redis 服务

### 3. 启动项目

```bash
mvn spring-boot:run
```

或运行打包后的 Jar：

```bash
java -jar target/yu-picture-backed-0.0.1-SNAPSHOT.jar
```

## Docker 部署

项目包含 [Dockerfile](E:/Code/yu-picture-backed/Dockerfile:1)，默认启动命令为：

```bash
java -jar /app.jar --spring.profiles.active=pro
```

镜像构建示例：

```bash
docker build -t yu-picture-backed .
```

容器运行示例：

```bash
docker run -p 8123:8080 yu-picture-backed
```

说明：

- `Dockerfile` 中暴露端口为 `8080`
- 应用配置中的服务端口为 `8123`

如果用于正式部署，建议统一容器暴露端口与 Spring Boot 实际监听端口，避免端口映射歧义。

## 接口访问

项目启动后可访问：

- 健康检查：[http://localhost:8123/api/health](http://localhost:8123/api/health)
- 接口文档（Knife4j，按当前配置推断）：[http://localhost:8123/api/doc.html](http://localhost:8123/api/doc.html)

常见接口前缀：

- `/api/user`
- `/api/picture`
- `/api/space`
- `/api/spaceUser`
- `/api/space/analyze`

## WebSocket

项目已注册图片编辑 WebSocket 通道：

- `ws://localhost:8123/api/ws/picture/edit`

对应配置见 [WebSocketConfig.java](E:/Code/yu-picture-backed/src/main/java/com/yupi/yupicturebacked/manager/websocket/WebSocketConfig.java:1)。

## 测试

项目包含基础测试类：

- [YuPictureBackedApplicationTests.java](E:/Code/yu-picture-backed/src/test/java/com/yupi/yupicturebacked/YuPictureBackedApplicationTests.java:1)
- [RedisStringTest.java](E:/Code/yu-picture-backed/src/test/java/com/yupi/yupicturebacked/RedisStringTest.java:1)

运行测试：

```bash
mvn test
```

## 后续建议

- 增加 `application-example.yml`，避免把真实密钥保留在仓库中
- 补充登录态、权限模型和空间角色说明
- 为核心接口补充请求示例与返回示例
- 完善 Docker Compose 编排文件，统一数据库、Redis、应用启动方式


