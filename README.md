# Applied Wheelistics

![Applied Wheelistics](docs/cover_16x10.png)

[**中文说明**](#中文说明) | [**English Description**](#english-description)

---

## 中文说明

**应用轮椅学（Applied Wheelistics）** 是基于 **Applied Energistics 2**、**GeckoLib 4** 与 **Choco Mocha Core** 开发的跨版本轮椅机动模组，支持平地疾跑骑行、通电 ME 线缆吸附爬墙、加速卡提速、断电弹飞与趣味模式切换。

- **Mod ID**: `applied_wheelistics`
- **包名**: `com.oritong.applied_wheelistics`
- **当前分支**: `1.21.x`（Minecraft `1.21.1` / NeoForge `21.1.0+`）

### 版本分支

| 分支 | Minecraft | 加载器 | 构建基线 | 兼容范围 | Java |
| --- | --- | --- | --- | --- | --- |
| `1.21.x`（默认） | `1.21.1` | NeoForge | `21.1.265` | `[21.1.0,)` | Java 21 |
| `1.20.x` | `1.20.1` | Forge | `47.2.0` | `[47.1.0,)` | Java 17 |

### 前置依赖

| 模组 | `1.21.x`（NeoForge） | `1.20.x`（Forge） |
| --- | --- | --- |
| [Choco Mocha Core](https://github.com/oritong/ChocoMochaCore) | `[1.0.0, 2.0.0)` | `[1.0.0, 2.0.0)` |
| [Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2) | `[19.0.0, 20.0.0)` | `[15.0.0, 16.0.0)` |
| [GeckoLib](https://github.com/bernie-g/geckolib) | `[4.6, 5)` | `[4.2, 5)` |

### 核心功能

- **平地疾跑机动**：正常模式下平地移动速度与原版疾跑一致；支持通过加速卡（最多 4 张）同时提升平地与线缆上的移动速度。
- **ME 线缆吸附与爬墙**：接触有电的 AE2 ME 线缆时自动吸附并沿线缆高速巡航，支持整椅横转攀爬竖直线缆，在线缆上移动期间消耗少量 AE 能量。
- **高速断电弹飞**：在线缆高速行驶时若网络突然断电，轮椅会将玩家沿行进方向弹飞；玩家在空中保持爬行动作直至撞击地面，按飞行速度扣除生命值（最少保留 1 点生命，落水不误扣血）。
- **坐骑栏与快捷插卡**：骑行时按 `E` 打开坐骑栏放入加速卡，也可手持 AE2 加速卡潜行右键轮椅直接插入；左键敲击轮椅 3 下可收回为物品并保留已安装的加速卡数量。
- **红色模式按钮（邦友的酒）**：坐骑栏右侧红色按钮循环切换 3 种形态：`正常模式` → `邦友的酒（不旋转）` → `邦友的酒（旋转）` → `正常模式`。
- **3D 物品渲染**：轮椅物品直接复用实体 3D GeckoLib 模型渲染。

### 操作与配置

- **基础操作**：右键放置 / 上车、`E` 打开坐骑栏、`空格` 脱离 ME 线缆、`潜行` 下车、手持加速卡 `潜行 + 右键` 快捷插卡、左键敲击 3 下收回物品。
- **配置文件（`config/applied_wheelistics.json`）**：
  - `rotatePlayerOnVerticalCable`（默认 `true`）：爬竖直线缆时玩家模型是否随轮椅一起横转（可关闭以兼容其他角色渲染模组）。
  - `cableEnergyPerTick`（默认 `0.5`）：沿 ME 线缆移动时每 tick 消耗的 AE 能量。
  - `ejectionSpeedThreshold`（默认 `0.55`）：断电触发高速弹飞的速度阈值。

### 构建方法

1. 确保本地已安装 **Java 21**，并在 `libs/` 或同级目录 `../ChocoMochaCore/build/libs/` 准备好 `chocomocha_core-neoforge-1.21.1-1.0.0.jar`。
2. 在仓库根目录执行：

```bash
./gradlew test build
```

构建产物位于 `build/libs/`。

### 许可与素材声明

本项目采用 **Choco Mocha Multi-License**，完整条款详见 [LICENSE](LICENSE)：

- **源代码**：采用 **MIT License** 开源。
- **游戏内贴图、模型与资产**：采用 **CC BY-NC 4.0**（署名 `oritong`，非商业使用；附整合包例外条款，须严格遵守禁止网盘分发规则）。
- **封面图、Logo 及一切宣传媒体**：`src/main/resources/logo.png` 与 `docs/cover_16x10.png` 含定制角色形象 **「是哦里冻喵」© CCB**，保留所有权利（**All Rights Reserved**），禁止未经书面许可复制、下载、再分发、修改、描图、搬运或用于 AI 训练。完整素材来源与授权说明见 [ASSETS_CREDITS.md](ASSETS_CREDITS.md)。
- **编译成品 `.jar` 与整合包分发规则**：允许收录于 CurseForge 及其他非 CurseForge 整合包平台或随整合包直接分发，但**严禁上传或通过任何网盘分发**，详见 [LICENSE](LICENSE) 第 4 条。

---

## English Description

**Applied Wheelistics** is a cross-version wheelchair mobility mod built on **Applied Energistics 2**, **GeckoLib 4**, and **Choco Mocha Core**, featuring sprint-speed ground riding, energized ME cable attachment and vertical climbing, speed card upgrades, power-cut ejection, and toggleable ride styles.

- **Mod ID**: `applied_wheelistics`
- **Package**: `com.oritong.applied_wheelistics`
- **Current Branch**: `1.21.x` (Minecraft `1.21.1` / NeoForge `21.1.0+`)

### Branches

| Branch | Minecraft | Loader | Build Baseline | Supported Range | Java |
| --- | --- | --- | --- | --- | --- |
| `1.21.x` (default) | `1.21.1` | NeoForge | `21.1.265` | `[21.1.0,)` | Java 21 |
| `1.20.x` | `1.20.1` | Forge | `47.2.0` | `[47.1.0,)` | Java 17 |

### Dependencies

| Mod | `1.21.x` (NeoForge) | `1.20.x` (Forge) |
| --- | --- | --- |
| [Choco Mocha Core](https://github.com/oritong/ChocoMochaCore) | `[1.0.0, 2.0.0)` | `[1.0.0, 2.0.0)` |
| [Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2) | `[19.0.0, 20.0.0)` | `[15.0.0, 16.0.0)` |
| [GeckoLib](https://github.com/bernie-g/geckolib) | `[4.6, 5)` | `[4.2, 5)` |

### Features

- **Sprint-Speed Ground Riding**: Moves at vanilla sprint speed on flat ground; up to 4 AE2 Speed Cards boost both ground and ME cable speed.
- **ME Cable Snapping & Vertical Climbing**: Automatically attaches to powered AE2 ME cables for high-speed transit, rotates horizontally to climb vertical cable columns, and draws a small amount of AE power while moving.
- **High-Speed Power-Cut Ejection**: Losing AE power at high speed launches the rider forward in a crawling (`SWIMMING`) pose until hitting the ground, dealing speed-scaled impact damage while always preserving at least 1 HP (water landings safely cancel impact damage).
- **Mount Inventory & Quick Upgrade**: Press `E` while riding to open the 4-slot Speed Card inventory, or sneak-right-click the wheelchair with an AE2 Speed Card to insert it directly; left-clicking the wheelchair 3 times packs it back into an item while preserving installed cards.
- **Red Style Button**: Cycles through 3 ride modes in the mount screen: `Wheelchair` → `Bangyou's Bounce` → `Bangyou's Bounce Spin` → `Wheelchair`.
- **3D Item Rendering**: The wheelchair item directly reuses the entity's 3D GeckoLib model.

### Controls & Configuration

- **Controls**: Right-click to place / mount, `E` for card inventory, `Jump` to detach from ME cables, `Sneak` to dismount, `Sneak + Right-click` with a Speed Card to quick-insert, left-click 3 times to pick up.
- **Configuration (`config/applied_wheelistics.json`)**:
  - `rotatePlayerOnVerticalCable` (default `true`): Rotates the riding player model along with the wheelchair on vertical cables (toggleable for compatibility with player model mods).
  - `cableEnergyPerTick` (default `0.5`): AE energy consumed per tick while moving along ME cables.
  - `ejectionSpeedThreshold` (default `0.55`): Minimum speed threshold to trigger power-cut ejection.

### Building

1. Make sure **Java 21** is installed and `chocomocha_core-neoforge-1.21.1-1.0.0.jar` is available in `libs/` or `../ChocoMochaCore/build/libs/`.
2. Run from the repository root:

```bash
./gradlew test build
```

Output JARs are generated in `build/libs/`.

### License & Artwork Notice

This project is distributed under the **Choco Mocha Multi-License** (see [LICENSE](LICENSE) for full terms):

- **Source Code**: Licensed under the **MIT License**.
- **In-Game Textures & Assets**: Licensed under **CC BY-NC 4.0** (attribution to `oritong`, non-commercial; includes a Modpack Exception subject to Section 4).
- **Cover Art, Logo & Promotional Media**: **All Rights Reserved**. The cover renders (`src/main/resources/logo.png` and `docs/cover_16x10.png`) depict the custom character **"是哦里冻喵" © CCB** and may not be copied, redistributed, edited, re-uploaded, or used for AI training without prior written permission. See [ASSETS_CREDITS.md](ASSETS_CREDITS.md) for full asset provenance.
- **Compiled `.jar` & Modpack Distribution**: Modpack inclusion (CurseForge, non-CurseForge platforms, or direct bundling) is permitted strictly provided that the modpack is **not** hosted on or distributed through any cloud drive (see [LICENSE](LICENSE) Section 4).
