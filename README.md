<p align="center">
  <img src="app/images/logo.svg" alt="Peanuts Native" width="128">
</p>

<h1 align="center">Peanuts Native — Duo 全屏分支版本</h1>

<p align="center">
  在安卓双屏掌机上原生运行 Nintendo Switch 游戏，下屏有实时伴随程序。
</p>

<p align="center">
  <img alt="status" src="https://img.shields.io/badge/release-0.2.3.10-brightgreen">
  <img alt="license" src="https://img.shields.io/badge/license-GPL--3.0--or--later-blue">
  <img alt="platform" src="https://img.shields.io/badge/platform-Android%2013%2B-green">
</p>

> **中文** | [English](README.en.md)

> [!NOTE]
> 这是 Peanuts Native 的一个分支版本，针对 Retroid Pocket Duo 系列调校（在 Duo Lite Plus 上开发验证，其下屏是 4:3 的 1280×960 面板）。与任天堂无关。原版的全部内容——原理、需要的东西、上手、设置、伴随程序、常见问题——见本页最后链接的原版 README。本页只讲这个分支版本在原版之上多出来的东西。

## 这个分支版本的额外功能

### 4:3 下屏全屏伴随程序

原版把伴随程序显示在一个对话框主题的窗口里，在下屏上四周留有边距。这个分支版本让伴随程序铺满整个下屏：

- 伴随程序的显示窗口（Presentation）改用全屏主题（`Theme_DeviceDefault_NoActionBar_Fullscreen`），不再是默认对话框主题，没有对话框边距。
- 窗口布局为 `MATCH_PARENT` × `MATCH_PARENT` 并设置 `setDecorFitsSystemWindows(false)`，伴随程序页面直达面板每一条边。
- `layoutInDisplayCutoutMode` 设为 `LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS`，伴随程序也能画进屏幕挖孔区域，不会被避开挖孔而留黑边。

在 Duo Lite Plus 上，适配到 1280×960 的伴随程序就能把整块 4:3 下屏边到边铺满，没有黑边、没有内嵌边框。Duo、Duo Lite 的 4:3 屏幕同样支持。

### Retroid Duo 震动支持

Duo 的内置手柄把自己报告成外置 USB 设备（"Retroid Pocket Controller"），原版因此把它当外置手柄，震动到不了掌机自己的马达。这个分支版本：

- 按名字识别 Retroid 自家手柄（`retroidOwn`），归类为掌机内置手柄，和原版对 AYN「Odin Controller」的特殊处理同理。
- 震动强度倍率按 Duo 的马达调高：弱 / 中 / 强分别为游戏震动的 **1.5 倍 / 2 倍 / 2.5 倍**，原版是 0.5 / 1 / 1.5 倍。关闭档不变。震动支持 DUO 三款机器（Duo、Duo Lite、Duo Lite Plus）。

### 显示名、设置页中文、官方下屏启动页、手机编译修复（0.2.3.4–0.2.3.10）

- **显示名**：应用内标题改 **Peanut Duo**，副标题显示完整四段版本号（不再写死 Peanuts Native、不再截成三段）；桌面图标名 Peanuts Duo。
- **companion 设置页中文**：设置页由宿主引擎生成，SETTINGS / BACK / OFF / ON 改为设置 / 返回 / 关 / 开，对全部 companion 生效。
- **官方下屏启动页**：游戏启动、companion 页面出来前，下屏显示官方启动页（游戏封面大图居中 + 游戏名 + Starting the companion + 进度条 + 与上屏一致的奶油色漂移背景），不自创等待页。
- **手机上编译（Prepare/build）修复**：上游 0.2.3 改 Java 包名后，打包仍用旧预编译 `libnxpack.so`，JNI 符号对不上，0.2.3.3–0.2.3.9 手机编译全坏；0.2.3.10 重编该库并加构建防旧检查（stage 库旧了构建直接报错）。规矩：以后出版本必查手机编译，更新上游必查 stage 预编译库与 JNI 符号。实机真正跑一次手机 Prepare/build 尚未验证。
- **Thor / 4:3 规矩**：伴随程序判断是不是 Thor——Thor 保持官方原 8:7 下屏，其他机器适配 4:3，自动切换（见下表说明）。

