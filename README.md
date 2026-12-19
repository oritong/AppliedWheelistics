# Applied Wheelistics（应用轮椅学）

![Applied Wheelistics Cover](docs/cover_16x10.png)

基于 **Applied Energistics 2**、**GeckoLib 4** 与 **Choco Mocha Core** 的《应用轮椅学》模组（当前分支：`1.21.x` / Minecraft 1.21.1 / NeoForge 21.1+）。

## 核心特性

- **平地疾跑机动**：正常平地骑行速度与原版疾跑一致；支持通过加速卡（最多 4 张）双向提速。
- **AE2 ME 线缆吸附与爬墙**：接触有电的 AE2 ME 线缆自动吸附高速巡航，支持整椅横转攀爬竖直线缆（配置文件可切换玩家是否随轮椅横转），运行期间消耗少量 AE 能量。
- **高速断电弹飞**：在线缆高速行驶时若网络突然断电，玩家将沿行进方向被弹飞并保持爬行动作直至落地，按飞行速度扣除生命值（最少保留 1 点生命）。
- **坐骑栏与快捷插卡**：骑行时按 `E` 打开坐骑栏（最多 4 张 AE2 加速卡），或手持加速卡潜行右键轮椅直接插入；左键敲击轮椅 3 下可收回物品并保留已安装的加速卡数量。
- **红色模式按钮（邦友的酒）**：坐骑栏右侧红色按钮循环切换 3 种形态：`正常模式` → `邦友的酒（不旋转）` → `邦友的酒（旋转）` → `正常模式`。
- **3D 物品渲染**：轮椅物品直接复用实体 3D GeckoLib 模型渲染。

## 构建说明

需要 **Java 21**，执行：

```bash
./gradlew test build
```

若 `libs/` 中未放置 `chocomocha_core-neoforge-1.21.1-1.0.0.jar`，构建脚本会自动读取同级目录 `../ChocoMochaCore/build/libs/` 中的核心库 JAR。

## 许可与资源声明

本项目采用 **Choco Mocha Multi-License**（完整条款见 [LICENSE](LICENSE)）：

- **源代码**：MIT License
- **游戏内贴图、模型与资产**：CC BY-NC 4.0（含整合包例外条款，须严格遵守禁止通过网盘分发的规则）
- **封面图、Logo 及一切宣传媒体**：All Rights Reserved（禁止未经书面许可的复制、修改、搬运或用于 AI 训练）
- **编译成品 `.jar` 与整合包分发规则**：见 [LICENSE](LICENSE) 第 4 条；第三方资源致谢与角色署名见 [ASSETS_CREDITS.md](ASSETS_CREDITS.md)
