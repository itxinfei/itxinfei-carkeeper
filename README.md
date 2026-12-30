<p align="center"><img src="docs/brand/banner.png" alt="心飞养车 · ITXINFEI CAR KEEPER" width="100%"/></p>

<h1 align="center">心飞养车</h1>

<p align="center">
  <b>从车主进店到完单结算，一套按业务域拆分的汽车后市场 O2O 微服务后端</b><br/>
  9 个可启动服务 + 5 个共享模块 + 1 个 API 契约聚合，覆盖门店、接车、维修工单、配件、订单、评价与运营
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-carkeeper.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/admin/"><b>🖥 后台演示</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/app/"><b>📱 车主端 H5</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/tech/"><b>🔧 技师端</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-carkeeper.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/admin/"><b>🖥 后台演示</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/app/"><b>📱 车主端 H5</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/tech/"><b>🔧 技师端</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-carkeeper" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-carkeeper" target="_blank">GitHub</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-carkeeper/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-carkeeper/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-carkeeper/members"><img src="https://gitee.com/itxinfei/itxinfei-carkeeper/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/spring-cloud.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="docs/badges/spring-cloud-alibaba.svg" alt="Spring Cloud Alibaba 2025.1.0.0"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致）。各端登录页账号密码已预填，仅作界面示意，直接点「登录」即可，静态演示不校验密码。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

汽车后市场门店同时管着接车、维修、配件、订单与评价，业务一摊一摊堆在一个工程里，跨服务数据一致性和多角色鉴权都靠手工补。这套系统按业务域拆服务，把这些事拆开做。

| 你头疼的事 | 心飞养车怎么处理 |
| --- | --- |
| 门店、接车、维修、配件各是一摊，堆在一个工程里难维护 | 按业务域拆成 9 个可启动服务，公共能力抽成 5 个共享模块，各自独立构建 |
| 工单、配件、订单跨服务流转，数据一致性难保证 | 服务间走 OpenFeign 调用，order / shop 接入 Apache Seata 2.6.0 分布式事务 |
| 车主、门店、技师、运营角色多，鉴权要统一 | 独立 user 服务签发 JWT，Spring Security 校验，网关统一入口 |
| 配件与商户检索条件多、响应要快 | 独立 search 服务承载检索，使用 Elasticsearch 9.5.7 新 Java 客户端 |
| 评论数据结构灵活、追加量大 | comment 服务独立，数据落 MongoDB，与业务 MySQL 解耦 |
| 技术栈老旧、升级包袱重 | 根 POM 继承 Spring Boot 4.0.10 + JDK 25，跟随心飞统一技术基线 |

---

## 三条主线

```text
业务主线   车主进店 → 门店/接车登记 → 维修工单 → 配件消耗 → 完单结算 → 评价

协作主线   网关(6001) → JWT 鉴权 → 业务服务 → OpenFeign 调用 → Seata 事务(order/shop)

工程主线   根 POM 统一版本基线 → 5 个共享模块沉淀 → 9 个服务复用 → GitHub Actions 编译
```

