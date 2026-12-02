"""Build the tileable host rock, rubble and boundary rock, plus the travel stone."""
from pathlib import Path
from random import Random
from math import sin, cos, pi, hypot
from PIL import Image, ImageDraw

TEXTURES = Path(__file__).resolve().parents[2] / "src/main/resources/assets/inspiration/textures"


def tile(name, color):
    image = Image.new("RGB", (16, 16))
    image.putdata([color(x, y) for y in range(16) for x in range(16)])
    image.save(TEXTURES / "block" / (name + ".png"))


def tinted(base, variation):
    return tuple(max(0, min(255, round(channel + k * variation)))
                 for channel, k in zip(base, (0.82, 0.96, 1.1)))


def generate():
    rng = Random(619)
    grain = [[rng.randrange(-4, 5) for x in range(16)] for y in range(16)]
    def rock(x, y):
        slope = 2*pi*(x+2*y)/16
        sheet = sin(slope + .7*cos(2*pi*x/16))
        shade = 6*sheet + 3*cos(2*pi*(x-y)/16) + grain[y][x]
        if -.92 < sheet < -.74:
            shade -= 5
        return tinted((46, 49, 65), shade)
    tile("abyssal_stone", rock)

    centers = [(1,2), (7,0), (12,4), (4,7), (9,9), (15,11), (4,14)]
    def rubble(x, y):
        distances = []
        for i, (cx, cy) in enumerate(centers):
            dx, dy = (x-cx+8)%16-8, (y-cy+8)%16-8
            distances.append((hypot(dx*.82, dy), dx, dy, i))
        distances.sort()
        d, dx, dy, i = distances[0]
        gap = distances[1][0] - d
        light = -14 if gap < .65 else (8 if gap < 1.6 and dx+dy < 0 else -1)
        return tinted((50, 51, 68), light - dy*.8 + i%3 + grain[y][x]*.65)
    tile("abyssal_cobblestone", rubble)

    def crust(x, y):
        fault = (y + round(1.3*sin(2*pi*x/16) + .7*cos(2*pi*(x+y)/8))) % 6
        return tinted((36, 34, 47), (-12, -6, 8, 3, -2, 0)[fault] + grain[y][x])
    tile("hardened_bedrock", crust)

    gem = Image.new("RGBA", (16,16))
    pen = ImageDraw.Draw(gem)
    pen.polygon([(2,8),(6,3),(11,2),(14,5),(13,10),(9,14),(4,13),(2,11)], fill="#252136")
    pen.polygon([(3,8),(6,4),(11,3),(13,5),(12,10),(9,13),(4,12)], fill="#55506d")
    pen.polygon([(3,8),(6,4),(11,3),(9,5),(6,6),(5,9)], fill="#888099")
    pen.polygon([(5,9),(8,5),(11,5),(12,7),(9,11),(6,12)], fill="#29233f")
    pen.line([(6,10),(6,8),(9,5),(11,6),(10,8),(8,10),(7,10)], fill="#aa87e0")
    pen.line([(7,8),(9,6),(10,6)], fill="#f2d6fd")
    pen.point((8,8), fill="#65c5d5")
    gem.save(TEXTURES/"item/abyss_teleport_stone.png")


if __name__ == "__main__":
    generate()
