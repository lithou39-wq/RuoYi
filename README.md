# park —— 智慧安监（化工园区安全管理平台）

> 基于 **RuoYi-Vue-Plus 5.6.0** 的二次开发项目，Java 17 + Spring Boot 3.5 + Vue 3 前后端分离。
> 面向 **化工园区管理局（监管端）** 与 **园区企业（企业端）** 两类租户，覆盖企业基础信息、重大危险源、隐患排查、风险分级管控、特殊作业票据、应急管理、公用管廊、封闭化管理、报警推送等安全监管业务。

---

## 一、功能说明

### 1.1 平台通用能力

基于 RuoYi-Vue-Plus 框架，开箱可用：

| 能力 | 说明 |
| --- | --- |
| 多租户 | 租户隔离，`000000` 为园区监管（超级）租户，其余为企业租户；支持租户套餐、客户端管理、账号数量限制 |
| 权限体系 | Sa-Token + JWT，用户 / 角色 / 菜单 / 部门 / 岗位，角色数据权限（全部、本部门、本部门及以下、仅本人） |
| 组织管理 | 部门树、岗位、用户管理、字典管理、参数设置、通知公告 |
| 监控运维 | 在线用户、操作日志、登录日志、缓存监控、Admin 监控、任务调度（SnailJob） |
| 文件服务 | MinIO / 阿里云 OSS / 腾讯云 COS / 七牛等 S3 协议对象存储，文件管理与配置 |
| 代码生成 | 根据数据库表结构一键生成前后端 CRUD 代码 |
| 工作流 | Warm-Flow 流程引擎，支持流程定义、流程实例、我的待办 / 已办 / 抄送 |
| 其他 | 接口文档（SpringDoc）、Excel 导入导出、数据脱敏、数据加解密、接口传输加密、分布式锁、分布式限流、SSE 推送 |

> 更完整的框架能力对照可参考 `RuoYi-Vue-Plus/README.md` 与官方文档 <https://plus-doc.dromara.org>。

### 1.2 业务功能模块

后端业务代码位于 `RuoYi-Vue-Plus/ruoyi-modules/ruoyi-basics`（约 100 个业务控制器，900+ 个 Java 源文件），前端页面位于 `plus-ui/src/views/` 下对应目录。

