"""Generate the five ore overlays and their material sprites on the local abyssal stone."""
import sys
from pathlib import Path
from zipfile import ZipFile

from PIL import Image

from recolor import remap


ROOT = Path(__file__).resolve().parents[2]
TEXTURES = ROOT / "src/main/resources/assets/inspiration/textures"
NICKEL = ((62, 56, 44), (228, 214, 171))
MITHRIL = ((35, 57, 87), (189, 241, 255))
MEMORY = ((68, 40, 90), (248, 197, 252))


def read_sprite(jar, name):
    with jar.open(f"assets/minecraft/textures/{name}.png") as source:
        return Image.open(source).convert("RGBA")


def ore_sprite(stone, deepslate, vanilla, palette):
    overlay = Image.new("RGBA", stone.size)
    for y in range(stone.height):
        for x in range(stone.width):
            mineral = vanilla.getpixel((x, y))
            if mineral != deepslate.getpixel((x, y)):
                overlay.putpixel((x, y), mineral)
    if palette is not None:
        overlay = remap(overlay, *palette)
    return Image.alpha_composite(stone, overlay)


def generate(jar_path):
    with ZipFile(jar_path) as jar:
        stone = Image.open(TEXTURES / "block/abyssal_stone.png").convert("RGBA")
        deepslate = read_sprite(jar, "block/deepslate")
        for mineral, template, palette in (
            ("copper", "copper", None),
            ("nickel", "iron", NICKEL),
            ("diamond", "diamond", None),
            ("mithril", "emerald", MITHRIL),
            ("memory_crystal", "lapis", MEMORY),
        ):
            vanilla = read_sprite(jar, f"block/deepslate_{template}_ore")
            result = ore_sprite(stone, deepslate, vanilla, palette)
            result.save(TEXTURES / f"block/abyss_{mineral}_ore.png")
        for name, template, palette in (
            ("raw_nickel", "raw_iron", NICKEL),
            ("raw_mithril", "raw_gold", MITHRIL),
            ("mithril_ingot", "iron_ingot", MITHRIL),
            ("memory_crystal", "amethyst_shard", MEMORY),
        ):
            result = remap(read_sprite(jar, f"item/{template}"), *palette)
            result.save(TEXTURES / f"item/{name}.png")


if __name__ == "__main__":
    if len(sys.argv) > 1:
        source = Path(sys.argv[1])
    else:
        source = next((ROOT / "build/moddev/artifacts").glob("neoforge-*-client-extra-*.jar"))
    generate(source)
