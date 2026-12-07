# -*- coding: utf-8 -*-
"""
Generate Android launcher icons (minSdk 26 / Android 8+) from SVG layers.

Output:
  res/mipmap-{density}/ic_launcher.png            legacy square icon
  res/mipmap-{density}/ic_launcher_round.png      legacy round icon
  res/mipmap-{density}/ic_launcher_foreground.png adaptive foreground (108dp)
  res/mipmap-{density}/ic_launcher_background.png adaptive background  (108dp)
  res/mipmap-anydpi-v26/ic_launcher.xml           adaptive icon descriptor
  res/mipmap-anydpi-v26/ic_launcher_round.xml
  play_store_icon.png                             512x512 for Google Play
  preview.png                                     visual showcase
"""

import os
import cairosvg
from PIL import Image, ImageDraw

ROOT = os.path.dirname(os.path.abspath(__file__))
SVG_DIR = os.path.join(ROOT, "svg")
RES_DIR = os.path.join(ROOT, "res")

# density -> (legacy icon px, adaptive layer px)
DENSITIES = {
    "mdpi":    (48,  108),
    "hdpi":    (72,  162),
    "xhdpi":   (96,  216),
    "xxhdpi":  (144, 324),
    "xxxhdpi": (192, 432),
}

BG_SVG = os.path.join(SVG_DIR, "ic_launcher_background.svg")
FG_SVG = os.path.join(SVG_DIR, "ic_launcher_foreground.svg")

# How much the foreground fills the legacy icon canvas (content sits in the
# 66dp safe zone of the 108dp layer -> zoom so the glyph fills the frame).
LEGACY_FG_ZOOM = 1.18


def render_svg(svg_path: str, size: int) -> Image.Image:
    png_bytes = cairosvg.svg2png(url=svg_path, output_width=size, output_height=size)
    from io import BytesIO
    return Image.open(BytesIO(png_bytes)).convert("RGBA")


def scale_centered(img: Image.Image, zoom: float) -> Image.Image:
    """Scale image around its center, keep original canvas size."""
    if abs(zoom - 1.0) < 1e-6:
        return img
    w, h = img.size
    nw, nh = int(w * zoom), int(h * zoom)
    scaled = img.resize((nw, nh), Image.LANCZOS)
    canvas = Image.new("RGBA", (w, h), (0, 0, 0, 0))
    canvas.paste(scaled, ((w - nw) // 2, (h - nh) // 2), scaled)
    return canvas


def rounded_mask(size: int, radius: int) -> Image.Image:
    m = Image.new("L", (size, size), 0)
    ImageDraw.Draw(m).rounded_rectangle((0, 0, size - 1, size - 1), radius=radius, fill=255)
    return m


def circle_mask(size: int) -> Image.Image:
    m = Image.new("L", (size, size), 0)
    ImageDraw.Draw(m).ellipse((0, 0, size - 1, size - 1), fill=255)
    return m


def compose(bg: Image.Image, fg: Image.Image, mask: Image.Image) -> Image.Image:
    """Composite fg over bg, crop to mask -> legacy icon."""
    fg_z = scale_centered(fg.copy(), LEGACY_FG_ZOOM)
    icon = Image.alpha_composite(bg.copy(), fg_z)
    out = Image.new("RGBA", icon.size, (0, 0, 0, 0))
    out.paste(icon, (0, 0), mask)
    return out


def write_xml():
    xml_dir = os.path.join(RES_DIR, "mipmap-anydpi-v26")
    os.makedirs(xml_dir, exist_ok=True)
    tpl = (
        '<?xml version="1.0" encoding="utf-8"?>\n'
        '<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">\n'
        '    <background android:drawable="@mipmap/ic_launcher_background"/>\n'
        '    <foreground android:drawable="@mipmap/ic_launcher_foreground"/>\n'
        '</adaptive-icon>\n'
    )
    for name in ("ic_launcher.xml", "ic_launcher_round.xml"):
        with open(os.path.join(xml_dir, name), "w", encoding="utf-8") as f:
            f.write(tpl)


def main():
    for density, (legacy_px, layer_px) in DENSITIES.items():
        out_dir = os.path.join(RES_DIR, f"mipmap-{density}")
        os.makedirs(out_dir, exist_ok=True)

        bg_layer = render_svg(BG_SVG, layer_px)
        fg_layer = render_svg(FG_SVG, layer_px)
        bg_layer.save(os.path.join(out_dir, "ic_launcher_background.png"))
        fg_layer.save(os.path.join(out_dir, "ic_launcher_foreground.png"))

        bg_l = render_svg(BG_SVG, legacy_px)
        fg_l = render_svg(FG_SVG, legacy_px)

        compose(bg_l, fg_l, rounded_mask(legacy_px, int(legacy_px * 0.15))).save(
            os.path.join(out_dir, "ic_launcher.png"))
        compose(bg_l, fg_l, circle_mask(legacy_px)).save(
            os.path.join(out_dir, "ic_launcher_round.png"))
        print(f"[ok] {density}: legacy {legacy_px}px, layers {layer_px}px")

    write_xml()

    # Google Play 512x512 (full-bleed square, no mask)
    bg512 = render_svg(BG_SVG, 512)
    fg512 = scale_centered(render_svg(FG_SVG, 512), LEGACY_FG_ZOOM)
    Image.alpha_composite(bg512, fg512).convert("RGB").save(
        os.path.join(ROOT, "play_store_icon.png"))
    print("[ok] play_store_icon.png (512x512)")

    # ---- preview sheet ----
    tile = 192
    pad = 24
    cols = 4
    rows = 2
    sheet = Image.new("RGB", (cols * tile + (cols + 1) * pad,
                              rows * tile + (rows + 1) * pad), (32, 32, 32))
    bg_p = render_svg(BG_SVG, tile)
    fg_p = render_svg(FG_SVG, tile)

    def paste(img, col, row, mask=None):
        x = pad + col * (tile + pad)
        y = pad + row * (tile + pad)
        if mask:
            tmp = Image.new("RGBA", (tile, tile), (0, 0, 0, 0))
            tmp.paste(img, (0, 0), mask)
            sheet.paste(tmp, (x, y), tmp)
        else:
            sheet.paste(img, (x, y), img)

    # row 0: layers + round/square adaptive look
    paste(bg_p, 0, 0)
    paste(fg_p, 1, 0)
    paste(compose(bg_p, fg_p, circle_mask(tile)), 2, 0, circle_mask(tile))
    paste(compose(bg_p, fg_p, rounded_mask(tile, int(tile * 0.15))), 3, 0,
          rounded_mask(tile, int(tile * 0.15)))
    # row 1: legacy round/square + two scale demos (48dp look)
    paste(compose(bg_p, fg_p, circle_mask(tile)), 0, 1, circle_mask(tile))
    paste(compose(bg_p, fg_p, rounded_mask(tile, int(tile * 0.15))), 1, 1,
          rounded_mask(tile, int(tile * 0.15)))
    small = compose(bg_p, fg_p, circle_mask(tile)).resize((48, 48), Image.LANCZOS)
    small = small.resize((tile, tile), Image.NEAREST)
    paste(small, 2, 1)
    small2 = compose(bg_p, fg_p, rounded_mask(tile, int(tile * 0.15))).resize((72, 72), Image.LANCZOS)
    small2 = small2.resize((tile, tile), Image.NEAREST)
    paste(small2, 3, 1)

    sheet.save(os.path.join(ROOT, "preview.png"))
    print("[ok] preview.png")
    print("Done ->", RES_DIR)


if __name__ == "__main__":
    main()
