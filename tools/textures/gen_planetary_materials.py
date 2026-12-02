"""Build the planetary alloy, its precursors, and the two process fluid buckets."""
import json
import math

from PIL import Image, ImageDraw

from gen_molten_plasma_fluid import BASE_DIR, BLOCK_DIR, ITEM_DIR, is_liquid
from recolor import luminance, mix, remap


def lattices():
    source = Image.open(ITEM_DIR / "resonant_mind_lattice.png")
    for name, dark, mid, light in (
        ("fire_bathed_mind_lattice", (157, 51, 29), (255, 153, 52), (255, 244, 176)),
        ("ice_bathed_mind_lattice", (67, 97, 191), (123, 228, 248), (242, 255, 255)),
    ):
        lattice = remap(source, dark, light)
        draw = ImageDraw.Draw(lattice)
        draw.line((3, 5, 7, 2), fill=mid)
        draw.line((8, 13, 12, 10), fill=mid)
        for x, y in ((7, 1), (13, 5), (2, 10), (7, 7)):
            draw.point((x, y), fill=light)
        lattice.save(ITEM_DIR / f"{name}.png")


def alloy():
    metal = remap(Image.open(BASE_DIR / "netherite_ingot.png"), (32, 36, 63), (171, 194, 222))
    draw = ImageDraw.Draw(metal)
    draw.line([(3, 9), (5, 9), (7, 8), (8, 7), (11, 6)], fill="#d29965")
    draw.point((6, 8), fill="#ffe3ab")
    draw.point((9, 5), fill="#d1f5ff")
    metal.save(ITEM_DIR / "planetary_alloy.png")

    billet = Image.new("RGBA", (16, 16))
    draw = ImageDraw.Draw(billet)
    draw.polygon([(2, 8), (4, 6), (9, 3), (12, 3), (14, 5), (13, 10),
                  (7, 13), (3, 13), (1, 11)], fill="#342634")
    draw.polygon([(2, 8), (9, 4), (12, 4), (13, 5), (7, 9), (3, 10)], fill="#966f70")
    draw.polygon([(2, 9), (5, 10), (6, 12), (3, 12), (2, 11)], fill="#6f4f58")
    draw.polygon([(7, 10), (13, 6), (12, 9), (7, 12)], fill="#543c49")
    draw.line([(5, 8), (7, 8), (8, 6), (11, 5)], fill="#f1b475")
    draw.line([(7, 11), (9, 10), (10, 10)], fill="#be764a")
    draw.point((3, 8), fill="#d1b8ac")
    billet.save(ITEM_DIR / "planetary_alloy_billet.png")

    plate = Image.new("RGB", (16, 16), "#33394f")
    draw = ImageDraw.Draw(plate)
    draw.rectangle((1, 1, 14, 14), fill="#566077", outline="#77859a")
    draw.line([(1, 14), (14, 14), (14, 1)], fill="#42475d")
    draw.ellipse((4, 4, 11, 11), fill="#36425e", outline="#8592a6")
    draw.line([(3, 10), (5, 10), (7, 9), (9, 7), (12, 6)], fill="#e4b074")
    draw.line([(3, 11), (6, 11), (8, 10), (10, 8), (12, 7)], fill="#80574b")
    draw.point((6, 6), fill="#b8d5e9")
    draw.point((6, 10), fill="#ffe7aa")
    plate.save(BLOCK_DIR / "planetary_alloy_block.png")


def frigid_ice():
    img = Image.new("RGB", (16, 16), "#89bddd")
    draw = ImageDraw.Draw(img)
    # Facets cross the edges to avoid a panel seam when ice blocks touch.
    for fill, polygon in (
        ("#a1cfe5", [(0, 0), (6, 0), (2, 7), (0, 8)]),
        ("#cee8eb", [(5, 0), (12, 0), (9, 5), (2, 8)]),
        ("#77a6cf", [(14, 0), (15, 0), (15, 5), (11, 11), (8, 12)]),
        ("#b4dceb", [(0, 8), (6, 5), (2, 13), (0, 15)]),
        ("#a1cfe5", [(3, 15), (8, 11), (7, 15)]),
        ("#d3eaf1", [(10, 15), (13, 10), (15, 9), (15, 12)]),
    ):
        draw.polygon(polygon, fill=fill)
    draw.line([(1, 10), (4, 7), (8, 5), (10, 3)], fill="#effaff")
    draw.line([(4, 7), (4, 5), (5, 3)], fill="#d3edf0")
    draw.line([(6, 15), (9, 12), (10, 10)], fill="#bbdcea")
    img.save(BLOCK_DIR / "frigid_ice.png")


def bucket(name, dark, light):
    img = Image.open(BASE_DIR / "water_bucket.png").convert("RGBA")
    pixels = list(img.getdata())
    shades = sorted({p for p in pixels if is_liquid(p)}, key=luminance)
    colors = {p: (*mix(dark, light, i / (len(shades) - 1)), 255) for i, p in enumerate(shades)}
    img.putdata([colors.get(p, p) for p in pixels])
    img.save(ITEM_DIR / f"{name}_bucket.png")


def molten_texture(name, size, flowing):
    colors = ["#633a4b", "#814454", "#9d5456", "#c2755f", "#e4a06d", "#ffe2a0"]
    frames = 8
    strip = Image.new("RGB", (size, size * frames))
    for frame in range(frames):
        for y in range(size):
            for x in range(size):
                phase = 2 * math.pi * frame / frames
                u, v = 2 * math.pi * x / 16, 2 * math.pi * y / 16
                if flowing:
                    v -= phase
                wave = math.sin(u + 2 * v + 1.8 * math.sin(v + phase))
                vein = math.sin(2 * u - v - 0.7 * math.cos(u - phase))
                intensity = max(0, min(5, int((wave * 0.65 + vein * 0.35 + 1) * 3)))
                strip.putpixel((x, frame * size + y), tuple(bytes.fromhex(colors[intensity][1:])))
    target = BLOCK_DIR / f"molten_planetary_alloy_{name}.png"
    strip.save(target)
    target.with_suffix(".png.mcmeta").write_text(
        json.dumps({"animation": {"frametime": 4, "interpolate": True}}, indent=2) + "\n", encoding="utf-8")


if __name__ == "__main__":
    lattices()
    alloy()
    frigid_ice()
    bucket("molten_planetary_alloy", (108, 61, 73), (255, 212, 140))
    bucket("supercooled_water", (64, 139, 180), (205, 255, 255))
    molten_texture("still", 16, False)
    molten_texture("flowing", 32, True)
