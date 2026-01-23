# ACP Agents Layer

智能体执行层 - 专业智能体的具体实现，每个智能体是一个独立的微服务

## 模块列表

| 模块名             | ArtifactId               | 端口 | 核心职责                     |
| :----------------- | :----------------------- | :--- | :--------------------------- |
| **需求分析智能体** | `acp-agent-requirement`  | 9101 | 引导对话、需求分析、生成PRD  |
| **系统架构智能体** | `acp-agent-architecture` | 9111 | 技术选型、架构设计、服务划分 |
| **前端开发智能体** | `acp-agent-frontend`     | 9121 | 生成UI组件、页面、前端逻辑   |
| **后端开发智能体** | `acp-agent-backend`      | 9131 | 生成API、业务逻辑、服务代码  |
| **数据智能体**     | `acp-agent-data`         | 9141 | 设计数据模型、生成DDL脚本    |
| **测试智能体**     | `acp-agent-testing`      | 9151 | 生成测试用例、执行质量检查   |
| **部署智能体**     | `acp-agent-deployment`   | 9161 | 生成部署配置与脚本           |

## 智能体详情

### 1. acp-agent-requirement (需求分析智能体)
- **端口**: 9101-9109
- **功能**:
  - 与用户进行引导式对话
  - 理解和分析用户需求
  - 生成产品需求文档 (PRD)
  - 需求澄清和验证
- **主要接口**:
  - `POST /api/requirement/analyze` - 分析需求
  - `POST /api/requirement/generate-prd` - 生成 PRD

### 2. acp-agent-architecture (系统架构智能体)
- **端口**: 9111-9119
- **功能**:
  - 技术栈选型建议
  - 系统架构设计
  - 服务拆分与模块划分
  - 生成架构设计文档
- **主要接口**:
  - `POST /api/architecture/design` - 设计系统架构

### 3. acp-agent-frontend (前端开发智能体)
- **端口**: 9121-9129
- **功能**:
  - 生成前端组件代码
  - 生成页面布局
  - 实现前端交互逻辑
  - 生成前端路由配置
- **主要接口**:
  - `POST /api/frontend/generate-ui` - 生成UI代码

### 4. acp-agent-backend (后端开发智能体)
- **端口**: 9131-9139
- **功能**:
  - 生成 RESTful API
  - 实现业务逻辑
  - 生成服务层代码
  - 生成控制器和实体类
- **主要接口**:
  - `POST /api/backend/generate-api` - 生成后端API代码

### 5. acp-agent-data (数据智能体)
- **端口**: 9141-9149
- **功能**:
  - 数据库表设计
  - 生成 DDL 脚本
  - 数据模型设计
  - 生成 ORM 映射配置
- **主要接口**:
  - `POST /api/data/design-model` - 设计数据模型

### 6. acp-agent-testing (测试智能体)
- **端口**: 9151-9159
- **功能**:
  - 生成单元测试用例
  - 生成集成测试用例
  - 执行代码质量检查
  - 生成测试报告
- **主要接口**:
  - `POST /api/testing/generate-tests` - 生成测试用例

### 7. acp-agent-deployment (部署智能体)
- **端口**: 9161-9169
- **功能**:
  - 生成 Dockerfile
  - 生成 Kubernetes 配置
  - 生成 CI/CD 流水线脚本
  - 生成部署文档
- **主要接口**:
  - `POST /api/deployment/generate-config` - 生成部署配置

## 工作流程

```
用户需求
   ↓
需求分析智能体 (9101) → 生成 PRD
   ↓
系统架构智能体 (9111) → 生成架构设计
   ↓
   ├─→ 前端开发智能体 (9121) → 生成前端代码
   ├─→ 后端开发智能体 (9131) → 生成后端代码
   └─→ 数据智能体 (9141) → 生成数据库脚本
   ↓
测试智能体 (9151) → 生成测试用例
   ↓
部署智能体 (9161) → 生成部署配置
```

## 智能体协作特性

1. **事件驱动**: 智能体之间通过事件总线通信
2. **异步处理**: 支持长时间运行的任务
3. **状态管理**: 通过核心服务层管理任务状态
4. **可扩展**: 每个智能体可独立扩展实例
5. **LLM集成**: 每个智能体可接入不同的 LLM 模型

## 技术栈

- **框架**: Spring Boot 3.2.1, Spring Cloud 2023.0.0
- **服务注册**: Eureka Client
- **通信方式**: REST API, WebSocket (需求分析智能体)
- **LLM集成**: 待集成 (OpenAI, Claude, 本地模型等)

## 启动顺序

确保先启动基础设施层服务：
1. Eureka Server (8761)
2. Config Center (8888)
3. API Gateway (8080)

然后启动智能体（可并行）：
1. acp-agent-requirement (9101)
2. acp-agent-architecture (9111)
3. acp-agent-frontend (9121)
4. acp-agent-backend (9131)
5. acp-agent-data (9141)
6. acp-agent-testing (9151)
7. acp-agent-deployment (9161)

## 健康检查

每个智能体都提供健康检查端点：
- `GET /api/{agent}/health`

例如：
- http://localhost:9101/api/requirement/health
- http://localhost:9111/api/architecture/health

## 开发规范

1. 每个智能体必须注册到 Eureka
2. 所有接口返回统一的 `Result` 格式
3. 使用 Lombok 简化代码
4. 实现链路追踪集成
5. 提供完善的错误处理

## 后续扩展

- [ ] 集成 LLM SDK (OpenAI, Claude, etc.)
- [ ] 实现智能体间消息队列通信
- [ ] 添加任务队列和重试机制
- [ ] 实现智能体对话上下文管理
- [ ] 添加智能体性能监控
