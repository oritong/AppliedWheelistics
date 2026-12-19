# 资源致谢与许可说明

《应用轮椅学》（Applied Wheelistics）源代码及本文件未列为例外的项目资源按 GPL-3.0-or-later 许可。角色成图例外见下文。

## 人物角色

角色“是哦里冻喵”的定制模型作者为 **CCB**，遵循 [VRM Public License 1.0](https://vrm.dev/licenses/1.0/) 及模型附带的许可条款。模型须署名，使用者限定为是哦里冻喵本人且为非营利使用，允许修改模型，禁止转发、公开分享、转卖原模型或修改版，并且不附带保证。

> © CCB。本模型为「是哦里冻喵」定制，仅限是哦里冻喵本人使用；禁止转发、发群、公开分享、转卖（含改色、改动后的版本）。

本项目依据已确认的授权，仅随模组非商业发布与展示提供含角色的**静态合成 PNG 成图**。成图对 VRM 授权作出署名，并不得单独用于出售或另行转发角色资产。除上述许可范围外，使用者应另行取得授权。

`outputs/cover_16x10.png`、`outputs/cover_1x1_hires.png`、`outputs/logo.png` 及复制至 `docs/cover_16x10.png` 与模组根目录 `logo.png` 的同一静态成图不适用本项目 GPL 许可，不得从中推导出角色、服装及其独立贴图的使用权。本项目没有再分发 VRM、独立角色贴图或 Blender 场景文件，也不得将 `.vrm`、角色贴图及 `.blend` 源文件收入仓库或模组包。

## 环境贴图与场景

Blender 场景为本项目原创，轮椅几何与贴图取样依据为用户提供的轮椅模型资源。照明使用 [Poly Haven Studio Small 08](https://polyhaven.com/a/studio_small_08)，作者 Sergej Majboroda，使用 1K HDRI 版本，遵循 [Poly Haven License](https://polyhaven.com/license) 与 [CC0 1.0](https://creativecommons.org/publicdomain/zero/1.0/)。封面场景未使用外部受限 3D 资产或原版游戏贴图。

## 标题与 16×16 图标

英文标题 `APPLIED` / `WHEELISTICS` 使用 Blockbench 插件 [Minecraft Title Generator](https://ewanhowell.com/plugins/minecraft-title-generator/) 1.10.5（作者 Ewan Howell）原生文本生成器与内置 `Minecraft Ten` 标题字形制作，表面材质全部采用插件内置程序化渐变色与 `Bevel` 倒角叠加，未引入外部受限贴图或第三方商业字体，并通过插件原生 `Render` 模式 2× 抗锯齿透明输出。

`outputs/textures/gui/red_button.png` 严格对照任务提供的红按钮参考图（`AppliedWheelistics_assets/reference/red_button_ref.png`），以整数像素坐标逐像素原创绘制为原生 16×16 RGBA 图标（扁圆银灰金属底座 + 立体扁平顶圆柱形大红按钮，严格二值透明 Alpha 0/255）。随同保留的 `outputs/pixel_art_source.json` 记录了完整色板与 16×16 像素网格。

说明：原 16×16 二维轮椅物品贴图已按用户审查意见废止并移除，轮椅物品在模组中改为直接复用 3D 轮椅模型渲染。除角色成图外，标题与 `red_button.png` 按 GPL-3.0-or-later 许可。

## 文件交付清单

- `outputs/cover_16x10.png`：3200×2000 横版正式封面成图（OTTO 冲刺主题 + Blockbench `mctitle` 标题）。
- `outputs/cover_1x1_hires.png`：2048×2048 方形高清母版（保留原图不删）。
- `outputs/logo.png`：由方形高清母版降采样生成的 256×256 模组内置封面图标。
- `outputs/title_mctitle.png`（2039×636）与 `outputs/title_mctitle_square.png`（2048×2048）：透明背景 3D 英文标题叠加图；`outputs/Applied_Wheelistics_minecraft_title.bbmodel` 为 Blockbench Minecraft Title 源项目文件。
- `outputs/textures/gui/red_button.png`：16×16 RGBA 严格二值透明红按钮 GUI 贴图（附 `outputs/red_button_preview_640.png`、`outputs/pixel_art_preview.png` 及 `outputs/pixel_art_source.json`）。
- `outputs/cover_preview_16x10.png`（1600×1000）与 `outputs/cover_preview_1x1.png`（768×768）：封面快速预览图。

源 VRM、人物贴图、`.blend` 与本地渲染脚本仅用于本地制作，不属于仓库或模组包构建内容。
