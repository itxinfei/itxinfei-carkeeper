# 贡献指南

欢迎参与 **itxinfei-carkeeper** 的开发。本文件说明提交改动前需要知道的约定。

## 项目现状

itxinfei-carkeeper 是心飞（itxinfei）系列开源项目之一，主分支为 `master`。本仓库许可证为 **Apache-2.0**（见 [LICENSE](LICENSE)）。项目为汽车后市场 O2O 微服务工程，15 个 Maven 子模块。

## 环境准备

| 项 | 说明 |
| --- | --- |
| JDK | 25 |
| 构建 | Maven 多模块，根 `pom.xml` 继承 Spring Boot 4.0.10 |
| 框架 | Spring Boot 4.0.10、Spring Cloud 2025.1.5 |
| 中间件 | Nacos、MySQL、Redis、MongoDB（以各模块 `application.yml` 为准） |

> 具体版本、端口与中间件清单以仓库内 `pom.xml`、README 与配置文件为唯一真源；本地开发前先阅读 README。

## 提交流程

1. Fork 仓库，基于 `master` 创建特性分支，命名如 `feat/xxx`、`fix/xxx`。**主分支统一为 `master`，不要使用 `main`。**
2. 提交信息使用 Conventional Commits：`type(scope): 中文简述`，`type` 取 `feat` / `fix` / `refactor` / `docs` / `test` / `chore`。
3. 一个 PR 只做一件事，不混入全仓格式化、依赖升级或无关重命名。
4. 提交前在改动模块执行构建验证：

```bash
mvn -q -DskipTests clean package
```

结果必须全绿；验证失败时修复后新建一笔提交，不要改写已推送的提交。

## 代码约束要点

- 版本真源是根 `pom.xml` 与部署手册，不在单个模块里自行升降依赖版本。
- 包根与命名以仓库现有结构为准，保留既有模块命名（含历史命名 `carkeeper-systeam`）。
- Controller 不写业务逻辑，Service 不拼 HTTP 响应；涉及订单、支付、库存的改动需说明事务与幂等处理。
- 不提交 `.env`、密钥、口令、证书、`target/`、`node_modules/`、日志与本地缓存。

## 行为与安全

- 尊重开源许可，引用第三方代码需保留其许可声明。
- 发现问题优先通过 Gitee Issue 反馈，附上复现步骤与日志。
- 不在 Issue / PR 中粘贴真实手机号、内网凭据或生产数据。
