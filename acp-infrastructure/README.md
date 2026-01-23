# ACP Infrastructure Layer

基础设施层 - 提供平台级通用技术支撑

## 模块列表

| 模块名             | ArtifactId              | 端口 | 核心职责                           |
| :----------------- | :---------------------- | :--- | :--------------------------------- |
| **服务注册与发现** | `acp-service-discovery` | 8761 | Eureka 服务注册中心                |
| **统一配置中心**   | `acp-config-center`     | 8888 | 集中管理所有微服务配置             |
| **API网关核心**    | `acp-api-gateway-core`  | 8080 | Spring Cloud Gateway核心路由与过滤 |
| **公共工具包**     | `acp-common`            | -    | 通用DTO、工具类、常量、异常定义    |
| **数据持久化**     | `acp-persistence`       | -    | 数据库连接、MyBatis/JPA公共配置    |
| **分布式链路追踪** | `acp-tracing`           | 9411 | Micrometer + Zipkin 集成           |

## 模块详情

### 1. acp-service-discovery (服务注册与发现)
- **技术栈**: Netflix Eureka Server
- **端口**: 8761
- **功能**:
  - 服务注册与发现
  - 健康检查
  - 服务实例管理

### 2. acp-config-center (统一配置中心)
- **技术栈**: Spring Cloud Config Server
- **端口**: 8888
- **功能**:
  - 集中管理配置文件
  - 支持 Git/本地文件系统
  - 配置动态刷新

### 3. acp-api-gateway-core (API网关核心)
- **技术栈**: Spring Cloud Gateway
- **端口**: 8080
- **功能**:
  - 路由转发
  - 负载均衡
  - 全局过滤器
  - 限流熔断

### 4. acp-common (公共工具包)
- **类型**: Jar 包
- **功能**:
  - 统一响应封装 (Result)
  - 业务异常类 (BusinessException)
  - 公共常量 (CommonConstants)
  - JSON 工具类 (JsonUtils)
  - 其他通用工具

### 5. acp-persistence (数据持久化)
- **技术栈**: MyBatis Plus / JPA + Redis
- **功能**:
  - MyBatis Plus 配置
  - Redis 配置
  - 数据库连接池 (HikariCP)
  - 基础实体类 (BaseEntity)
  - 支持 MySQL/PostgreSQL

### 6. acp-tracing (分布式链路追踪)
- **技术栈**: Micrometer Tracing + Zipkin
- **端口**: 9411
- **功能**:
  - 请求链路追踪
  - 性能监控
  - 调用链可视化

## 启动顺序

推荐启动顺序：

1. **acp-service-discovery** (8761) - 先启动服务注册中心
2. **acp-config-center** (8888) - 配置中心
3. **acp-tracing** (9411) - 链路追踪服务
4. **acp-api-gateway-core** (8080) - API 网关
5. 其他业务服务

## 依赖关系

```
acp-persistence
    └── depends on: acp-common

acp-api-gateway-core
    └── depends on: Eureka Client

acp-config-center
    └── depends on: Eureka Client
```

## 技术栈版本

- Java: 21
- Spring Boot: 3.2.1
- Spring Cloud: 2023.0.0
- MyBatis Plus: 3.5.5
- Zipkin: 2.24.3

## 访问地址

- Eureka 控制台: http://localhost:8761
- Config Server: http://localhost:8888
- API Gateway: http://localhost:8080
- Zipkin UI: http://localhost:9411
