# AI Baby — 孕妈伴侣

Kuikly (Kotlin Multiplatform) 跨端母婴健康应用，支持 Android / iOS / OpenHarmony。

## 技术栈

- **UI 框架**: Kuikly Compose 2.21.0 (`com.tencent.kuikly-open:compose`)
- **语言**: Kotlin 2.1.21
- **构建**: Gradle 8.x + Kotlin Multiplatform
- **平台**: Android (compileSdk 34) / iOS / OpenHarmony

## 项目结构

```
app/
├── core/                                 # KMP 跨端业务模块(Kuikly Compose, 44 屏)
│   ├── build.gradle.kts                  #   主构建(Kotlin 2.1.21)
│   ├── build.ohos.gradle.kts             #   鸿蒙构建(定制 Kotlin 2.0.21-KBA-010)
│   └── src/
│       └── commonMain/kotlin/com/aibaby/
│           ├── App.kt                    # 应用入口
│           ├── pages/HomePage.kt         # Kuikly 页面入口
│           ├── navigation/
│           │   └── AppNavigation.kt      # 44 屏路由管理
│           ├── screens/                  # 44 个屏幕
│           │   ├── auth/                 # 登录/注册/引导
│           │   ├── home/                 # 首页
│           │   ├── pregnancy/            # 孕期跟踪/胎动/照片/产检
│           │   ├── preconception/        # 备孕调理(排卵/体温/同房/检查)
│           │   ├── baby/                 # 宝宝成长/详情/档案/曲线
│           │   ├── checkup/              # 产检记录
│           │   ├── vaccine/              # 疫苗记录
│           │   ├── prenatal/             # 产检档案
│           │   ├── reminders/            # 提醒管理
│           │   ├── forum/                # 妈妈圈(帖子/详情/发帖)
│           │   ├── info/                 # 资讯/文章详情
│           │   ├── guest/                # 游客落地页
│           │   └── settings/             # 设置/隐私/关于/权限
│           ├── viewmodels/               # 10 个 ViewModel
│           ├── repositories/             # 19 个仓库(接口+Stub)
│           ├── models/                   # 13 个数据模型
│           ├── components/               # 7 个通用组件
│           ├── modules/                  # Bugly/DB/Push/UserPreferences 模块
│           └── theme/                    # 主题(颜色/字体/形状)
├── androidApp/                           # Android 宿主壳工程
├── iosApp/                               # iOS 宿主壳工程(Xcode + OpenKuiklyIOSRender)
├── ohosApp/                              # 鸿蒙宿主壳工程(DevEco + @kuikly-open/render)
├── miniApp/                              # 微信小程序壳工程(Kotlin/JS)
├── build.gradle.kts
└── settings.gradle.kts
```

## 屏幕列表 (44 屏)

| 模块 | 屏幕 | 说明 |
|------|------|------|
| **引导** | GuestScreen | 游客落地页 |
| | OnboardingScreen | 模式选择(备孕/孕期/宝宝) |
| | LoginScreen | 手机号+验证码登录 |
| | RegisterScreen | 注册 |
| **首页** | HomeScreen | 孕期状态/模块入口/提醒/宝宝 |
| **孕期** | PregnancyScreen | 孕周跟踪/模块网格 |
| | KickCounterScreen | 胎动计数器 |
| | KickRecordsScreen | 胎动历史 |
| | PregnancyPhotosScreen | 孕期照片网格 |
| | PregnancyPhotoAddScreen | 添加照片 |
| | PrenatalAddScreen | 添加产检 |
| | PrenatalRecordsScreen | 产检档案 |
| **备孕** | PreconceptionScreen | 备孕功能入口 |
| | OvulationScreen | 排卵追踪列表 |
| | OvulationAddScreen | 添加排卵记录 |
| | BBTScreen | 基础体温列表 |
| | BBTAddScreen | 添加体温 |
| | IntimacyScreen | 同房记录列表 |
| | IntimacyAddScreen | 添加同房记录 |
| | CheckupPreScreen | 孕前检查列表 |
| | CheckupPreAddScreen | 添加检查 |
| | PreconceptionArticlesScreen | 备孕文章 |
| **宝宝** | BabyGrowthScreen | 成长概览/统计/图表 |
| | BabyDetailScreen | 宝宝详情 |
| | BabyInfoEditScreen | 编辑宝宝信息 |
| | BabyProfileScreen | 宝宝档案 |
| | GrowthAddScreen | 添加成长记录 |
| | GrowthDetailScreen | 生长曲线详情 |
| | GrowthRecordsScreen | 成长记录列表 |
| **产检** | CheckupListScreen | 产检记录列表 |
| | CheckupAddScreen | 添加产检 |
| **疫苗** | VaccineListScreen | 疫苗记录列表 |
| | VaccineAddScreen | 添加疫苗 |
| **提醒** | RemindersScreen | 提醒管理 |
| **论坛** | ForumScreen | 妈妈圈帖子列表 |
| | ForumDetailScreen | 帖子详情+回复 |
| | ForumPostScreen | 发帖 |
| **资讯** | InfoFeedScreen | 资讯列表 |
| | ArticleDetailScreen | 文章详情 |
| **设置** | SettingsScreen | 设置主页 |
| | ProfileInfoScreen | 个人信息编辑 |
| | PrivacyScreen | 隐私政策 |
| | AboutScreen | 关于我们 |
| | PrivacyPermissionsScreen | 隐私权限管理 |

