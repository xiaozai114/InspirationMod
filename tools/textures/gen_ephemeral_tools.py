"""Render the smithing template and two ephemeral alloy tool heads."""
from PIL import Image

from gen_jade_steel_tools import ITEM_DIR, Style, convert, draw_sparkles
from gen_jade_steel_upgrade_template import GEM_COLORS, PLATE_COLORS, load_vanilla


def tools():
    alloy = Style(hue=274, saturation_base=0.18, saturation_scale=0.42, value_scale=1.08)
    for part, flecks in (("sword", [(12, 4), (8, 7)]), ("pickaxe", [(8, 3), (13, 7)])):
        source = Image.open(ITEM_DIR / f"exp_{part}.png").convert("RGBA")
        source.putdata([convert(pixel, alloy) for pixel in source.getdata()])
        draw_sparkles(source, flecks)
        source.save(ITEM_DIR / f"ephemeral_alloy_{part}.png")


def template():
    source = load_vanilla(None)
    palette = [(38, 34, 47), (62, 55, 70), (83, 77, 88), (104, 99, 110), (132, 124, 136),
               (100, 55, 151), (182, 124, 224), (245, 217, 255)]
    colors = {old: (*new, 255) for old, new in zip(PLATE_COLORS + GEM_COLORS, palette)}
    source.putdata([colors.get(pixel, pixel) for pixel in source.getdata()])
    source.save(ITEM_DIR / "ephemeral_alloy_upgrade_template.png")


if __name__ == "__main__":
    tools()
    template()
