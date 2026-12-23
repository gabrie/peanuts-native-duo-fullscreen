<p align="center">
  <img src="app/images/logo.svg" alt="Peanuts Native" width="128">
</p>

<h1 align="center">Peanuts Native — Duo 全屏 Fork</h1>

<p align="center">
  在安卓双屏掌机上原生运行 Nintendo Switch 游戏，下屏有实时 companion。
</p>

<p align="center">
  <img alt="status" src="https://img.shields.io/badge/release-0.2.2.14-brightgreen">
  <img alt="license" src="https://img.shields.io/badge/license-GPL--3.0--or--later-blue">
  <img alt="platform" src="https://img.shields.io/badge/platform-Android%2013%2B-green">
</p>

> **中文** | [English](README.en.md)

> [!NOTE]
> 这是 Peanuts Native 的一个 fork，针对 Retroid Pocket Duo 系列调校（在 Duo Lite Plus 上开发验证，其下屏是 4:3 的 1280×960 面板）。与任天堂无关。原版的全部内容——原理、需要的东西、上手、设置、companion、常见问题——见本页最后链接的原版 README。本页只讲这个 fork 在原版之上多出来的东西。

## 这个 fork 的额外功能

### 4:3 下屏全屏 companion

原版把 companion 显示在一个对话框主题的窗口里，在下屏上四周留有边距。这个 fork 让 companion 铺满整个下屏：

- companion 的 Presentation 改用全屏主题（`Theme_DeviceDefault_NoActionBar_Fullscreen`），不再是默认对话框主题，没有对话框边距。
- 窗口布局为 `MATCH_PARENT` × `MATCH_PARENT` 并设置 `setDecorFitsSystemWindows(false)`，companion 页面直达面板每一条边。
- `layoutInDisplayCutoutMode` 设为 `LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS`，companion 也能画进屏幕挖孔区域，不会被避开挖孔而留黑边。

在 Duo Lite Plus 上，适配到 1280×960 的 companion 就能把整块 4:3 下屏边到边铺满，没有黑边、没有内嵌边框。

### Retroid Duo 震动支持

Duo 的内置手柄把自己报告成外置 USB 设备（"Retroid Pocket Controller"），原版因此把它当外置手柄，震动到不了掌机自己的马达。这个 fork：

- 按名字识别 Retroid 自家手柄（`retroidOwn`），归类为掌机内置手柄，和原版对 AYN「Odin Controller」的特殊处理同理。
- 震动强度倍率按 Duo 的马达调高：弱 / 中 / 强分别为游戏震动的 **1.5 倍 / 2 倍 / 2.5 倍**，原版是 0.5 / 1 / 1.5 倍。关闭档不变。

### 新增支持的游戏

在原版支持列表之上，这个 fork 新增：

| 游戏 | Title ID | 版本 | 新增内容 |
| --- | --- | --- | --- |
| 勇者斗恶龙 建造者 2（港版） | `01001C500E72E000` | 1.7.3 | 全新的游戏 profile：港版和欧美版（`010042000A986000`）在原版都没有 profile。在 Duo Lite Plus 上调通并验证，包括捕获首次启动时 shader 库缺失的 6 个运行时 GLSLC shader。 |
| 女神异闻录 5 皇家版（亚版） | `01004B10157F2000` | 1.0.2 | 加入本 fork 的发布游戏列表（`nxGames` / `release/release-titles.txt`，198 → 200 个），并补了首个 kit 版本记录，亚版在 fork 构建中开箱支持。 |
| 勇者斗恶龙 XI S：寻觅逝去的时光 – Definitive Edition | `01006C300E9F0000` | 1.0.3 | 在原版 1.0.4 之外补登记 1.0.3 更新（v196608）。1.0.3 的模块与 1.0.4 完全相同，同一套 profile 和配 1.0.3 的 companion 都能用；不补登记时游戏会被报 "wrong version" 拒绝。 |

### Unreal Engine 4.18 启动崩溃修复

勇者斗恶龙 XI S 启动时崩在游戏自己的断言 `PSO CommandMemory OOM Event`。根因在宿主：整个程序快照被塞进每条 BindProgram 记录里（约 280 字节，写在游戏自己的命令内存中），而 UE4.18 的 PSO 命令池是按原生 24 字节记录定的大小，录管线绑定时池子撑爆。本 fork 把快照移到宿主侧去重池，记录恢复 24 字节，与 NVN 原生 BindProgram 命令一致。这修的是 UE4.18 游戏的通用问题，不只是勇者斗恶龙 XI S。

### 基线与版本

本 fork 基于原版 dev 线（0.2.2.12 dev 基线），不是原版最后一个正式版；当前构建为 **0.2.2.14**。和原版一样，APK 不捆绑任何 companion，companion 以 `.dsmod.zip` 单独安装。

## 原版项目

其余一切——完整功能表、支持游戏表、安装、设置、companion 系统、常见问题、致谢与许可——都是原版的。原版 README 在这里：

**[igawa6/peanuts-native — 原版 README](https://github.com/igawa6/peanuts-native#readme)**
