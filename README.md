# 心飞养车

> 官网：<https://itxinfei-carkeeper.pages.dev/> ｜ 演示：<https://itxinfei-carkeeper.pages.dev/demo/>（访问码 itxinfei） ｜ 仓库：<https://gitee.com/itxinfei/itxinfei-carkeeper> · <https://github.com/itxinfei/itxinfei-carkeeper>

<a href="https://gitee.com/itxinfei/itxinfei-carkeeper/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-carkeeper/badge/star.svg?theme=gvp" alt="star"></a>
<a href="https://gitee.com/itxinfei/itxinfei-carkeeper/members"><img src="https://gitee.com/itxinfei/itxinfei-carkeeper/badge/fork.svg?theme=gvp" alt="fork"></a>
![Java 25](https://img.shields.io/badge/Java-25-2563eb?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.10-2563eb?style=flat-square)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.1.5-2563eb?style=flat-square)
![License](https://img.shields.io/badge/License-Apache--2.0-2563eb?style=flat-square)

> **一句话定位**：心飞养车是一套汽车后市场 O2O 微服务系统，把门店、接车、维修工单、配件、订单、评价与运营拆成独立服务，覆盖从车主进店到完单结算的完整链路，可作为汽车服务系统学习与二次开发的后端底座。

仓库：<https://gitee.com/itxinfei/itxinfei-carkeeper> · <https://github.com/itxinfei/itxinfei-carkeeper>

## 60 秒看懂：痛点 → 系统怎么解

| 你关心的 | 心飞养车怎么处理 |
| --- | --- |
| 门店、接车、维修、配件各是一摊业务，堆在一个工程里难维护 | 按业务拆成 10 个可独立部署的服务，公共能力抽成 5 个共享模块 |
| 工单、配件、订单数据要跨服务流转 | 服务间通过 Feign 调用，Seata 处理分布式事务一致性 |
| 用户、商户、运营角色多，鉴权要统一 | 独立用户服务 + JWT 令牌，网关统一鉴权 |
| 配件与商户检索条件多、响应要快 | 独立 search 服务承载检索，评论与运营各自独立 |
| 技术栈老旧、升级困难 | 跟随统一基线，根 POM 继承 Spring Boot 4.0.10 + JDK 25 |

## 三条主线

1. **业务服务**：用户、门店、接车、订单、配件、检索、评价、运营各自成服务，独立开发部署。
2. **共享能力**：`common` / `model` / `feign` / `utils` / `basic` 沉淀公共代码与基础配置，避免重复造轮子。
3. **统一基线**：所有服务共用父 POM 的版本与依赖管理，随心飞技术基线一起升级。

## 技术架构

| 分层 | 技术选型 |
| --- | --- |
| 服务框架 | Spring Boot 4.0.10、Spring Cloud 2025.1.5、JDK 25 |
| 服务治理 | Nacos（服务注册与发现）、Spring Cloud Gateway 网关 |
| 分布式事务 | Seata |
| 服务调用 | OpenFeign |
| 数据存储 | MySQL（配件库 `carkeeper_fittings_management` 等）、MongoDB（评论）、Redis（缓存） |
| 安全 | Spring Security + JWT |
| 构建 | Maven 多模块 |

## 模块清单

**业务服务（10 个）**：`carkeeper-apis`、`carkeeper-user`、`carkeeper-order`、`carkeeper-shop`、`carkeeper-fitting`、`carkeeper-search`、`carkeeper-comment`、`carkeeper-operations`、`carkeeper-systeam`、`carkeeper-systeamGateway`

**共享模块（5 个）**：`carkeeper-common`、`carkeeper-model`、`carkeeper-feign`、`carkeeper-utils`、`carkeeper-basic`

## 关键数字

以下数字来自仓库源码结构与服务配置，可核对：

- **10** 个可独立部署的业务服务
- **5** 个共享基础模块
- **15** 个 Maven 子模块（10 服务 + 5 公共模块）
- **Spring Boot 4.0.10 / JDK 25**，跟随统一技术基线

## 本地启动

1. 准备 MySQL、Redis、MongoDB、Nacos（按各服务 `src/main/resources/application.yml` 的连接串配置地址）。
2. 按模块建库，例如配件服务库 `carkeeper_fittings_management`。
3. 根目录 `mvn clean install` 构建全部模块。
4. 先启动 Nacos 与网关 `carkeeper-systeamGateway`，再按需启动各业务服务；各服务端口见自身 `application.yml`（如 comment 服务 9006、fitting 服务 9004）。

> 说明：这是多服务工程，没有单键启动脚本；需按依赖顺序逐个启动服务。

## 边界与限制

- 仓库提供的是后端微服务工程，**未附带前端工程**，需另行对接。
- 未附在线演示站，也无压测报告；这里的数字是源码结构统计，不是性能数据。
- `carkeeper-systeam` 为历史命名（保留原状以兼容既有模块），非笔误。
- 数据库连接串中的地址为本机默认值（`127.0.0.1`），部署到测试/生产需替换为实际地址。
- 项目用于学习与二次开发参考，未做生产级安全审计。

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台 · 1024 窄屏适配" width="100%">
</div>

<p align="center"><sub>运营后台 · 1024 窄屏适配</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="运营后台 · 登录页" width="100%">
</div>

<p align="center"><sub>运营后台 · 登录页</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%">

<p align="center"><sub>以上截图取自在线演示环境（全假数据，非生产实例）</sub></p>
</div>

<p align="center"><sub>演示入口页</sub></p>

## 开源协议

基于 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0) 开源，详见根目录 [LICENSE](LICENSE)。

## 联系

心飞系列项目之一，持续维护与迭代；有问题欢迎直接交流：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)