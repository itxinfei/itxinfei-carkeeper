> 说明：本文含内网环境地址，仅作演示 / 联调参考。

<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI CarKeeper · car-aftermarket O2O microservice backend" width="100%"/></p>

<h1 align="center">ITXINFEI CarKeeper</h1>

<p align="center">
  <b>A car-aftermarket O2O microservice backend split by business domain, from customer arrival to settlement</b><br/>
  9 runnable services + 5 shared modules + 1 API contract aggregation covering stores, reception, repair orders, parts, orders, reviews and operations
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-carkeeper/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-carkeeper/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-carkeeper/demo/app/"><b>📱 Customer H5</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-carkeeper/demo/tech/"><b>🔧 Technician H5</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-carkeeper.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/admin/"><b>🖥 Admin demo</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/app/"><b>📱 Customer H5</b></a> ·
  <a href="https://itxinfei-carkeeper.pages.dev/demo/tech/"><b>🔧 Technician H5</b></a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demo site uses static mock data and is not connected to the real backend. The entry access code is <code>itxinfei</code> (the same on Cloudflare and GitHub Pages). On each end's login page the account and password are prefilled for display only — just click the login button; the static demo does not validate credentials. GitHub Pages is a mirror.</sub></p>

---

## 60-Second Overview

A car service store handles reception, repair, parts, orders and reviews at the same time. Piling all of them into one monolith makes maintenance hard, while cross-service consistency and multi-role auth are usually patched by hand. This project splits the work into domain services.

| Pain point | How ITXINFEI CarKeeper handles it |
| --- | --- |
| Store, reception, repair and parts stacked in one project | 9 runnable services by business domain, plus 5 shared modules; each builds independently |
| Cross-service flow of orders, parts and repair tickets | OpenFeign calls between services; order / shop integrate Apache Seata 2.6.0 distributed transactions |
| Many roles: customers, stores, technicians, operators | Dedicated user service issues JWTs; Spring Security validates them; the gateway is the single entry |
| Complex parts / merchant search with many filters | Dedicated search service on Elasticsearch 9.5.7 with the new Java client |
| Reviews are append-only and flexible in shape | Dedicated comment service on MongoDB, decoupled from the business MySQL database |
| Old stack with upgrade burden | Root POM inherits Spring Boot 4.0.10 + JDK 25, following the unified ITXINFEI baseline |

---

## Three Main Lines

```text
Business   Customer arrival → store/reception → repair order → parts consumption → settlement → review

Collaboration  Gateway(6001) → JWT auth → business services → OpenFeign calls → Seata (order/shop)

Engineering  Root POM version baseline → 5 shared modules → 9 reusable services → GitHub Actions build
```