以上是模块职责与调用关系的梳理。工单状态机、事务回滚等运行时行为未在干净环境完整验证，见文末[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| 可启动微服务 | **9 个** | 各服务 `@SpringBootApplication` 实测（2026-12-17） |
| Java 源文件 | **290 个** | 不含 `target/`，2026-12-17 实测 |
| 服务端 Controller | **25 个** | `*Controller.java`；apis 模块另有 24 个 `*ControllerApi` 契约接口 |
| 在线演示端 | **3 个** | 运营后台 / 车主端 / 技师端，均为静态 mock |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · SCA 2025.1.0.0，根 `pom.xml` 实测 |
| 模块结构 | **15 个一级 Maven 模块** | 9 个可启动服务 + 5 个共享模块 + 1 个 `carkeeper-apis` 契约聚合；反应堆含 basic 下 seata、stater 2 个嵌套子模块共 17 个子模块；Mapper 接口 32 个（XML 4 个） |

<sub>数字来自仓库源码结构与配置文件统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **按业务域拆服务** | 门店、接车、工单、配件、订单、评价、运营、检索、系统各自成服务，独立构建，不用在一个大工程里互相牵连 |
| **共享能力不重复造** | common / model / feign / utils / basic 五块沉淀公共代码、实体 DTO、Feign 契约与基础配置 |
| **网关统一入口 + JWT 鉴权** | `carkeeper-systeamGateway`（6001）承接路由，user 服务签发令牌，外部只暴露一个入口 |
| **跨服务一致性有方案** | OpenFeign 同步调用 + Seata 2.6.0 集成模块，order / shop 配置了事务组，工单-配件-订单跨服务流转按分布式事务接入 |
| **多存储各用其长** | MySQL 存业务、MongoDB 存评论、Redis 做缓存、Elasticsearch 承载配件与商户检索 |
| **基线新、无历史包袱** | JDK 25 + Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0，GitHub Actions 用 JDK 25 编译全模块 |
| **附带可点的三端演示** | `docs/demo/` 静态站覆盖运营后台、车主端、技师端，不用起后端就能看界面与交互原型 |

<details>
<summary>展开：业务模块与职责明细</summary>

### 业务服务与契约聚合（9 个可启动服务 + 1 个 API 契约聚合）

| 模块 | 职责 |
| --- | --- |
| `carkeeper-systeamGateway` | 统一网关，路由转发与入口鉴权（当前配置仅启用 systeam 路由） |
| `carkeeper-systeam` | 系统管理与账号相关，历史命名保留 |
| `carkeeper-user` | 用户与鉴权，签发 JWT |
| `carkeeper-shop` | 门店与接车业务，含 XXL-Job 执行器 |
| `carkeeper-order` | 订单与服务工单，接入 Seata 事务组 |
| `carkeeper-fitting` | 配件库存与管理 |
| `carkeeper-search` | 配件 / 商户检索，Elasticsearch + Kafka 消费配置 |
| `carkeeper-comment` | 评价评论，MongoDB 存储 |
| `carkeeper-operations` | 运营活动与配置 |
| `carkeeper-apis` | 对外 API 契约聚合（24 个 `*ControllerApi` 接口），不独立启动 |

### 共享模块（5 个）

| 模块 | 职责 |
| --- | --- |
| `carkeeper-common` | 公共配置、Redis / Kafka / FastDFS / XXL-Job / Knife4j 等依赖与工具 |
| `carkeeper-model` | 实体、DTO 与数据模型 |
| `carkeeper-feign` | 服务间 Feign 调用定义 |
| `carkeeper-utils` | 通用工具类与 JWT 工具 |
| `carkeeper-basic` | 基础装配，下含 `carkeeper-seata`（Seata 2.6.0）与 `carkeeper-stater` 两个子模块 |

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12-15 用 Chrome 实拍），数据全为前端假数据，**不对接真实后端、非 192.168.20.88 运行环境**；真实运行截图待服务部署后替换。车主端与技师端暂无截图。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>演示入口页</b> · 运营后台 / 车主端 / 技师端三端卡片</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin.png" alt="运营后台工作台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 工作台</b> · 营业额 / 进厂台次 / 在修工单 / 经营动态（mock）</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-login.png" alt="运营后台登录页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 登录页</b> · 演示账号预填，仅静态校验</sub>
</td>
<td align="center" width="50%">
  <p align="center" style="margin:0;padding:28px 12px;color:#6b7280;font-size:13px;line-height:1.8;">
    车主端 H5 / 技师端暂无截图<br/>可点上方「在线演示」直接体验三端交互原型
  </p>
</td>
</tr>
</table>

<p align="center">
  <img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台窄屏适配" width="62%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 1024 窄屏</b> · 指标卡片两列重排</sub>
</p>

完整可点界面见[在线演示](https://itxinfei-carkeeper.pages.dev/demo/)。

---

## 架构

```text
接入层   运营后台 / 车主端 H5 / 技师端（docs/demo 静态演示）· 外部 API 调用
网关层   carkeeper-systeamGateway（6001，Spring Cloud Gateway + JWT 入口校验）
服务层   9 个可启动服务（Nacos 注册发现，OpenFeign 互调，order/shop 接入 Seata）
数据层   MySQL 业务库 · MongoDB 评论 · Redis 缓存 · Elasticsearch 检索 · Kafka 消息
```

<p align="center"><img src="docs/carkeeper-architecture.svg" alt="心飞养车分层架构" width="92%"/></p>

<details>
<summary>展开：网关路由现状与模块装配</summary>

- 网关 `carkeeper-systeamGateway` 当前**仅启用一条路由**：`Path=/systeam/** → lb://carkeeper-systeam`（`StripPrefix=1`）；`/shop/**` 路由在配置中被注释，其余服务路由需按部署需要补全。
- 各服务通过 Nacos 注册发现，`application.yml` 中 Nacos 地址为开发默认值 `192.168.200.129:8848`，部署时替换为实际地址。
- `carkeeper-apis` 是 API 契约聚合模块，没有启动类，不独立部署；服务实现端的 Controller 分布在各业务服务中。

</details>

---

## 技术栈

| 层 | 选型 |
| --- | --- |
| 后端 | JDK 25 · Spring Boot **4.0.10** · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 |
| 持久 | MyBatis-Plus 3.5.18.1 · MyBatis 3.5.19 · PageHelper 1.2.3 · MySQL（驱动版本由 Boot BOM 管理） |
| 数据 | MySQL 业务库 · MongoDB（评论库 `Carkeeper_Serve_Comment`）· Redis（spring-data-redis + Redisson）· Elasticsearch 9.5.7（elasticsearch-java 新客户端） |
| 治理 | Nacos 注册发现 · Spring Cloud Gateway · OpenFeign · Apache Seata 2.6.0（`basic/seata` 模块，order/shop 接入） |
| 安全 | Spring Security + JWT（jjwt 0.13.0） |
| 消息与任务 | Spring Kafka（common 依赖，search 配置消费端）· XXL-Job 3.5.0（shop 执行器端口 9999） |
| 工具 | Knife4j 4.5.0（OpenAPI 3）· FastDFS 1.26.5 · 阿里云 OSS SDK 3.18.5 · HanLP 1.3.4 · fastjson2 2.0.66 · Log4j2 |
| 构建与 CI | Maven 多模块 · GitHub Actions（JDK 25，`mvn -B -DskipTests compile`） |

<sub>版本取自根 `pom.xml` 与各模块 `pom.xml` 实测（2026-12-17）；Nacos、Redis、Kafka 等版本由 Spring Cloud / SCA BOM 统一管理。</sub>

---

## 启动

**前置中间件**：JDK 25、Maven 3.9+、MySQL、MongoDB、Redis、Nacos；`carkeeper-search` 另需 Elasticsearch 9.x 与 Kafka；order / shop 的 Seata 事务需 Seata Server。XXL-Job 调度中心（shop 执行器端口 9999）与 FastDFS Server（文件存储）为按需部署：未启用定时任务或文件上传时可先不部署，相关功能不可用，启动日志可能出现连接告警，以各服务日志为准。

**第 1 步：建库。** 仓库**未附带 SQL 脚本**（2026-12-17 实测 0 个 `.sql` 文件），需自行按下列库名建库并准备表结构与种子数据：

| 服务 | 端口 | 数据库 / 存储 |
| --- | --- | --- |
| `carkeeper-systeamGateway` | 6001 | 无（网关） |
| `carkeeper-systeam` | 9000 | MySQL `carkeeper` |
| `carkeeper-order` | 9001 | MySQL `carkeeper_order` |
| `carkeeper-operations` | 9002 | MySQL `carkeeper-operations`（库名含连字符） |
| `carkeeper-shop` | 9003 | MySQL `carkeeper_shop`（XXL-Job 执行器 9999） |
| `carkeeper-fitting` | 9004 | MySQL `carkeeper_fittings_management` |
| `carkeeper-user` | 9005 | MySQL `carkeeper_user` |
| `carkeeper-comment` | 9006 | MongoDB `Carkeeper_Serve_Comment` |
| `carkeeper-search` | 9007 | 复用 MySQL `carkeeper_shop` + Elasticsearch 9200 + Kafka 9092 |

**第 2 步：构建。**

```bash
git clone https://gitee.com/itxinfei/itxinfei-carkeeper.git
cd itxinfei-carkeeper
mvn -DskipTests clean install
```

**第 3 步：按依赖顺序启动。** 先起 Nacos 与基础中间件，再启动 `carkeeper-systeam`（9000，网关唯一路由 `/systeam/**` 的目标服务），随后启动网关 `carkeeper-systeamGateway`（6001）与 `carkeeper-user`（9005，签发 JWT），最后按需启动其余业务服务。网关进程可先于 systeam 启动（路由在请求时按服务发现解析），但要让网关路由真正可用，需 systeam 已注册到 Nacos；各服务端口、数据源与中间件地址见自身 `src/main/resources/application.yml`。

**配置替换提醒：**

- Nacos、MySQL、MongoDB、Elasticsearch、Kafka 地址在配置中为开发默认值（`192.168.200.129`、`127.0.0.1`、`localhost`），部署到测试 / 生产必须替换。
- 阿里云 OSS 等敏感配置走环境变量：`ALIYUN_OSS_BUCKET`、`ALIYUN_ACCESS_KEY_ID`、`ALIYUN_ACCESS_KEY_SECRET`、`ALIYUN_OSS_ENDPOINT`，不要把真实密钥提交进仓库。
- `application.yml` 中的开发默认数据库口令不得用于生产，上线前必须更换。

**只想看界面、不起后端：** 直接访问[在线演示](https://itxinfei-carkeeper.pages.dev/demo/)，入口访问码 `itxinfei`（Cloudflare 与 GitHub Pages 一致）；登录页账号密码已预填、仅作示意，直接点「登录」即可（静态演示不校验密码），所有写操作只在前端模拟。

> 以上启动步骤依据 `pom.xml` 与 `application.yml` 整理；仓库未附带 SQL 与 compose，未在干净环境完整跑通，首次启动请以各服务日志与配置为准。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（运营后台 / 车主端 / 技师端） | [`docs/demo/`](docs/demo/)（部署产物见官网 `/demo/`） |
| 分层架构图 | [`docs/carkeeper-architecture.svg`](docs/carkeeper-architecture.svg) |
| 官网静态产物（Astro 构建） | [`docs/index.html`](docs/index.html)（源码在 Astro 母版工程，勿手改构建产物） |
| 贡献指南 | [`CONTRIBUTING.md`](CONTRIBUTING.md) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |
| 公众号二维码 | [`docs/心飞为你飞.jpg`](docs/心飞为你飞.jpg) |

---

## 上游来源与归属

本项目并非从零原创，包含源自以下公开项目的代码或设计元素（上游名称依据本地提交记录、包结构与代码特征核对）：

- **com.heima（黑马课程体系项目）**：二次开发。该部分原始著作权归原作者所有，许可以其上游发布时附带的许可证为准（原始许可尚待核实，需人工确认后方可再许可）。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界

诚实说清楚，免得你踩坑：

- **纯后端微服务工程，不含可运行前端工程**：`docs/demo/` 是静态 mock 演示页，不是对接后端的真实前端，不能验证接口、并发、权限与分布式事务。
- **未附带建库 SQL、docker-compose 与 Dockerfile**（2026-12-17 实测 0 个 `.sql`、无 compose / Dockerfile），需自行准备数据库脚本与中间件。
- **无压测报告**：关键数字是源码结构统计，不是性能或生产数据。
- **集成点运行时效果未完整验证**：Seata 分布式事务、Elasticsearch 检索、Kafka 消费、XXL-Job、FastDFS、阿里云 OSS 等以代码与配置为准，未在完整中间件环境跑通；网关当前仅启用 systeam 路由，其余路由在配置中注释。
- **历史命名**：`carkeeper-systeam` 为历史命名，保留原状以兼容既有模块与配置，不是笔误。
- **配置默认指向开发环境**：`192.168.200.129` / `127.0.0.1` / `localhost` 与开发默认口令不得直接用于生产。
- **未做生产级安全审计**：项目用于学习与二次开发参考，上线前请自行完成容量、安全与备份评估。

---

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-carkeeper.md)　|　[下载 Word 版](docs/paid/商业交付方案-carkeeper.docx)

Apache-2.0 开源，源码自由使用，这部分不收费。上面边界那节是实话：这是纯后端工程，没有可运行的前端，也没有建库 SQL 和容器编排，Seata / Elasticsearch / Kafka / XXL-Job 这些集成点只到代码与配置。

要把它做成一套门店真能用的系统，差的正是这些：

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 前端 | 只有静态 mock 演示页 | 运营后台 + 车主端 H5 + 技师端，按你的品牌出界面 |
| 数据库 | 无建库 SQL | 全量 DDL、初始化数据、索引与慢查询基线 |
| 部署 | 无 compose / Dockerfile | 9 个服务 + Nacos / Seata / MySQL / Redis / Elasticsearch / MongoDB / Kafka 编排成一键部署 |
| 集成点 | 以代码与配置为准 | Seata 分布式事务、ES 检索、Kafka 消费、XXL-Job 调度逐项跑通并出验证记录 |
| 业务改造 | 自己改 | 门店多租户、接车与工单流转、配件进销存按你的实际流程重做 |

常见合作方式：私有化部署、按门店规模做多租户改造、按年维护。

报价按模块算，不按仓库算。咨询写明「养车 商业咨询」，说清门店数量、现有系统和上线时间，我按这个出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，可免费使用、修改与分发，详见 [LICENSE](LICENSE)。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（回复 `itxinfei-carkeeper` 获取演示入口与资料）

<div align="center">
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160"/>
</div>

- Gitee：[gitee.com/itxinfei/itxinfei-carkeeper](https://gitee.com/itxinfei/itxinfei-carkeeper)
- GitHub：[github.com/itxinfei/itxinfei-carkeeper](https://github.com/itxinfei/itxinfei-carkeeper)

---

## FAQ

**为什么评论单独存 MongoDB？**
评论是追加型、结构灵活的数据，comment 服务独立使用 MongoDB（库 `Carkeeper_Serve_Comment`），不占用业务 MySQL，与订单、工单的读写解耦。

**演示环境怎么进？**
入口 `https://itxinfei-carkeeper.pages.dev/demo/`（Cloudflare 与 GitHub Pages 同一访问码 `itxinfei`）；登录页账号密码已预填、仅作示意，直接点「登录」即可，全部数据是 mock，不连后端。GitHub Pages 为备用镜像。

**分布式事务用在哪？**
工单完成涉及配件扣减与订单生成等跨服务操作，order / shop 接入 Seata 2.6.0（事务组 `carkeeper_tx_group`）；事务一致性需要 Seata Server 与完整环境验证，仓库未提供一键部署。

**这套系统适合拿来做什么？**
作为汽车后市场微服务的参考实现：看按业务域怎么切服务、共享模块怎么抽、网关鉴权与跨服务调用怎么接；可作为二次开发的后端底座，不建议未经评估直接用于生产。

**为什么模块叫 `carkeeper-systeam`？**
历史命名，保留原状以兼容既有模块与配置，不是拼写错误。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）；PR 前在改动模块执行 `mvn -q -DskipTests clean package`。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞养车 · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · Apache-2.0</sub></p>