### 汉化适配过的游戏

下面是全部做过下屏汉化 / 适配的游戏（名词按游戏官方中文）。下屏适配规矩（2026-12-31 定）：**判断是不是 Thor——Thor 保持官方原 8:7 下屏（1240×1080），其他机器适配 4:3（1280×960）**，伴随程序按面板比例自动切换，不用手动选；Thor 实机尚未验证。「原版是否支持」指原版 igawa6/peanuts-native 是否支持该游戏的这个版本 / 地区版：

| 游戏 | Title ID | 版本 | 原版 | 适配 / 汉化 |
| --- | --- | --- | --- | --- |
| [最终幻想 共鸣（亚版）](https://github.com/gabrie/Peanuts-Native-Companion-FF-Resonance-CN) | `0100B8A026F14000` | 1.0.1 | 是 | 下屏全部界面中文化（地图 / 队伍 / 道具 / 任务 / 图鉴 / 日志），文本与字体运行时读游戏文件；亚版编号适配、Lite 下屏布局。 |
| [超级马力欧兄弟 惊奇](https://github.com/gabrie/Peanuts-Native-Companion-Mario-Wonder-CN) | `010015100B514000` | 1.2.1 | 是 | 界面标签全部汉化，课程名 / 世界名读游戏官方中文，1280×960 满屏适配。 |
| [塞尔达传说 智慧再现](https://github.com/gabrie/Peanuts-Native-Companion-Echoes-of-Wisdom-CN) | `01008CF01BAAC000` | 1.1.0 | 是 | 官方伴随程序画布与布局适配 1280×960；文字读游戏本地化，游戏切中文即中文显示。 |
| [塞尔达传说 旷野之息](https://github.com/gabrie/Peanuts-Native-Companion-Breath-of-the-Wild-CN) | `01007EF00011E000` | 1.9.0 | 是 | 下屏汉化，名词对照游戏官方简中，自带中文字体图集，1280×960 适配。 |
| [塞尔达传说 王国之泪](https://github.com/gabrie/Peanuts-Native-Companion-Tears-of-the-Kingdom-Wild-CN) | `0100F2C0115B6000` | 1.4.3 | 是 | 下屏汉化，中文美术包（物品名 / 图标）并入同一 zip，1280×960 适配。 |
| [女神异闻录 5 皇家版（亚版）](https://github.com/gabrie/Peanuts-Native-Companion-P5R-CN) | `01004B10157F2000` | 1.0.2 | 否 | 本分支版本把亚版加入发布游戏列表开箱支持；伴随程序适配亚版编号并全汉化（界面、地点、日期、物品 / 技能 / 人格面具名）；2026-12-31 加 Thor 判断（Thor 原 8:7、其他 4:3，cn7 包）。 |
| [勇者斗恶龙 建造者 2（港版）](https://github.com/gabrie/Peanuts-Native-Companion-DQB2-CN) | `01001C500E72E000` | 1.7.3 | 否 | 本分支版本新增港版游戏档案并调通验证（含捕获 6 个缺失的运行时 GLSLC 着色器）；伴随程序由官方欧版适配港版并汉化，2026-12-31 移植官方 1.0.1 的 HP 超上限修复（1.0.4），Gabrie 实机确认可正常使用。 |
| [勇者斗恶龙 XI S](https://github.com/gabrie/Peanuts-Native-Companion-DQ11S-CN) | `01006C300E9F0000` | 1.0.3 | 否 | 本分支版本补登记 1.0.3（模块与 1.0.4 相同，不补会被报 "wrong version"）；2026-12-31 基于官方 1.1.0 完成适配与汉化（1.1.2）：动态文本读游戏简中文本表、中文字体、Thor 判断 / 4:3 适配，触摸操作默认关（触摸会写存档，先备份）；Gabrie 实机确认可用。 |
| [宝可梦传说 阿尔宙斯](https://github.com/gabrie/Peanuts-Native-Companion-Pokemon-Arceus-CN) | `01001F5010DFA000` | 1.1.1 | 是 | 下屏全屏汉化：宝可梦名 / 道具 / 招式等走游戏官方简中文本表，硬编码界面字符串按官方用词翻译。 |
| [星之卡比 探索发现](https://github.com/gabrie/Peanuts-Native-Companion-Kirby-FL-CN) | `01004D300C5AE000` | 1.1.0 | 是 | 下屏全屏汉化：关卡 / 任务 / 复制能力等走游戏官方简中文本表；修复原伴随程序下屏不跟随（holder 在线程栈映射读被拒，pipe 兜底读）与字体三处 bug。 |
| [集合啦！动物森友会](https://github.com/gabrie/Peanuts-Native-Companion-Animal-Crossing-CN) | `01006F8002326000` | 3.0.3 | 是 | 官方 1.0.1 适配并汉化（1.0.2，含 3 个 DLC）；实机启动 / 下屏尚未验证。 |
| [圣兽之王（港版）](https://github.com/gabrie/Peanuts-Native-Companion-UnicornOverlord-CN) | `010054B01AD92000` | 1.05 | 否 | 2026-12-31 新增：本分支版本补齐港版登记五处（发布列表 / nxGames / 游戏目录 / kit 等，kit 捆入 APK）开箱支持；伴随程序由官方美版（`010069401ADB8000`）适配港版并全汉化（1.0.4，动态名字读游戏简中表、防剧透、头像表港版偏移修复），Thor 判断 / 4:3 适配；Gabrie 实机确认基本可用。任务页点任务 / 取消固定会写存档，先备份。 |
| [节奏天国 奇迹之星](https://github.com/gabrie/Peanuts-Native-Companion-Rhythm-Kingdom-Groove-CN) | `0100D9F01D474000` | 1.0.0 | 是 | 2026-12-31 新增：官方伴随程序适配并全汉化（1.0.2，英文全在图片里、按原尺寸颜色重绘中文，名词查游戏官方简中），Thor 判断 / 4:3 适配，不写存档；Gabrie 实机确认可用。 |
| [女神异闻录 4 黄金版](https://github.com/gabrie/Peanuts-Native-Companion-P4G-CN) | `010062B01525C000` | 1.0.2 | 是 | 2026-12-31 新增：官方伴随程序适配并全汉化（1.0.9，标签 / 动态名字 / 说明全中文，名词查游戏官方简中；去掉官方「游戏语言必须设英语」的限制，中文下直接进下屏），Thor 判断 / 4:3 适配；Gabrie 实机确认看上去正常。触摸会写存档（用治疗道具 / 换装备 / 换人格面具直接作用于运行中的游戏），先备份。 |

### Unreal Engine 4.18 启动崩溃修复

勇者斗恶龙 XI S 启动时崩在游戏自己的断言 `PSO CommandMemory OOM Event`。根因在宿主：整个程序快照被塞进每条 BindProgram 记录里（约 280 字节，写在游戏自己的命令内存中），而 UE4.18 的 PSO 命令池是按原生 24 字节记录定的大小，录管线绑定时池子撑爆。本分支版本把快照移到宿主侧去重池，记录恢复 24 字节，与 NVN 原生 BindProgram 命令一致。这修的是 UE4.18 游戏的通用问题，不只是勇者斗恶龙 XI S。

### 下屏底部黑条修复（0.2.2.15）

问题：全部游戏下屏最下面有一条黑条，浅色背景（阿尔宙斯、卡比）最明显。实测窗口 frame 本身吃满 1280×960，不是窗口没吃满；下屏有一条 48px 高的系统导航栏（NavigationBar2），黑条就是它占的底部区域。根因在 `CompanionPresentation`：`layoutInDisplayCutoutMode=ALWAYS` 只改了 `getAttributes()` 返回的对象、没调 `setAttributes()`，改动根本没送到 WindowManager——Lite+ 上 `dumpsys window` 里这个窗口的属性没有 `layoutInDisplayCutoutMode=always`，代码里看着有、运行时没有。

解决：照 `CompanionScreen.edgeToEdge` 的写法 `setAttributes(a)` 真正生效；再加 `FLAG_LAYOUT_NO_LIMITS`（整屏、导航栏之下，照 `BottomScreen`）、导航栏/状态栏颜色设透明、根布局消费 window insets 不留底部 padding。禁区不变：不加 `insetsController.hide(systemBars)`（0.2.2.3 加过，下屏伴随程序直接没了）。

注意：上面四样（`setAttributes`、`FLAG_LAYOUT_NO_LIMITS`、导航栏/状态栏透明、根布局消费 insets）是 2026-12-23 一次一起上的，Gabrie 实机确认黑条消失，但哪一样是决定性的**尚未隔离验证**——没有逐样单独开关测过。以后改这块别凭猜删任何一样；要删先逐样隔离实测。

### fuzz 定时任务失败修复（2026-12-23）

问题：fuzz 定时任务（run 51308341984，黑条提交 0ddba67）失败，两个 harness 报新 finding，与黑条改动无关，是解析器对损坏文件的拒绝不干净：

1. `nup`：大 zstd 文件流式读取时，截断的 zstd 帧由 `ZstdFile.read` 抛 `EOFError`，不是代码只接的 `ZstdError`，逃出了声明的拒绝 `nup.Error`。解决：`packer/nup.py` 流式读同时接 `EOFError`，转成 `nup.Error`。
2. `shader_split`：`scan_blob` 扫到 NARC 容器时 `cra.narc_members` 抛 `cra.Error` 没人接（声明的拒绝是 `red()` 的 `[RED]` SystemExit）；且截断的 NARC 头/BTAF/成员表会抛 `struct.error`，`cra.undo` 解包损坏成员也会抛非 `cra.Error`。解决：`packer/shader_split.py` 把 `cra.Error` 转 `red()`；`packer/cra.py` 对截断 NARC/MMMM/LZ 成员和 LZ4/zstd 解包失败统一抛 `cra.Error`。

验证：本地 atheris 同款引擎复现两个 finding，修后 nup、shader_split 各跑 180 秒干净，其余四个 harness（nacp、nso、romfs、uepak）各 180 秒也干净。CI 的 3 个 error 是两个 harness 的 `::error` 加 runner 的 exit code 注解。未把 crash 输入加进 `packer/fuzz/corpus/`（连接器推不了二进制文件），回归靠下一次定时 fuzz。

### 改包名与原版共存（0.2.2.16）

问题：本分支版本与原版 Peanut 包名相同（`dev.nxnative.android.peanuts`）、签名不同，安装时提示冲突，必须先删掉原版才能装，反之亦然。

解决：构建时加 `-PnxAppId=duo -PnxLabel="Peanuts Duo"`，包名变为 `dev.nxnative.android.duo`、显示名 **Peanuts Duo**，与原版并排安装、互不冲突。完整构建参数：`-PnxApp=peanuts -PnxAppId=duo -PnxLabel="Peanuts Duo" -PnxVersion=0.2.2.16 -PnxKits=remote -PnxKitsBundled=01004B10157F2000 -PnxPackStage=<stage>`。APK 不捆绑伴随程序。

注意：新包名是全新应用，旧数据不自动迁移。首次打开 Peanuts Duo 要重新导入 keys/固件、重新添加游戏、伴随程序重新 Install 一遍；TF 卡 `Peanut Roms` 里的游戏包是外部文件，不受影响，不用重编译。旧包名数据目录手动拷贝未实测，不保证可用。

### DQXI 在 0.2.2.16 复发崩溃（0.2.2.17 修）

问题：0.2.2.16 跑《勇者斗恶龙 XI S》1.0.3 启动即崩，日志断言 `NVNPipeline.cpp:21 PSO CommandMemory OOM Event`，与 0.2.2.14 修过的是同一个。

根因：不是新包名、数据目录或 shader 包。0.2.2.15/0.2.2.16 从 Ubuntu 本地 `dm/` 布局的共享树编译，那棵树没有本仓库 `engine/gfx/nvn/nvn_record.c` 里的 BindProgram 快照 slab 修复（提交 `c4746e4ff`）：快照仍内联在游戏命令内存的记录里（约 280 字节），UE4.18 的 PSO 命令池被撑爆。修复只进了仓库、没同步到本地构建树，本地与 GitHub 对比时只核了关键文件、漏了这一处。

解决：把 slab 修复逐字移植到本地 `dm/gfx/nvn/hle_nvn.c`（diff 与 `c4746e4ff` 同为 47 行增、3 行删），记录恢复 24 字节，出 0.2.2.17（包名、显示名、其余构建参数同 0.2.2.16，pack stage 用环境变量 `NX_PACK_STAGE=<stage 目录>`）。教训：本地构建前必须逐项核对仓库里全部宿主修复都在本地树里，不能只抽查。

### P5R 亚版 kit 捆入 APK 进 main（0.2.2.18）

问题：女神异闻录 5 皇家版亚版的 build kit 没有任何 release 发布，必须捆进 APK（构建参数 `-PnxKitsBundled=01004B10157F2000`）；但实现它的代码（`app/build.gradle` 的 `-PnxKitsBundled` 开关、`Kits.java` 的 `bakedKit()`）只在 Ubuntu 旧本地树里、从未进本仓库 main。从 main 编译时该参数被静默忽略，kit 不会捆进去，P5R 亚版就没法构建。

解决：把这两处移植进 main（`app/build.gradle` +18 行、`Kits.java` +30/-2 行），在 Ubuntu 的 main 本地份上编译 0.2.2.18（包名 `dev.nxnative.android.duo`、显示名 Peanuts Duo、不捆绑伴随程序、P5R kit 在 `assets/kits/bundled/`），Gabrie 实机验证通过（DQXI 不崩、P5R kit 正常）后提交。规矩自此：peanutduo 在 Ubuntu 上只能有一份源码、必须与 GitHub 当前 main 一致；改动先在 Ubuntu 同步 main 后改、编译、Gabrie 测通过、再提交 GitHub，禁止本地树与仓库各改各的。

### 基线与版本

本分支版本基于原版开发线，已合并上游 0.2.3；当前构建为 **0.2.3.10**（2026-12-31）。和原版一样，APK 不捆绑任何伴随程序，伴随程序以 `.dsmod.zip` 单独安装。

## Supported games

支持游戏的完整列表见 [supported-games.md](peanuts-docs/players/supported-games.md)。

## 存档同步注意

用同步工具同步存档文件夹时，排除这些临时文件：`*.lock`、`*.work`、`*.new`、`*.pend1`、`.*.copying`。

## 致谢与许可

贡献者名单见 [CONTRIBUTORS.md](peanuts-docs/project/CONTRIBUTORS.md)，功能表见 [CONTRIBUTORS.md#features](peanuts-docs/project/CONTRIBUTORS.md#features)。The project is licensed GPL-3.0-or-later.

### peanuts workflow Tests 失败修复（2026-12-26）

问题：main 的 peanuts workflow 自 2026-12-23 起连续失败，挂在 Tests (tests) 步骤，与 0.2.3 合并无关。本地按 CI 同款复现（Python 3.14、PN_TABLES_REQUIRED=1、243 个 tests/test_*.py），10 个失败，两个根因：

1. 本分支 README 精简成中文分支说明后，缺了原版测试要求 README 必须带的内容：Supported games 标题与支持游戏表链接、贡献者页链接、许可句、存档同步排除的临时文件名。解决：中英 README 补上这几段（见上），不恢复原版全文。
2. CI runner 的 JDK 21 把 `new URL(String)` 弃用警告在测试的 `-Werror` 下变错误，6 个 JVM 测试编译不过。解决：app 代码 15 处 `new URL(x)` 改 `URI.create(x).toURL()`。

### game-lane / protected-files startup_failure（2026-12-26 查清，非代码问题）

问题：PR #2（merge-upstream-023）上 game-lane 与 protected-files 两个 workflow 以 startup_failure 失败，零 job；同一文件 pull_request 事件的 run 正常（protected-files success、game-lane 的 Game rules 因 base 不是 dev 而 skipped）。两个 workflow 文件与上游 igawa6 逐字一致，上游同两个 workflow 的 pull_request_target run 同样 startup_failure。

根因：GitHub 自 2026-12-02 起在公开仓库默认拦截 pull_request_target 事件（workflow execution protections），被拦的 run 在启动前终止，结论 startup_failure、零 job。这两个 workflow 正是靠 pull_request_target 拿写 token 给 PR 打标签、评论、关受保护文件的 PR，所以中招；与本分支代码、0.2.3 合并都无关。

解法（仓库设置层，代码层改不了）：仓库 Settings → Actions → Policies 建一条 Active 的 event policy，target 这两个 workflow 文件，allow pull_request_target（连同文件用的其他事件一起列，policy 是 allowlist，漏列会拦别的事件）。不改代码的原因：改成 pull_request 会让 fork PR 的 token 变只读，打标签/评论/关 PR 全部失效，且与上游分叉、下次合并冲突；上游同样中招，等上游或仓库 policy 解决。在 policy 建好前，这两个红叉可以忽略，不影响合并与出包。

### 游戏页 companion 本地安装与删除恢复（0.2.3.2 / 0.2.3.3）

问题：上游 0.2.3 把每个游戏页 Companion 区的「Install from file」行拿掉了，游戏页只剩在线下载 companion；删除当前游戏 companion 的入口也从游戏页拿掉，只剩设置 › App › Companions 页右上角垃圾桶的删除模式。本地 `.dsmod.zip`（如汉化适配包）没法在游戏页直接装、删。

解决：保留上游在线下载和设置页入口，在游戏页 Companion 区恢复两行——「Install from file」走现有 KitFile 文件选择、限本游戏安装 `.dsmod.zip`（0.2.3.2，Gabrie 实机确认入口在）；「Remove companion」装了才显示，点开走原确认框删当前游戏 companion，删完行自动隐藏、companion 行刷新（0.2.3.3）。改动三文件：`CompanionSection.java` 加两行、`KitImportUi.java` 加 `pickCompanion()` / `removeCompanion()`、`KitRows.java` 的 `companion()` 返回实例并加 `reload()` 供装/删后刷新。

### 圣兽之王港版登记、Peanut Duo 显示名、设置页中文、官方下屏启动页、手机编译修复（2026-12-31，0.2.3.4–0.2.3.10）

问题与解决，逐项：

1. **圣兽之王港版（亚版）显示不支持**：游戏档案 `games/010054B01AD92000/`（1.05 / v262144）已在仓库里，但登记缺了五处——`release/release-titles.txt`、`app/gradle.properties` 的 nxGames、`release/games.tsv`、游戏目录（`release/games.json` + `app/src/main/res/raw/peanuts_games.json` + `peanuts-docs/players/supported-games.md`）、kit 文件，app 因此报不支持。解决：五处补齐（新增 `kits/games/010054B01AD92000.tsv`，kit 1.0.0；目录用 `scripts/games_catalog.py` 重新生成，共 200 个游戏，顺带恢复目录里缺失的勇者斗恶龙建造者 2 港版与女神异闻录 5 皇家版亚版条目）。港版 kit 无远程 release，构建时与 P5R 亚版一样用 `-PnxKitsBundled=01004B10157F2000,010054B01AD92000` 捆入 APK。Gabrie 实机确认游戏与 companion 适配正常。
2. **左上角仍显示 Peanuts Native 与旧版本号**：标题在 `MainActivity.java` 写死 "Peanuts Native"，副标题走 build 标识且四段版本号被截成三段。解决：标题改 "Peanut Duo"，副标题直接用完整 `BuildConfig.VERSION_NAME`；`AboutPage.java`、`SettingsPage.java`、`BottomPanel.java` 同步。桌面图标名仍是 Peanuts Duo（构建 label），未动。
3. **companion 设置页 SETTINGS / BACK 英文**：设置页由 peanutduo 引擎 `engine/peanuts/rt/mods/mod_settings.cpp` 生成、写死英文，不在 companion 包里。解决：SETTINGS→设置、`< BACK`→`< 返回`、默认 OFF/ON→关/开，对全部 companion 的设置页生效。运行时 "UPDATE EDEN DUO" 更新提示与 "OFFSET DEBUG" 调试页仍是英文（运行时英文字体，改中文会空白），未动。
4. **下屏启动页与官方不一致、底色洋红**：companion 窗口接管后、模块页面出来前显示的是自创等待页（黑底 / waiting for the host），官方 0.2.3 下屏是游戏封面大图居中 + 游戏名 + Starting the companion + 进度条 + 奶油色漂移背景；第一版修复又因 `CompanionPresentation` 没调 `Themes.apply()`，`pn_bg` 主题属性解析成洋红。解决：不自创，等待状态直接用官方 `StartView`（封面按 TitleID 从图标目录读、与 GameScreen 同源，游戏名、Starting the companion、进度动画、与上屏一致的漂移背景），`CompanionPresentation` 建页前 `Themes.apply()`；companion 页面出来后隐藏启动页、停动画、恢复黑底。开发读数仅在宿主有值时显示。
5. **手机上编译（Prepare/build）全部失败**：上游 0.2.3 把 Java 包名从 `dev.nxnative.android` 改成 `dev.peanuts.app`，合并后打包仍从 stage 拷 2026-12-22 的旧预编译 `libnxpack.so`（不在源码里、合并代码不会自动重编），其 JNI 符号还是旧包名 `Java_dev_nxnative_android_PackNative_init0`，与新类名对不上，一调 `PackNative.init0` 就 `UnsatisfiedLinkError`；0.2.3.3–0.2.3.9 所有游戏的手机端编译全坏（游戏运行与 companion 不受影响），0.2.2.9 因包名还是旧的反而可以。构建没拦下是因为 `app/build.gradle` 对 stage 其他库都有防旧检查，唯独 libnxpack 没有。解决：用当前源码 `packer/android/dm_pack.c` 重编 stage 的 libnxpack（stage 是本机构建产物、不进仓库）；`app/build.gradle` 新增 `nxPackNxpackCheck`，从本树 `dm_pack.c` 提取全部 `Java_*` JNI 符号、要求 stage 的 libnxpack 全部导出，缺一构建直接报错（已双向实测：新库构建成功、换回旧库构建失败并报缺三个新符号）。0.2.3.10 已装 Lite+，拆包验新符号齐、旧符号 0、不捆绑 companion、双 kit 内置都在；实机真正跑一次手机 Prepare/build 尚未验证。规矩自此：以后出版本必查手机编译；更新上游必查 stage 预编译库与 JNI 符号（清单已写 Engram 20261231-001）。

## 原版项目

其余一切——完整功能表、支持游戏表、安装、设置、伴随程序系统、常见问题、致谢与许可——都是原版的。原版 README 在这里：

**[igawa6/peanuts-native — 原版 README](https://github.com/igawa6/peanuts-native#readme)**