## 数据层

- **13 个模型**: Baby, Pregnancy, Article, Reminder, User, KickRecord, BBTRecord, OvulationRecord, IntimacyRecord, ForumPost/Reply, PregnancyPhoto, CheckupPre
- **9 个仓库接口 + 9 个 Stub 实现**: Baby, Article, Reminder, Pregnancy, User, Preconception, Forum, Kick, Photo
- **10 个 ViewModel**: Home, Auth, Pregnancy, Baby, Reminder, Settings, Preconception, Forum, Kick, Photo

## 用户模式

应用支持三种用户模式，首次启动时通过引导页选择：

- **备孕调理** (Preconception): 排卵追踪、体温记录、孕前检查、同房安排
- **孕期跟踪** (Pregnancy): 孕周计算、产检提醒、胎动记录、孕期照片
- **宝宝成长** (Baby): 档案管理、发育曲线、疫苗接种、儿保检查

用户选择模式后，应用会记住选择，下次启动时直接进入对应的首页。用户可以在设置中退出登录，返回引导页重新选择模式。

## 构建

### Android

```bash
cd app/
./gradlew :androidApp:assembleDebug
# 产物: androidApp/build/outputs/apk/debug/androidApp-debug.apk
```

### iOS

业务 framework 由 core 模块经 KMP cocoapods 集成自动编译（Xcode 构建脚本阶段调用
`:core:syncFramework`），渲染器使用 vendored 的 OpenKuiklyIOSRender 2.21.0
（`iosApp/Vendor/KuiklyUI-2.21.0`，已 gitignore；重建方式：
`cd ~/Documents/GitHub/KuiklyUI && git worktree add <项目>/app/iosApp/Vendor/KuiklyUI-2.21.0 2.21.0`）。

```bash
cd app/iosApp
xcodegen generate          # 仅 project.yml 变更后需要
pod install                # 仅 Podfile 变更后需要
xcodebuild -workspace iosApp.xcworkspace -scheme iosApp \
  -sdk iphonesimulator -destination 'platform=iOS Simulator,name=iPhone 17 Pro' build

# UI 冒烟测试(引导页 → 各模式 Guest 页跳转)
xcodebuild -workspace iosApp.xcworkspace -scheme iosApp \
  -sdk iphonesimulator -destination 'platform=iOS Simulator,name=iPhone 17 Pro' test
```

### 鸿蒙

KMP 业务 so 使用 Kuikly 定制 Kotlin 工具链（2.0.21-KBA-010）单独编译：

```bash
cd app/
OHOS_SDK_HOME=/Applications/DevEco-Studio.app/Contents/sdk/default/openharmony \
  ./gradlew -c settings.ohos.gradle.kts :core:linkDebugSharedOhosArm64
# 产物: core/build/bin/ohosArm64/sharedDebugShared/libshared.so (+ libshared_api.h)
```

宿主壳工程（DevEco / hvigor）：

```bash
export PATH="/Applications/DevEco-Studio.app/Contents/tools/node/bin:$PATH"
export DEVECO_SDK_HOME=/Applications/DevEco-Studio.app/Contents/sdk
cd app/ohosApp
ohpm install
/Applications/DevEco-Studio.app/Contents/tools/hvigor/bin/hvigorw assembleHap \
  --mode module -p product=default -p buildMode=debug --no-daemon
# 产物: entry/build/default/outputs/default/entry-default-unsigned.hap
```

更新业务 so 后同步到宿主：

```bash
cp core/build/bin/ohosArm64/sharedDebugShared/libshared.so ohosApp/entry/libs/arm64-v8a/
cp core/build/bin/ohosArm64/sharedDebugShared/libshared_api.h \
  ohosApp/entry/src/main/cpp/thirdparty/biz_entry/
```

### 微信小程序

miniApp 壳工程（Kotlin/JS 渲染宿主）依赖 `render-web/{base,miniapp}` 源码模块
（vendored 自 KuiklyUI 2.21.0 的 core-render-web，官方同样以源码方式集成）：

```bash
cd app/
./gradlew :core:packLocalJSBundleDebug        # 业务 bundle → core/build/dist/js/developmentExecutable/ai_baby.js
./gradlew :miniApp:jsMiniAppDevelopmentWebpack # 渲染宿主 → miniApp/dist/lib + 业务 bundle → miniApp/dist/business
```

产物都在 `miniApp/dist/`，用微信开发者工具打开该目录即可运行：

```bash
/Applications/wechatwebdevtools.app/Contents/MacOS/cli open \
  --project /Users/heyong/RustroverProjects/ai_baby/app/miniApp/dist
# 首次使用需先扫码登录开发者工具: .../cli login
```

构建 release：`./gradlew :core:packLocalJSBundleRelease :miniApp:jsMiniAppProductionWebpack`

## 后端

仓库层当前为 Stub 实现（返回空数据）。后续接入 `../backend/` REST API 只需替换 Stub 实现。
