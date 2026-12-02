"""Render the three cooler casings at the native 16-pixel block resolution."""
from PIL import Image, ImageDraw

from gen_void_energy import BLOCK_DIR


def casing(frame, steel, rim):
    img = Image.new("RGB", (16, 16), frame)
    g = ImageDraw.Draw(img)
    g.rectangle((1, 1, 14, 14), fill=steel)
    g.line([(1, 14), (1, 1), (14, 1)], fill=rim)
    g.rectangle((2, 2, 13, 13), outline=frame)
    for xy in ((2, 2), (13, 2), (2, 13), (13, 13)):
        g.point(xy, fill=rim)
    return img


def render(name, tier, frame, steel, rim, refrigerant):
    body = casing(frame, steel, rim)
    front = body.copy()
    g = ImageDraw.Draw(front)
    g.rectangle((3, 3, 12, 11), fill=frame)
    # A vertical frost crystal behind the inspection window.
    for segment in ([(7, 4), (7, 10)], [(4, 5), (9, 10)], [(4, 9), (9, 4)]):
        g.line(segment, fill=refrigerant)
    g.point((7, 7), fill=(234, 255, 255))
    for i in range(tier):
        g.point((5 + 2 * i, 12), fill=refrigerant)
    front.save(BLOCK_DIR / f"{name}_front.png")

    side = body.copy()
    g = ImageDraw.Draw(side)
    for y in (4, 7, 10):
        g.rectangle((3, y, 12, y + 1), fill=frame)
        g.line((5, y, 11, y), fill=rim)
    g.line((3, 4, 3, 10), fill=refrigerant)
    side.save(BLOCK_DIR / f"{name}_side.png")

    top = body.copy()
    g = ImageDraw.Draw(top)
    g.ellipse((3, 3, 12, 12), fill=frame, outline=rim)
    for arc in ([(5, 6), (7, 5), (8, 7)], [(10, 6), (10, 8), (8, 9)],
                [(8, 11), (6, 10), (7, 8)], [(4, 8), (5, 9), (7, 7)]):
        g.line(arc, fill=steel)
    g.rectangle((7, 7, 8, 8), fill=refrigerant)
    top.save(BLOCK_DIR / f"{name}_top.png")


if __name__ == "__main__":
    render("cooler", 1, "#293947", "#8799a2", "#c2d0d4", "#a6e6ee")
    render("energized_cooler", 2, "#192e49", "#456b96", "#8ab4cf", "#56cff3")
    render("high_energy_cooler", 3, "#231e3b", "#51496c", "#9c89b8", "#7ff8ff")