These lines describe module responsibilities and call relationships. Runtime behavior such as ticket state machines and transaction rollback has not been fully verified in a clean environment; see [Boundaries](#boundaries).

---

## Key Numbers

| Metric | Value | Basis |
| --- | --- | --- |
| Runnable microservices | **9** | `@SpringBootApplication` classes measured on 2026-12-17 |
| Java source files | **290** | Excluding `target/`, measured 2026-12-17 |
| Server-side Controllers | **25** | `*Controller.java`; apis module also has 24 `*ControllerApi` contract interfaces |
| Demo ends | **3** | Admin console / Customer H5 / Technician H5, all static mock |
| Tech baseline | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · SCA 2025.1.0.0, from root `pom.xml` |
| Module structure | **15 top-level Maven modules** | 9 runnable services + 5 shared modules + 1 `carkeeper-apis` contract aggregation; the reactor has 17 modules including basic's seata/stater nested ones; 32 Mapper interfaces (4 XML) |

<sub>Numbers come from source structure and config files, not performance benchmarks. The demo site proves the UI only, not the backend.</sub>

---

## Why Choose It

| Differentiator | What it delivers |
| --- | --- |
| **Split by business domain** | Store, reception, ticket, parts, order, review, operations, search and system are separate services that build independently |
| **Shared capabilities, no duplication** | common / model / feign / utils / basic hold common code, entities, Feign contracts and base configuration |
| **Gateway entry + JWT auth** | `carkeeper-systeamGateway` (6001) handles routing; the user service issues tokens; only one entry is exposed |
| **Cross-service consistency in place** | OpenFeign + Seata 2.6.0 integration module; order / shop configure a transaction group for ticket-parts-order flows |
| **Right storage for each workload** | MySQL for business data, MongoDB for reviews, Redis for cache, Elasticsearch for parts and merchant search |
| **Current baseline, no legacy baggage** | JDK 25 + Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0; GitHub Actions compiles all modules on JDK 25 |
| **Clickable three-end demo** | `docs/demo/` static site covers admin, customer and technician ends; no backend needed to see the UI |

<details>
<summary>Expand: business modules and responsibilities</summary>

### Business services and contract aggregation (9 runnable services + 1 API contract aggregation)

| Module | Responsibility |
| --- | --- |
| `carkeeper-systeamGateway` | Unified gateway, routing and entry auth (only the systeam route is enabled in current config) |
| `carkeeper-systeam` | System and account management; historical name kept |
| `carkeeper-user` | Users and auth, issues JWTs |
| `carkeeper-shop` | Stores and reception; includes the XXL-Job executor |
| `carkeeper-order` | Orders and service tickets; integrates the Seata transaction group |
| `carkeeper-fitting` | Parts inventory and management |
| `carkeeper-search` | Parts / merchant search; Elasticsearch + Kafka consumer config |
| `carkeeper-comment` | Reviews and comments on MongoDB |
| `carkeeper-operations` | Operations campaigns and configuration |
| `carkeeper-apis` | External API contract aggregation (24 `*ControllerApi` interfaces); not started independently |

### Shared modules (5)

| Module | Responsibility |
| --- | --- |
| `carkeeper-common` | Common config and dependencies: Redis / Kafka / FastDFS / XXL-Job / Knife4j |
| `carkeeper-model` | Entities, DTOs and data models |
| `carkeeper-feign` | Feign client definitions between services |
| `carkeeper-utils` | Generic utilities and JWT helpers |
| `carkeeper-basic` | Base assembly; contains `carkeeper-seata` (Seata 2.6.0) and `carkeeper-stater` |

</details>

---

## Screenshots

> ⚠️ The images below are **mock screenshots** from the bundled static demo site `docs/demo/` (captured with Chrome on 2026-12-15). All data is frontend fake data; they do **not** connect to a real backend and are **not** from the 192.168.20.88 runtime. Real screenshots will replace them after deployment. The customer and technician ends have no screenshots yet.

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-portal.png" alt="Demo portal" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>Demo portal</b> · three cards: admin / customer / technician</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin.png" alt="Admin dashboard" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>Admin dashboard</b> · revenue / arrivals / open tickets / activity (mock)</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-login.png" alt="Admin login" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>Admin login</b> · prefilled demo account, static validation only</sub>
</td>
<td align="center" width="50%">
  <p align="center" style="margin:0;padding:28px 12px;color:#6b7280;font-size:13px;line-height:1.8;">
    Customer H5 / Technician H5 have no screenshots yet<br/>Use the online demo above to try the three-end prototype
  </p>
</td>
</tr>
</table>

<p align="center">
  <img src="docs/screenshots/demo-admin-narrow-01.png" alt="Admin narrow screen" width="62%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>Admin at 1024px</b> · metric cards reflow to two columns</sub>
</p>

For the clickable UI, see the [online demo](https://itxinfei-carkeeper.pages.dev/demo/).

---

## Architecture

```text
Access     Admin console / Customer H5 / Technician H5 (docs/demo static demo) · external API calls
Gateway    carkeeper-systeamGateway (6001, Spring Cloud Gateway + JWT entry check)
Services   9 runnable services (Nacos discovery, OpenFeign calls, Seata in order/shop)
Data       MySQL business DB · MongoDB reviews · Redis cache · Elasticsearch search · Kafka messages
```

<p align="center"><img src="docs/carkeeper-architecture.svg" alt="ITXINFEI CarKeeper layered architecture" width="92%"/></p>

<details>
<summary>Expand: gateway routing and module assembly</summary>

- The gateway `carkeeper-systeamGateway` currently enables **only one route**: `Path=/systeam/** → lb://carkeeper-systeam` (`StripPrefix=1`). The `/shop/**` route is commented out; other service routes must be added for deployment.
- Services register with Nacos. The Nacos address in `application.yml` is the development default `192.168.200.129:8848` and must be replaced in deployment.
- `carkeeper-apis` is an API contract module with no main class and is not deployed; server-side Controllers live in the business services.

</details>

---

## Tech Stack

| Layer | Selection |
| --- | --- |
| Backend | JDK 25 · Spring Boot **4.0.10** · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 |
| Persistence | MyBatis-Plus 3.5.18.1 · MyBatis 3.5.19 · PageHelper 1.2.3 · MySQL (driver version managed by Boot BOM) |
| Data | MySQL business DB · MongoDB (review DB `Carkeeper_Serve_Comment`) · Redis (spring-data-redis + Redisson) · Elasticsearch 9.5.7 (new elasticsearch-java client) |
| Governance | Nacos discovery · Spring Cloud Gateway · OpenFeign · Apache Seata 2.6.0 (`basic/seata`, integrated in order/shop) |
| Security | Spring Security + JWT (jjwt 0.13.0) |
| Messaging & jobs | Spring Kafka (common dependency; search configures a consumer) · XXL-Job 3.5.0 (shop executor port 9999) |
| Utilities | Knife4j 4.5.0 (OpenAPI 3) · FastDFS 1.26.5 · Aliyun OSS SDK 3.18.5 · HanLP 1.3.4 · fastjson2 2.0.66 · Log4j2 |
| Build & CI | Maven multi-module · GitHub Actions (JDK 25, `mvn -B -DskipTests compile`) |

<sub>Versions measured from root and module `pom.xml` on 2026-12-17; Nacos, Redis and Kafka versions are managed by the Spring Cloud / SCA BOMs.</sub>

---

## Quick Start

**Prerequisites**: JDK 25, Maven 3.9+, MySQL, MongoDB, Redis, Nacos; `carkeeper-search` additionally needs Elasticsearch 9.x and Kafka; Seata transactions in order/shop need a Seata Server. The XXL-Job scheduler (shop executor port 9999) and FastDFS Server (file storage) are optional: skip them if scheduled jobs or file upload are not used; the related features stay unavailable and startup logs may show connection warnings, so rely on each service's logs.

**Step 1: create databases.** The repository ships **no SQL scripts** (0 `.sql` files measured on 2026-12-17). Create the databases below yourself and import schema and seed data:

| Service | Port | Database / store |
| --- | --- | --- |
| `carkeeper-systeamGateway` | 6001 | None (gateway) |
| `carkeeper-systeam` | 9000 | MySQL `carkeeper` |
| `carkeeper-order` | 9001 | MySQL `carkeeper_order` |
| `carkeeper-operations` | 9002 | MySQL `carkeeper-operations` (hyphenated name) |
| `carkeeper-shop` | 9003 | MySQL `carkeeper_shop` (XXL-Job executor 9999) |
| `carkeeper-fitting` | 9004 | MySQL `carkeeper_fittings_management` |
| `carkeeper-user` | 9005 | MySQL `carkeeper_user` |
| `carkeeper-comment` | 9006 | MongoDB `Carkeeper_Serve_Comment` |
| `carkeeper-search` | 9007 | Reuses MySQL `carkeeper_shop` + Elasticsearch 9200 + Kafka 9092 |

**Step 2: build.**

```bash
git clone https://gitee.com/itxinfei/itxinfei-carkeeper.git
cd itxinfei-carkeeper
mvn -DskipTests clean install
```

**Step 3: start in dependency order.** Start Nacos and the base middleware first, then `carkeeper-systeam` (9000, the target of the gateway's only route `/systeam/**`), followed by the gateway `carkeeper-systeamGateway` (6001) and `carkeeper-user` (9005, which issues JWTs), then the other business services as needed. The gateway process may start before systeam (routes are resolved via service discovery at request time), but the route only works once systeam is registered with Nacos. Ports, datasources and middleware addresses are in each service's `src/main/resources/application.yml`.

**Configuration notes:**

- Nacos, MySQL, MongoDB, Elasticsearch and Kafka addresses are development defaults (`192.168.200.129`, `127.0.0.1`, `localhost`); replace them for test/production.
- Sensitive Aliyun OSS settings use environment variables: `ALIYUN_OSS_BUCKET`, `ALIYUN_ACCESS_KEY_ID`, `ALIYUN_ACCESS_KEY_SECRET`, `ALIYUN_OSS_ENDPOINT`. Never commit real keys.
- The development default database credentials in `application.yml` must not be used in production; change them before deployment.

**Just want to see the UI without a backend?** Open the [online demo](https://itxinfei-carkeeper.pages.dev/demo/). The entry access code is `itxinfei` (the same on Cloudflare and GitHub Pages); the login page has prefilled account and password for display only — click the login button, as the static demo does not validate credentials. All writes are simulated in the frontend.

> These steps are organized from `pom.xml` and `application.yml`. The repository ships no SQL or compose files and the full startup has not been verified in a clean environment; rely on each service's logs and configuration on first launch.

---

## Documents & Resources

| Content | Location |
| --- | --- |
| Online demo (admin / customer / technician) | [`docs/demo/`](docs/demo/) (deployed under `/demo/`) |
| Layered architecture diagram | [`docs/carkeeper-architecture.svg`](docs/carkeeper-architecture.svg) |
| Website static output (Astro build) | [`docs/index.html`](docs/index.html) (source lives in the Astro template repo; do not hand-edit build output) |
| Contributing guide | [`CONTRIBUTING.md`](CONTRIBUTING.md) |
| License | [`LICENSE`](LICENSE) (Apache-2.0) |
| WeChat official account QR code | [`docs/心飞为你飞.jpg`](docs/心飞为你飞.jpg) |

---

## Boundaries

Be honest about what this project is and is not:

- **Backend microservice project with no runnable frontend**: `docs/demo/` is a static mock site, not a real frontend connected to the backend; it cannot validate APIs, concurrency, permissions or distributed transactions.
- **No SQL scripts, docker-compose or Dockerfiles** (measured 0 `.sql`, no compose/Dockerfile on 2026-12-17); prepare database scripts and middleware yourself.
- **No load-test reports**: the key numbers are source-structure statistics, not performance or production data.
- **Runtime integration effects are not fully verified**: Seata transactions, Elasticsearch search, Kafka consumption, XXL-Job, FastDFS and Aliyun OSS are based on code and config; they have not been run end-to-end in a full middleware environment. The gateway currently enables only the systeam route; other routes are commented out.
- **Historical naming**: `carkeeper-systeam` is kept for compatibility with existing modules and configuration; it is not a typo.
- **Development defaults**: `192.168.200.129` / `127.0.0.1` / `localhost` and dev default credentials must not be used in production.
- **No production security audit**: intended for learning and secondary development; perform your own capacity, security and backup assessment before going live.

---

## License & Contact

Licensed under the [Apache License 2.0](LICENSE). You may use, modify and distribute it freely; see [LICENSE](LICENSE) for details.

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 (send `itxinfei-carkeeper` for the demo entry and materials)

<div align="center">
  <img src="docs/心飞为你飞.jpg" alt="ITXINFEI WeChat official account QR code" width="160"/>
</div>

- Gitee: [gitee.com/itxinfei/itxinfei-carkeeper](https://gitee.com/itxinfei/itxinfei-carkeeper)
- GitHub: [github.com/itxinfei/itxinfei-carkeeper](https://github.com/itxinfei/itxinfei-carkeeper)

---

## FAQ

**Why are reviews stored separately in MongoDB?**
Reviews are append-only and flexible in shape. The dedicated comment service uses MongoDB (database `Carkeeper_Serve_Comment`), keeping them out of the business MySQL database and decoupled from order/ticket reads and writes.

**How do I enter the demo?**
Entry: `https://itxinfei-carkeeper.pages.dev/demo/` (access code `itxinfei`, the same on Cloudflare and GitHub Pages); the login page's prefilled account and password are display-only — click the login button. All data is mock and never touches a backend. GitHub Pages is a backup mirror.

**Where are distributed transactions used?**
Completing a repair ticket involves parts deduction and order creation across services. order / shop integrate Seata 2.6.0 (transaction group `carkeeper_tx_group`); consistency requires a Seata Server and a full environment, and the repo provides no one-click deployment.

**What is this project good for?**
A reference implementation of a car-aftermarket microservice: domain-based service splitting, shared-module extraction, gateway auth and cross-service calls. It can serve as a backend base for secondary development, but direct production use without assessment is not recommended.

**Why is the module called `carkeeper-systeam`?**
It is a historical name kept for compatibility with existing modules and configuration; it is not a spelling error.

---

## Contributing

Issues and PRs are welcome; align on the direction in an issue before coding. The main branch is `master` (`main` is not used). Commit messages follow Conventional Commits (`type(scope): Chinese summary`); run `mvn -q -DskipTests clean package` in the changed module before opening a PR. See [`CONTRIBUTING.md`](CONTRIBUTING.md).

---

<p align="center"><sub>ITXINFEI CarKeeper · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · Apache-2.0</sub></p>