| 业务域 | 功能内容 | 前端目录 |
| --- | --- | --- |
| 园区基础 | 园区基础配置信息（概况、坐标范围、附件）、园区安全制度、园区黑名单管理 | `views/park/` |
| 企业基础信息 | 企业档案、企业资质证照、建设项目、企业承诺书、企业主要负责人 / 分管负责人 / 安全管理人员 | `views/base/` |
| 重大危险源 | 重大危险源登记、危险源检查记录、危险源评估、危险源危险化工工艺 | `views/base/danger*` |
| 人员档案 | 人员基础信息、人员资质证照、培训教育计划 / 人员培训 | `views/base/person*`、`views/edu/` |
| 设备设施 | 设备设施台账、设备启停记录、设备维保记录、储罐 / 罐区、仓库 / 库区、装卸台、生产装置、视频监控、传感器 | `views/base/` |
| 公用管廊 | 公用管廊 / 管廊单元、管道、管廊单位、管道巡检、管廊传感器 | `views/pipe/` |
| 化学品管理 | 化学品安全技术说明书（SDS）、化学品基础信息 / 危害特性 / 其他信息 | `views/base/sds`、`views/eme/emeSds*` |
| 隐患排查 | 隐患排查记录、隐患信息、隐患评估、政府检查记录、政府隐患督办 | `views/prev/`、`views/base/dangerCheckRecord` |
| 风险分级管控 | 风险单元、风险对象、风险事件、风险事件管控措施、风险任务与任务记录、风险分布图、作业活动效果、应急卡 / 告知卡 / 承诺卡 | `views/prev/` |
| 特殊作业票据（八大作业） | 作业票据、作业审批记录、作业检查记录、气体分析、安全措施、作业空间设备记录；高处、动火、受限空间、临时用电、吊装、盲板抽堵、断路、动土 | `views/tikt/`（后端 `tikt_*` 表） |
| 三同时 / 劳务人员 | 三同时任务与检查项、评分；第三方单位基础信息、人员、资质、项目、合同、安全培训、服务记录、违规记录、黑名单 | `views/third*`、`views/three*`（后端 `third_units_*`、`three_input_*` 表） |
| 公用工程 | 公用工程设备、公用工程仪表与仪表数据、公用工程统计 | `views/utilities/` |
| 报警管理 | 传感器报警记录、传感器分级监控、报警推送配置、报警推送次数 / 短信、报警处置记录、视频报警记录 | `views/alarm/` |
| 人员定位 | 定位分区分级（区域信息 / 区域报警）、人员定位、人员报警、聚集报警、定位卡管理 | `views/pls/`、`views/close/positioningCard` |
| 出入口封闭化 | 人员门禁记录、车辆门禁记录、卡口管理、车辆黑名单 | `views/close/`、`views/closed/` |
| 执法管理 | 执法计划、执法记录、执法案件、执法人员、执法隐患 | `views/enforcement/` |
| 值班值守 | 值班管理、值班人员、值班记录 | `views/base/duty*`（后端 `base_duty_*` 表） |
| 应急管理 | 应急事故、事故事后补录、应急预案 / 预案任务 / 预案流程、应急演练计划 / 演练流程、应急专家、救援队伍、应急物资、应急装备设施、医疗救援机构、应急避难场所、应急机构、应急路径 | `views/eme/` |
| 大屏展示 | 智慧安监大屏：企业统计、重大危险源、在线监测、报警列表、Cesium 三维地图 | `views/bigscreen/` |
| 首页看板 | 根据租户自动切换：`000000` 显示**园区监管看板**，企业租户显示**企业看板**（企业概览、当日作业统计、设备设施统计、实时系统巡查、两重点一重大、危险化学品、重点监管工艺等） | `views/index.vue`、`components/Dashboard/` |
| 数据同步（OpenAPI） | 为第三方平台提供数据同步接口，按业务域分组：基础信息、报警、人员定位、封闭化、培训、应急、执法、园区、第三方单位、三同时、启用上传 | `ruoyi-openapi`（`/openapi/v1/sync/**`，需签名校验 + `Tenant-Id` 请求头） |

### 1.3 多租户与角色视角

- **园区监管端（租户 `000000`）**：可查看全部企业数据，多数业务列表页左侧带"企业树"，可切换查看某一家企业；首页为监管看板。
- **企业端（普通租户）**：仅能查看/维护本企业数据，首页为企业看板。
- 两者的数据隔离由 `tenant` 模块统一处理，业务表均携带 `tenant_id` 字段。

### 1.4 项目结构

```
park/
├── README.md                      本文件
├── dump-park-sys-202612281848.sql 项目数据库完整备份（含业务表与基础数据）
├── plus-ui/                       前端工程（Vue3 + TS + ElementPlus + Vite）
│   ├── src/views/                 业务页面
│   ├── src/api/                   接口定义
│   ├── .env.development           开发环境配置（接口地址、端口、加密开关等）
│   └── vite.config.ts
└── RuoYi-Vue-Plus/                后端工程（Maven 多模块）
    ├── ruoyi-admin/               启动模块，端口 8096
    ├── ruoyi-modules/             业务模块
    │   ├── ruoyi-basics/          ★ 二次开发的核心业务模块
    │   ├── ruoyi-system/          系统管理
    │   ├── ruoyi-generator/       代码生成
    │   ├── ruoyi-workflow/        工作流
    │   ├── ruoyi-job/             任务调度
    │   ├── ruoyi-demo/            框架示例
    │   ├── ruoyi-openapi/         对外数据同步接口
    │   └── ruoyi-service/         抽取的业务服务
    ├── ruoyi-common/              公共能力组件（core / mybatis / redis / satoken …）
    ├── ruoyi-extend/              扩展服务（监控、任务调度服务端）
    └── script/
        ├── sql/                   官方初始化 SQL
        ├── docker/                Docker 编排脚本
        └── bin/                   运行脚本
```

