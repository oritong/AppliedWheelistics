# 资源致谢与许可说明

《应用轮椅学》（Applied Wheelistics）采用 **Choco Mocha Multi-License**（全文见 `LICENSE`），按内容分项授权：

- **源代码**（`.java`、构建脚本等）：**MIT License**
- **游戏内贴图、模型与资产**（`assets/` 目录下的游戏内资产，不含宣传美术）：**CC BY-NC 4.0**（署名 `oritong`、非商业使用；附整合包例外条款，须严格遵守 `LICENSE` 第 4 条禁止网盘分发规则）
- **封面图、Logo、3D 渲染图、角色/兽设美术及一切宣传媒体**：**All Rights Reserved（禁止复制、下载、再分发、修改、描图、搬运、他用或用于 AI 训练）**
- **编译成品 `.jar` 与整合包分发规则**：见 `LICENSE` 第 4 条

## 人物角色

角色“是哦里冻喵”的定制模型作者为 **CCB**，遵循 [VRM Public License 1.0](https://vrm.dev/licenses/1.0/) 及模型附带的许可条款。模型须署名，使用者限定为是哦里冻喵本人且为非营利使用，允许修改模型，禁止转发、公开分享、转卖原模型或修改版，并且不附带保证。

> © CCB。本模型为「是哦里冻喵」定制，仅限是哦里冻喵本人使用；禁止转发、发群、公开分享、转卖（含改色、改动后的版本）。

本项目依据已确认的授权，仅随模组非商业发布与展示提供含角色的**静态合成 PNG 成图**。成图对 VRM 授权作出署名，且受 `LICENSE` 第 3 条 **All Rights Reserved** 保护，不得单独出售、复制、搬运、二改或另行转发角色资产。本项目没有再分发 `.vrm`、独立角色贴图或 Blender 场景文件，也不得将 `.vrm`、角色贴图及 `.blend` 源文件收入仓库或模组包。

## 环境贴图与场景

Blender 场景为本项目原创，轮椅几何与贴图取样依据为用户提供的轮椅模型资源。照明使用 [Poly Haven Studio Small 08](https://polyhaven.com/a/studio_small_08)，作者 Sergej Majboroda，使用 1K HDRI 版本，遵循 [Poly Haven License](https://polyhaven.com/license) 与 [CC0 1.0](https://creativecommons.org/publicdomain/zero/1.0/)。封面场景未使用外部受限 3D 资产或原版游戏贴图。

## 标题与 16×16 图标

英文标题 `APPLIED` / `WHEELISTICS` 使用 Blockbench 插件 [Minecraft Title Generator](https://ewanhowell.com/plugins/minecraft-title-generator/) 1.10.5（作者 Ewan Howell）原生文本生成器与内置 `Minecraft Ten` 标题字形制作，表面材质全部采用插件内置程序化渐变色与 `Bevel` 倒角叠加，未引入外部受限贴图或第三方商业字体，并通过插件原生 `Render` 模式 2× 抗锯齿透明输出。

`textures/gui/red_button.png` 严格对照任务提供的红按钮参考图，以整数像素坐标逐像素原创绘制为原生 16×16 RGBA 图标（扁圆银灰金属底座 + 立体扁平顶圆柱形大红按钮，严格二值透明 Alpha 0/255），归属游戏内贴图与资产，遵循 `LICENSE` 第 2 条 **CC BY-NC 4.0**。

说明：原 16×16 二维轮椅物品贴图已废止移除，轮椅物品在模组中直接复用 3D 轮椅模型渲染。

## 宣传成图清单（All Rights Reserved）

- `docs/cover_16x10.png`（源件 `outputs/cover_16x10.png`）：3200×2000 横版正式封面成图。
- `outputs/cover_1x1_hires.png`：2048×2048 方形高清母版（本地保留原图）。
- `src/main/resources/logo.png`（源件 `outputs/logo.png`）：由方形高清母版降采样生成的 256×256 模组内置封面图标。

源 `.vrm`、人物贴图、`.blend` 与本地渲染脚本仅用于本地制作，不属于仓库或模组包构建内容。
