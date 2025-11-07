# 三角高程控制测量电子手簿

<p align="center">
  <img src="App 头像生成.png" alt="App Icon" width="200"/>
</p>

<p align="center">
  <b>专业的Android三角高程测量数据记录应用</b>
</p>

---

## 📱 应用简介

这是一款专为测绘工作者设计的Android电子手簿应用，用于三角高程控制测量的数据记录、管理和分析。应用采用现代化的iOS风格UI设计，提供直观、高效的用户体验。

## ✨ 核心功能

### 📝 数据记录
- **完整的测量数据录入**：测站点号、仪器高、后视点、前视点、观测角度、高差等
- **智能表单验证**：确保数据完整性和准确性
- **备注功能**：支持添加自定义备注信息
- **自动时间戳**：每条记录自动保存时间

### 📊 数据管理
- **列表展示**：清晰的卡片式列表，快速浏览所有记录
- **详情查看**：完整展示单条记录的所有信息
- **编辑功能**：随时修改已保存的记录
- **删除操作**：支持单条删除和批量清空

### 📈 统计分析
- **总记录数统计**
- **平均高差计算**
- **最大/最小高差分析**
- **平均仪器高统计**
- **平均竖直角统计**

### 💾 数据导出
- **CSV格式导出**：标准格式，便于后续处理
- **系统分享**：支持通过邮件、网盘等方式分享
- **完整数据**：包含所有字段和时间戳

### 📚 专业样例数据
- **10组真实样例**：涵盖基准测量、支导线、山地、跨河等场景
- **快速加载**：一键加载专业样例数据
- **学习演示**：帮助学习三角高程测量流程
- **场景完整**：从平地到山地，从短距到跨河的完整案例

## 🎨 设计特色