---

## 二、运行前准备

### 2.1 技术栈与版本要求

| 类别 | 版本要求 |
| --- | --- |
| JDK | **17**（项目编译级别 `java.version=17`；如需虚拟线程可换 JDK 21） |
| Maven | 3.8+ |
| Node.js | **>= 20.19**，npm >= 8.19（`package.json` engines 要求） |
| MySQL | 8.0（字符集 utf8mb4，`lower_case_table_names=1`） |
| Redis | 6+（推荐 7.x） |
| Nginx | 1.23+（生产部署可选） |
| MinIO | 可选，文件存储使用（默认对象存储配置可改为本地 / 云厂商） |
| Docker | 可选，用于快速拉起 MySQL / Redis / MinIO / Nginx |
| 浏览器 | Chrome >= 87 / Edge >= 88（Cesium 三维地图对 WebGL 有要求） |

后端主要依赖：Spring Boot 3.5.12、MyBatis-Plus 3.5.16、Sa-Token 1.44.0、Redisson 3.52.0、Hutool 5.8.43、Warm-Flow 1.8.4、dynamic-datasource 4.3.1、SnailJob 1.9.0。
前端主要依赖：Vue 3.5.30、Vite 7.3.1、Element Plus 2.13.5、Pinia 3.0.4、Vue-Router 5.0.3、ECharts 6.0.0、Cesium 1.140。

### 2.2 数据库准备

1. 创建数据库（库名约定为 `park-sys`，与实际连接串保持一致）：

   ```sql
   CREATE DATABASE `park-sys` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
   ```

2. 导入项目根目录下的完整备份：

   ```
   park/dump-park-sys-202612281848.sql
   ```

   该备份包含 `sys_*` 系统表、`flow_*` 工作流表、`sj_*` 调度表，以及 `base_*` / `eme_*` / `tikt_*` / `third_units_*` / `pls_*` / `prev_*` / `park_*` / `alarm_*` / `enforcement_*` 等全部业务表与基础数据。

   > 如只需要框架基础功能，可使用 `RuoYi-Vue-Plus/script/sql/ry_vue_5.X.sql`、`ry_workflow.sql`、`ry_job.sql` 三个官方脚本。

3. 注意点：
   - 表名大小写需与备份一致（Linux 部署需设置 `lower_case_table_names=1`）。
   - 备份中的基础租户租户编号为 `000000`（园区监管），业务数据企业租户编号形如 `131686`、`870277` 等，**新增企业租户时请沿用这套租户机制**。
   - 备份包含视图 `v_tikt`，导入时请确保具有创建视图权限。

### 2.3 后端运行前配置

配置文件位于 `RuoYi-Vue-Plus/ruoyi-admin/src/main/resources/`：

| 文件 | 作用 |
| --- | --- |
| `application.yml` | 公共配置：端口、Sa-Token、多租户、MyBatis-Plus、接口加解密、工作流等 |
| `application-dev.yml` | 开发环境：数据源、Redis、邮件、短信、三方登录 |
| `application-prod.yml` | 生产环境 |

需要按实际环境修改以下项（均在 `application-dev.yml`，或生产环境使用 `application-prod.yml`）：

**① 数据源（必改）** —— `spring.datasource.dynamic.datasource.master`

```yaml
url: jdbc:mysql://localhost:3306/park-sys?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT%2B8&...
username: root
password: 你的数据库密码
```

**② Redis（必改）** —— `spring.data.redis` 的 `host` / `port` / `database`，如有密码请取消 `password` 注释；同时 `redisson.singleServerConfig` 使用同一地址。

**③ 服务端口** —— `application.yml` 中 `server.port: 8096`。**前端 Vite 代理默认代理到 `http://127.0.0.1:8096`**，如修改端口需同步修改 `plus-ui/vite.config.ts` 的代理目标。

