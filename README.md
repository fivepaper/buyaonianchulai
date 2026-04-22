# 硕士录取系统（MSc Admission System）

前后端分离：后端 Spring Boot，前端 Vue 3 + Vite。代码里用 **Member A / B / C / D** 标了谁负责哪块。  
**装环境、报错了、不会跑** → 自己装 JDK / Node / MySQL 后，**问 AI **即可，下面不展开。

---

## 技术栈与版本（对齐即可）

| 项 | 版本 |
|----|------|
| Java (JDK) | **17**（见 `pom` 的 `java.version`） |
| Spring Boot | **3.5.13**（见 `pom` 的 parent） |
| Maven | **3.8+** |
| MySQL | **8.x**（本机建库、连 JDBC） |
| Node.js | **20 或 22 LTS** 推荐 |
| Vue | **^3.5.x**（`frontend/package.json`） |
| vue-router | **^4.5** |
| Vite | **^8** |
| 其它前端依赖 | 以 **`package-lock.json`** 为准，协作不要乱删锁文件 |

---

## Git：克隆与提交

**克隆**（把远程仓库拷到本机，地址换成你们自己的）：

```bash
git clone https://github.com/fivepaper/buyaonianchulai
cd buyaonianchulai
```

**开发前**先拉一下别人改过的代码：

```bash
git pull
```

**改完要上传**（在项目根目录或已改文件所在目录）：

```bash
git status
git add .
git commit -m "写一句你改了什么"
git push
```

> 有冲突、不会分支、rebase 等 → **问 AI** 或看平台（GitHub / Gitee / GitLab）帮助文档。

**本地数据库密码**：复制  
`backend/admission-system/admission-system/src/main/resources/application-local.properties.example`  
为同目录下 **`application-local.properties`**，填你本机 MySQL 密码；**不要**把 `application-local.properties` 提交上去（已 gitignore）。其它不会配 → **问 AI**。

---

## 四人分工

按**文件/包**认领；具体接口与 UI 在各自 TODO 里补。

| 成员 | 负责内容 |
|------|----------|
| **Member A** | **专业数据 + 公共底座**：`Program` 实体/仓库/服务/控制器、全局异常 `GlobalExceptionHandler`；前端路由 `router/index.js`、`views/ProgramList.vue`、`api/program.js`、根布局 `App.vue`（导航可一起管）。 |
| **Member B** | **申请与文件流**：`Application` 实体/仓库、`ApplicationService`、`DocumentService`、申请相关 Controller；`views/Apply.vue`、`components/FileUpload.vue`、`api/application.js`。 |
| **Member C** | **管理端审批**：`ReviewService`、`ReviewController`；`views/AdminDashboard.vue`、`components/ApplicationTable.vue`、`api/review.js`。 |
| **Member D** | **假数据/压测与统计**：`seeder/DataSeeder`；`views/Statistics.vue`（如 ECharts 等）。 |
| 后端主包 | `com.example.admission`（入口 `AdmissionApplication`） |

---

**跑后端**：在 `backend/admission-system/admission-system` 下执行 `mvn spring-boot:run`（或 IDE 跑主类）。  
**跑前端**：在 `frontend` 下先 `npm install`，再 `npm run dev`。
