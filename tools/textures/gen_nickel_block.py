"""镍块贴图：拿原版铁块当形状模板，换成镍的配色。

铁块是「四象限 + 边缘高光」的整块金属质感，镍块沿用同一套明暗关系，
只把颜色换成 palettes.py 里 nickel 的暗→亮两端，因此和镍锭看起来是同一族。
用法：
    python tools/textures/gen_nickel_block.py
"""

from pathlib import Path

from PIL import Image

from palettes import MATERIAL_COLORS
from recolor import remap

ROOT = Path(__file__).resolve().parents[2]
OUTPUT = ROOT / "src/main/resources/assets/inspiration/textures/block/nickel_block.png"
TEMPLATE = Path("assets/minecraft/textures/block/iron_block.png")


def main():
    template_path = Path(__file__).resolve().parent / "vanilla" / "iron_block.png"
    if not template_path.exists():
        raise SystemExit(
            f"缺少模板 {template_path}：从 NeoForge 的 client-extra 包里解出\n"
            "  assets/minecraft/textures/block/iron_block.png 放到 tools/textures/vanilla/"
        )
    dark, light = MATERIAL_COLORS["nickel"]
    remap(Image.open(template_path), dark, light).save(OUTPUT)
    print(f"written {OUTPUT}")


if __name__ == "__main__":
    main()