**④ 接口加密开关（开发期建议关注）** —— `application.yml` 中 `api-decrypt.enabled: true` 与前端 `.env.development` 的 `VITE_APP_ENCRYPT = true` **必须成对开关**，且两端的 RSA 公私钥必须相互对应，否则接口会解密失败。开发阶段如遇调试困难，可前后端同时关闭。

**⑤ 可选组件（默认关闭，按需开启）**：

| 组件 | 配置项 | 说明 |
| --- | --- | --- |
| 短信 | `sms.blends.*` | sms4j，支持阿里云 / 腾讯云等，用于报警短信推送 |
| 邮件 | `mail.enabled` | 邮件发送 |
| 三方登录 | `justauth.type.*` | 微信 / 钉钉 / QQ 等，按需配置 |
| 监控中心 | `spring.boot.admin.client.enabled` | 默认 `false` |
| 任务调度 | `snail-job.enabled` | 默认 `false`，需要独立启动 SnailJob 服务端（8800） |
| WebSocket | `websocket.enabled` | 默认 `false`，默认走 SSE 推送 |

**⑥ 环境配置（prod/dev/local profile）**：`pom.xml` 中 `profiles.active` 决定加载哪个 `application-*.yml`，打包时通过 `-Pdev` / `-Pprod` 指定。

### 2.4 前端运行前配置

配置文件：`plus-ui/.env.development`（开发）、`plus-ui/.env.production`（生产）。

| 配置项 | 当前值 | 说明 |
| --- | --- | --- |
| `VITE_APP_PORT` | `'http://localhost:8080'` | 前端开发服务端口（`vite.config.ts` 使用它作为 `server.port`） |
| `VITE_APP_BASE_API` | `/dev-api` | 开发代理前缀，Vite 会将其重写到后端 |
| `vite.config.ts` proxy target | `http://127.0.0.1:8096` | **后端地址，必须与后端 `server.port` 一致** |
| `VITE_APP_CLIENT_ID` | `e5cd7e4891bf95d1d19206ce24a7b32e` | 对应数据库 `sys_client` 中 pc 端客户端 ID |
| `VITE_APP_ENCRYPT` | `true` | 接口加密开关，需与后端 `api-decrypt.enabled` 一致 |
| `VITE_APP_SSE` | `true` | SSE 推送开关 |
| `VITE_APP_WEBSOCKET` | `false` | WebSocket 开关 |
| `VITE_APP_RSA_PUBLIC_KEY` / `VITE_APP_RSA_PRIVATE_KEY` | 已与后端成对配置 | 换密钥时前后端必须同步更换 |

**地图相关配置**（大屏与 GIS 页面依赖，非本机内网地址在无网络环境下会加载失败，按需替换）：

- `VITE_APP_API_OPENGIS_PATH`（OpenGIS 服务地址）
- `VITE_APP_GIS_IMAGE_URLS`（GeoServer WMTS 影像服务）
- `VITE_APP_GIS_OBLIQUE_IMAGE_URL`（倾斜摄影 3D Tiles）
- `VITE_APP_GIS_MAP_CENTER` / `VITE_APP_GIS_MAP_ZOOM`（地图中心点与层级）
- `VITE_APP_GIS_TOKEN_TIANDITU`（天地图 Key）

> 大屏页面使用 Cesium 三维地图，部署时需要能访问上述地图服务地址；仅使用后台管理功能时可忽略，不影响其他模块。

### 2.5 启动步骤

**① 启动依赖服务**（MySQL、Redis；如需文件上传再起 MinIO）

- 已有环境：确认 MySQL `3306`、Redis `6379` 可访问，并已导入备份库。
- 或使用项目自带 Docker 编排（Linux）：

  ```bash
  # 脚本位于 RuoYi-Vue-Plus/script/docker
  docker compose up -d
  ```

**② 启动后端**

在 `RuoYi-Vue-Plus` 目录下：