### iOS风格UI
- **配色方案**：采用iOS系统蓝色 (#007AFF) 作为主色调
- **简洁美观**：浅灰色背景 (#F2F2F7)，舒适的视觉体验
- **圆角设计**：12dp大圆角，现代化的设计语言
- **微妙阴影**：轻量级阴影效果，增强层次感

### 用户体验
- **即时反馈**：所有操作提供即时的视觉反馈
- **流畅动画**：界面切换使用平滑的过渡动画
- **友好提示**：空状态、加载状态的友好提示
- **二次确认**：删除等危险操作需要确认

## 🛠️ 技术架构

### 技术栈
- **开发语言**：Kotlin
- **UI框架**：Jetpack Compose
- **架构模式**：MVVM (Model-View-ViewModel)
- **数据库**：Room (SQLite)
- **导航**：Navigation Compose
- **异步处理**：Kotlin Coroutines + Flow

### 项目结构
```
com.example.myapplication/
├── data/                          # 数据层
│   ├── MeasurementEntity.kt      # 数据实体
│   ├── MeasurementDao.kt         # 数据访问对象
│   ├── MeasurementDatabase.kt    # Room数据库
│   └── MeasurementRepository.kt  # 数据仓库
├── viewmodel/                    # ViewModel层
│   └── MeasurementViewModel.kt   # 业务逻辑
├── ui/                           # UI层
│   ├── components/               # 通用UI组件
│   ├── screens/                  # 界面屏幕
│   └── theme/                    # 主题配置
├── navigation/                   # 导航管理
│   └── Navigation.kt
└── MainActivity.kt               # 主活动
```

## 📸 应用截图

*（待添加实际运行截图）*

## 🚀 快速开始

### 环境要求
- Android Studio Hedgehog (2024.1.1) 或更高版本
- JDK 11 或更高版本
- Android SDK 35 或更高版本
- Gradle 8.12+

### 构建步骤

1. **克隆项目**
```bash
git clone <repository-url>
cd MyApplication
```

2. **打开项目**
- 使用Android Studio打开项目
- 等待Gradle自动同步依赖

3. **运行应用**
- 连接Android设备或启动模拟器
- 点击运行按钮（Run）或按 Shift + F10

### 主要依赖
```kotlin
// Room数据库
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// Navigation Compose
implementation("androidx.navigation:navigation-compose:2.8.5")

// ViewModel Compose
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4")

// Material Icons Extended
implementation("androidx.compose.material:material-icons-extended:1.7.6")
```

## 📖 使用指南

### 添加测量记录
1. 点击主界面右下角的 **+** 按钮
2. 依次填写：
   - 测站信息（测站点号、仪器高）
   - 后视点信息（点号、高程、距离）
   - 前视点信息（点号、高程、距离）
   - 观测数据（竖直角、高差）
3. 可选填写备注信息
4. 点击右上角 **保存** 按钮

### 查看和编辑记录
1. 在主界面点击任意记录卡片查看详情
2. 在详情页面点击 **编辑** 图标修改数据
3. 点击 **删除** 图标删除记录（需要确认）

### 统计分析
1. 点击主界面右上角的 **⋮** 菜单
2. 选择 **统计分析**
3. 查看各项统计数据和图表

### 导出数据
1. 点击主界面右上角的 **⋮** 菜单
2. 选择 **导出数据**
3. 通过系统分享功能发送CSV文件

### 加载样例数据
#### 方式一：空状态直接加载
1. 在没有任何数据时，主界面会显示空状态
2. 点击 **加载专业样例数据** 卡片
3. 自动加载10组专业测量样例

#### 方式二：菜单加载
1. 点击主界面右上角的 **⋮** 菜单
2. 选择 **加载样例数据**
3. 查看详细说明后点击 **加载样例**
4. 10组专业数据立即显示

**样例数据包含**：
- A组：基准控制点到高程控制点的连续测量
- B组：支导线测量和闭合检测
- C组：山地和跨河等复杂地形测量
- D组：平地和城市区域测量
- E组：高精度控制点测量

## 📊 数据库设计

### measurements 表
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | Long | 主键（自增） |
| stationNumber | String | 测站点号 |
| instrumentHeight | Double | 仪器高（米） |
| backSightPoint | String | 后视点点号 |
| backSightHeight | Double | 后视点高程（米） |
| backSightDistance | Double | 后视点距离（米） |
| foreSightPoint | String | 前视点点号 |
| foreSightHeight | Double | 前视点高程（米） |
| foreSightDistance | Double | 前视点距离（米） |
| verticalAngle | Double | 竖直角（度） |
| heightDifference | Double | 高差（米） |
| remarks | String | 备注 |
| timestamp | Long | 记录时间 |

## 🎯 设计思路

本项目完整包含以下三部分设计文档：

### 1. 思路的文字描述
详细阐述了项目的架构设计、技术选型、设计模式、各层设计思路、技术亮点、性能优化和用户体验设计等内容。

📄 **查看完整文档**：[docs/1-设计思路文字描述.md](docs/1-设计思路文字描述.md)

**核心内容**：
- MVVM架构模式详解
- 数据层、ViewModel层、UI层设计思路
- iOS风格UI设计理念
- 响应式编程实现
- 性能优化方案

### 2. 思路的流程图绘制（SVG格式）
使用SVG格式绘制了完整的架构图和流程图，包括MVVM架构图、应用主流程图、数据流程图和导航流程图。

📄 **查看流程图**：[docs/2-流程图与架构图.html](docs/2-流程图与架构图.html)

**包含图表**：
- MVVM架构图（展示三层架构和数据流）
- 应用主流程图（用户操作完整流程）
- 数据流程图（响应式数据流向）
- 导航流程图（页面跳转关系）

### 3. 思路的代码 - 自己编写的部分
详细展示了项目中所有自己编写的核心代码，包括数据层、ViewModel层、UI层和导航层的完整实现。

📄 **查看代码文档**：[docs/3-自己编写的核心代码.md](docs/3-自己编写的核心代码.md)

**代码统计**：
- 14个核心文件
- 约1800行代码
- 100%自主编写
- 涵盖完整的MVVM架构

## 🔮 未来规划

- [ ] 数据云端同步
- [ ] GPS位置记录
- [ ] 照片附件功能
- [ ] PDF报告导出
- [ ] 数据可视化图表
- [ ] 测量模板功能
- [ ] 离线地图集成
- [ ] 内置计算工具

## 📄 文档

### 核心设计文档（作业要求）
1. [设计思路文字描述](docs/1-设计思路文字描述.md) - 完整的架构设计和技术选型说明
2. [流程图与架构图（SVG）](docs/2-流程图与架构图.html) - MVVM架构图、主流程图、数据流程图、导航图
3. [自己编写的核心代码](docs/3-自己编写的核心代码.md) - 全部自主编写代码的详细展示

### 补充文档
- [项目说明](docs/项目说明.md) - 完整的项目介绍和功能说明
- [代码说明](docs/代码说明.md) - 详细的代码架构和实现解析
- [设计流程图](docs/设计流程图.md) - 应用流程图和设计思路（Mermaid格式）
- [样例数据说明](docs/样例数据说明.md) - 10组专业样例数据的详细说明

## 🤝 贡献

欢迎提交Issue和Pull Request！

## 📝 许可证

本项目采用 MIT 许可证。详见 [LICENSE](LICENSE) 文件。

## 👨‍💻 作者

开发于 2025 年，专为测绘工作者设计。

---

<p align="center">
  <b>如果觉得这个项目有帮助，请给个 ⭐️ Star 支持一下！</b>
</p>

