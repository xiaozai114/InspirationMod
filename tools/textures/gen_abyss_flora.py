"""Draw the Abyss trees and hanging light vines at Minecraft's native 16×16 scale."""

from pathlib import Path
from random import Random

from PIL import Image, ImageDraw

OUTPUT = Path(__file__).resolve().parents[2] / "src/main/resources/assets/inspiration/textures/block"
BARK = ["#201e30", "#312b3d", "#443848", "#594657", "#715569", "#896d78"]
WOOD = ["#3b3245", "#4d4055", "#5e4e63", "#705d73", "#836e82", "#95808f"]


def bark():
    image = Image.new("RGB", (16, 16), BARK[2])
    rng = Random(86341)
    columns = [3, 2, 1, 2, 4, 3, 2, 1, 1, 3, 4, 3, 2, 1, 2, 3]
    for y in range(16):
        for x, shade in enumerate(columns):
            index = max(0, min(5, shade + rng.choice([-1, 0, 0, 0, 1])))
            image.putpixel((x, y), rgb(BARK[index]))
    draw = ImageDraw.Draw(image)
    for x, y, height in [(3, 2, 5), (7, 9, 5), (12, 1, 7), (0, 4, 4)]:
        draw.line([(x, y), (x, y + height - 2), (x - 1, y + height - 1)], BARK[1])
        draw.line([(x + 1, y + 1), (x + 1, y + height - 2)], BARK[4])
    return image


def rgb(hex_color):
    return tuple(bytes.fromhex(hex_color[1:]))


def end_grain():
    image = Image.new("RGB", (16, 16), BARK[1])
    rng = Random(17403)
    for y in range(16):
        for x in range(16):
            edge = min(x, y, 15 - x, 15 - y)
            radius = max(abs(x - 7.2), abs(y - 8.0))
            ring = int(radius + 0.13 * abs(x - y)) % 3
            shade = [2, 4, 3][ring] + rng.choice([0, 0, 0, -1])
            color = WOOD[shade] if edge >= 2 else BARK[2 + rng.randrange(2)]
            image.putpixel((x, y), rgb(color))
    draw = ImageDraw.Draw(image)
    draw.line([(2, 3), (4, 5), (5, 5)], WOOD[1])
    draw.line([(13, 12), (12, 11), (11, 11)], WOOD[1])
    return image


def planks():
    image = Image.new("RGB", (16, 16))
    rng = Random(7405)
    for row, seam in enumerate([4, 12, 7, 1]):
        for x in range(16):
            for y in range(4):
                base = [4, 3, 3, 1][y]
                shade = max(0, base + rng.choice([-1, 0, 0, 0, 1]))
                if x == seam:
                    shade = 1 if y < 3 else 0
                image.putpixel((x, row * 4 + y), rgb(WOOD[shade]))
        draw = ImageDraw.Draw(image)
        start = (seam + 3) % 12
        draw.line([(start, row * 4 + 2), (start + 2, row * 4 + 2)], WOOD[2])
    return image


def sprite(rows, palette):
    assert len(rows) == 16 and all(len(row) == 16 for row in rows)
    image = Image.new("RGBA", (16, 16))
    for y, row in enumerate(rows):
        for x, char in enumerate(row):
            if char != ".":
                image.putpixel((x, y), (*rgb(palette[char]), 255))
    return image


def leaves():
    # Tile small pointed blue-green leaves around diagonal twig shadows.
    rows = [
        "211.2342121.4321", "3244.322.3445432", "24532111.2344321", "134211233212222.",
        "123..34532211.23", ".211.24321233454", "234322211.234432", "3454321.23212221",
        "2343221.34532.12", "1211.21225432211", "21.234321232.233", "1.3454322122.345",
        "2123443211.23443", "2212221121.23221", ".23432.234321.21", "124321.345432.12",
    ]
    return sprite(rows, dict(zip("12345", ["#13272f", "#203c44", "#2e5058", "#436a70", "#5e8585"])))


def sapling():
    return sprite([
        "................", "...........ac...", "..........cba...", "......bc..bd....",
        ".....bacc.b.....", "......cbbdb.....", "...acca..d..acc.", "....bbcc.dbacb..",
        ".....abbddeb....", "..cbb...ee......", "...caa..de..bc..", "....bad.decbab..",
        "......dedeabb...", ".......ee.......", "......edee......", ".....ee..ed.....",
    ], {"a": "#638b8a", "b": "#345961", "c": "#213b49", "d": "#5d495d", "e": "#362f44"})


def vine(tip):
    palette = dict(zip("1234567", ["#142c3b", "#264653", "#3c6672", "#609397",
                                   "#75bdbe", "#96ded7", "#d3f7de"]))
    rows = [
        ".......23.......", "......23..2.....", "......23.32.....", "...32.2332......",
        "....32332.......", ".....232...2....", "......23..32....", ".......2322.....",
        "........23......", "....32..23......", ".....3232.......", "......232.......",
        ".......23.......", ".......23..2....", ".......2332.....", ".......23.......",
    ]
    if tip:
        rows[7:] = [
            "......232.......", ".....23343......", ".....245543.....", ".....456654.....",
            ".....467764.....", "......5665......", ".......65.......", ".......4........",
            "................",
        ]
    return sprite(rows, palette)


if __name__ == "__main__":
    OUTPUT.mkdir(parents=True, exist_ok=True)
    for name, image in {
        "abyss_log": bark(), "abyss_log_top": end_grain(), "abyss_planks": planks(),
        "abyss_leaves": leaves(), "abyss_sapling": sapling(),
        "hanging_light_vines": vine(True), "hanging_light_vines_plant": vine(False),
    }.items():
        image.save(OUTPUT / f"{name}.png")