```bash
# 方式一：Maven 运行 ruoyi-admin 的 DromaraApplication
mvn clean package -DskipTests -Pdev
java -jar ruoyi-admin/target/ruoyi-admin.jar

# 方式二：IDE 直接运行
# 打开 ruoyi-admin 模块，运行 org.dromara.DromaraApplication（启动类）
```

启动成功后访问：

- 后端服务：<http://127.0.0.1:8096>
- 接口文档（SpringDoc）：<http://127.0.0.1:8096/doc.html> 或 `/v3/api-docs`

**③ 启动前端**

在 `plus-ui` 目录下：

```bash
npm install          # 或 pnpm install（项目使用 pnpm workspaces 时按团队约定）
npm run dev          # 开发模式，默认 http://localhost:8080
```

生产构建：

```bash
npm run build:prod   # 产物输出到 plus-ui/ruoyi-admin 目录
```

### 2.6 登录与初始账号

- 默认超级管理员账号：`admin`，初始密码 `admin123`（对应 RuoYi-Vue-Plus 5.X 默认 BCrypt 密文，见 `sys_user` 表 `admin` 记录）。**首次导入后请立即修改密码**。
- 登录时需选择/输入租户：
  - 园区监管端：租户编号 `000000`（管理组 / 园区）
  - 企业端：使用备份中的企业租户编号（如 `131686`、`870277` 等），或自行在企业租户管理中新增。
- 客户端 ID 由 `.env.development` 中的 `VITE_APP_CLIENT_ID` 指定（`e5cd7e4891bf95d1d19206ce24a7b32e`，对应 `sys_client` 的 pc 端）。

### 2.7 常见问题

| 现象 | 排查方向 |
| --- | --- |
| 启动报数据源连接失败 | 检查 `application-dev.yml` 的 JDBC 地址、账号密码；确认库名与备份一致 |
| 前端接口 404 / 500 | 确认后端端口与 `vite.config.ts` 代理目标（8096）一致；确认 `.env.development` 的 `VITE_APP_BASE_API` |
| 登录成功但接口返回解密失败 | 检查 `api-decrypt.enabled` 与 `VITE_APP_ENCRYPT` 是否成对开关、RSA 密钥是否前后端对应 |
| 登录提示验证码 / 租户问题 | `application.yml` 中 `captcha.enable`，以及所选租户是否在 `sys_tenant` 中 |
| 页面数据为空 | 多租户隔离：确认当前登录租户；`000000` 租户下列表左侧有"企业树"可切换企业 |
| 大屏地图空白 | Cesium 需要 WebGL，且 `.env.development` 中地图服务地址需可访问 |
| 文件上传失败 | `sys_oss_config` 默认指向 `10.223.17.71:9000`（MinIO），需改为本机 MinIO 或云存储配置 |
| 定时任务不执行 | `snail-job.enabled` 默认关闭，需部署 SnailJob 服务端（8800）后开启 |
| 中文乱码 | 数据库字符集需为 `utf8mb4`，JDBC 连接串带 `characterEncoding=utf8` |

### 2.8 生产部署

- 后端：`mvn clean package -Pprod`，`java -jar ruoyi-admin.jar`（默认 `prod` profile）。
- 前端：`npm run build:prod`，将产物 `plus-ui/ruoyi-admin/` 放入 Nginx 静态目录，参考 `RuoYi-Vue-Plus/script/docker/nginx/conf/nginx.conf` 配置反向代理到后端端口。
- 可选组件镜像见 `RuoYi-Vue-Plus/script/docker/docker-compose.yml`：MySQL 8.0.42、Redis 7.2.8、MinIO、Nginx、ruoyi-server、ruoyi-monitor-admin、ruoyi-snailjob-server。

---

## 附：参考文档

- RuoYi-Vue-Plus 官方文档：<https://plus-doc.dromara.org>
- 框架完整能力说明：`RuoYi-Vue-Plus/README.md`
- 数据库备份文件：`dump-park-sys-202612281848.sql`
