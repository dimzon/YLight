#!/usr/bin/env python3
"""Build YLight launcher icons from the 3D gramophone render.

Inputs
  icons/src/gramophone_render_768.png   transparent master (npm run render:icon)
  tools/gramophone/gramophone_monochrome.xml   traced silhouette (Android 13+)

Outputs, kept in sync in one pass
  app/src/main/res/       resources packaged in the APK (minSdk 26, adaptive only)
  icons/android-lite/     compact source set: one WebP + XML layers
  icons/android/          full PNG set for every density + legacy icons

The foreground is a single 432 px WebP (108 dp at xxxhdpi). Lower densities
downscale it; there are deliberately no per-density foreground copies in the
APK, so an old bitmap cannot win resource resolution on any density.

Requires: Pillow, CairoSVG, NumPy.
"""
from __future__ import annotations

import xml.etree.ElementTree as ET
from io import BytesIO
from itertools import combinations
from math import hypot
from pathlib import Path
from random import Random

import cairosvg
import numpy as np
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parent
PROJECT = ROOT.parent.parent
RES = PROJECT / "app" / "src" / "main" / "res"
MASTER = PROJECT / "icons" / "src" / "gramophone_render_768.png"
MONO_XML = ROOT / "gramophone_monochrome.xml"

LAYER_DP = 108
SAFE_DP = 33.0
FIT_DP = 32.45
FOREGROUND_PX = 432
DENSITIES = {"mdpi": 1, "hdpi": 1.5, "xhdpi": 2, "xxhdpi": 3, "xxxhdpi": 4}
LEGACY_PX = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}
TEAL = ((32, 79, 76), (21, 55, 53), (16, 39, 40))
ANDROID = "{http://schemas.android.com/apk/res/android}"

BACKGROUND_XML = """<?xml version="1.0" encoding="utf-8"?>
<!-- Deep teal gradient, vector-only: scales to any density, no bitmap. -->
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <gradient
        android:angle="270"
        android:startColor="#204F4C"
        android:centerColor="#153735"
        android:endColor="#102728" />
</shape>
"""

ADAPTIVE_XML = """<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@mipmap/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_monochrome" />
</adaptive-icon>
"""

ADAPTIVE_XML_FULL = """<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@mipmap/ic_launcher_background" />
    <foreground android:drawable="@mipmap/ic_launcher_foreground" />
    <monochrome android:drawable="@mipmap/ic_launcher_monochrome" />
</adaptive-icon>
"""

VALUES_XML = """<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="ic_launcher_background">#204F4C</color>
</resources>
"""


def circle_two(a, b):
    x, y = (a[0] + b[0]) / 2, (a[1] + b[1]) / 2
    return x, y, hypot(x - a[0], y - a[1])


def circle_three(a, b, c):
    ax, ay = a
    bx, by = b[0] - ax, b[1] - ay
    cx, cy = c[0] - ax, c[1] - ay
    d = 2 * (bx * cy - by * cx)
    if not d:
        return max((circle_two(*pair) for pair in combinations((a, b, c), 2)), key=lambda z: z[2])
    bs, cs = bx * bx + by * by, cx * cx + cy * cy
    x, y = (cy * bs - by * cs) / d, (bx * cs - cx * bs) / d
    return x + ax, y + ay, hypot(x, y)


def contains(circle, point):
    return hypot(point[0] - circle[0], point[1] - circle[1]) <= circle[2] + 1e-6


def enclosing_circle(image):
    """Smallest circle covering the alpha silhouette (Welzl, iterative)."""
    alpha = np.asarray(image.getchannel("A"))
    points = []
    for y, row in enumerate(alpha):
        xs = np.flatnonzero(row)
        if xs.size:
            points.extend(((int(xs[0]), y), (int(xs[-1]), y)))
    Random(2026).shuffle(points)
    result = (*points[0], 0)
    for i, a in enumerate(points):
        if contains(result, a):
            continue
        result = (*a, 0)
        for j, b in enumerate(points[:i]):
            if contains(result, b):
                continue
            result = circle_two(a, b)
            for c in points[:j]:
                if not contains(result, c):
                    result = circle_three(a, b, c)
    assert all(contains(result, p) for p in points)
    return result


def place(master, size, circle):
    """Scale the render so its enclosing circle fits FIT_DP inside the safe zone."""
    cx, cy, radius = circle
    scale = size * FIT_DP / (LAYER_DP * radius)
    inverse = 1 / scale
    return master.transform(
        (size, size), Image.Transform.AFFINE,
        (inverse, 0, cx - size * inverse / 2, 0, inverse, cy - size * inverse / 2),
        Image.Resampling.BICUBIC,
    )


def clip_safe_zone(image):
    size = image.width
    ss = 4
    mask = Image.new("L", (size * ss, size * ss), 0)
    radius = SAFE_DP * size / LAYER_DP * ss
    center = size * ss / 2
    ImageDraw.Draw(mask).ellipse((center - radius, center - radius, center + radius, center + radius), fill=255)
    mask = mask.resize((size, size), Image.Resampling.LANCZOS)
    image.putalpha(Image.composite(image.getchannel("A"), Image.new("L", (size, size), 0), mask))
    return image


def teal(size):
    rows = np.linspace(0, 2, size)
    columns = [np.interp(rows, (0, 1, 2), [c[i] for c in TEAL]) for i in range(3)]
    values = np.column_stack(columns).astype(np.uint8)
    return Image.fromarray(np.tile(values[:, None, :], (1, size, 1)), "RGB")


def monochrome(size):
    tree = ET.parse(MONO_XML)
    path = tree.getroot().find("path")
    data = path.get(ANDROID + "pathData")
    svg = (
        '<svg xmlns="http://www.w3.org/2000/svg" width="%d" height="%d" viewBox="0 0 108 108">'
        '<path fill="white" fill-rule="evenodd" d="%s"/></svg>' % (size, size, data)
    )
    return Image.open(BytesIO(cairosvg.svg2png(bytestring=svg.encode(), output_width=size, output_height=size))).convert("RGBA")


def legacy(foreground, size, shape):
    layer_size = round(size * LAYER_DP / 72)
    layer = teal(layer_size).convert("RGBA")
    layer.alpha_composite(foreground.resize((layer_size, layer_size), Image.Resampling.LANCZOS))
    left = (layer_size - size) // 2
    icon = layer.crop((left, left, left + size, left + size))
    ss = 4
    mask = Image.new("L", (size * ss, size * ss), 0)
    draw = ImageDraw.Draw(mask)
    box = (0, 0, size * ss - 1, size * ss - 1)
    if shape == "round":
        draw.ellipse(box, fill=255)
    else:
        draw.rounded_rectangle(box, radius=round(size * ss * 0.225), fill=255)
    icon.putalpha(mask.resize((size, size), Image.Resampling.LANCZOS))
    return icon


def write_set(out_dir, foreground, mono, full_png=False):
    (out_dir / "mipmap-anydpi-v26").mkdir(parents=True, exist_ok=True)
    (out_dir / "values").mkdir(parents=True, exist_ok=True)
    adaptive = ADAPTIVE_XML_FULL if full_png else ADAPTIVE_XML
    (out_dir / "mipmap-anydpi-v26" / "ic_launcher.xml").write_text(adaptive, encoding="utf-8")
    (out_dir / "mipmap-anydpi-v26" / "ic_launcher_round.xml").write_text(adaptive, encoding="utf-8")
    (out_dir / "values" / "ic_launcher_background.xml").write_text(VALUES_XML, encoding="utf-8")

    if not full_png:
        (out_dir / "drawable").mkdir(parents=True, exist_ok=True)
        (out_dir / "mipmap-xxxhdpi").mkdir(parents=True, exist_ok=True)
        (out_dir / "drawable" / "ic_launcher_background.xml").write_text(BACKGROUND_XML, encoding="utf-8")
        (out_dir / "drawable" / "ic_launcher_monochrome.xml").write_text(MONO_XML.read_text(encoding="utf-8"), encoding="utf-8")
        foreground.save(out_dir / "mipmap-xxxhdpi" / "ic_launcher_foreground.webp", "WEBP", quality=88, alpha_quality=100, method=6)
        return

    for density, scale in DENSITIES.items():
        size = round(LAYER_DP * scale)
        folder = out_dir / f"mipmap-{density}"
        folder.mkdir(parents=True, exist_ok=True)
        foreground.resize((size, size), Image.Resampling.LANCZOS).save(folder / "ic_launcher_foreground.png", optimize=True)
        teal(size).save(folder / "ic_launcher_background.png", optimize=True)
        mono.resize((size, size), Image.Resampling.LANCZOS).save(folder / "ic_launcher_monochrome.png", optimize=True)
    for density, size in LEGACY_PX.items():
        folder = out_dir / f"mipmap-{density}"
        legacy(foreground, size, "square").save(folder / "ic_launcher.png", optimize=True)
        legacy(foreground, size, "round").save(folder / "ic_launcher_round.png", optimize=True)


def check_app_res():
    leftovers = sorted(p for p in RES.rglob("ic_launcher*") if p.is_file())
    legacy_files = [p for p in leftovers if p.name in {"ic_launcher.png", "ic_launcher_round.png"}]
    foreground = [p for p in leftovers if p.name.startswith("ic_launcher_foreground")]
    assert not legacy_files, f"Legacy density bitmaps would override the adaptive icon: {legacy_files}"
    assert foreground == [RES / "mipmap-xxxhdpi" / "ic_launcher_foreground.webp"], foreground
    for p in leftovers:
        if p.suffix == ".xml":
            ET.parse(p)


def main():
    if not MASTER.exists():
        raise SystemExit(
            f"Master render not found: {MASTER}\n"
            "Run: cd tools/gramophone && npm install && npm run render:icon"
        )
    if not MONO_XML.exists():
        raise SystemExit(f"Monochrome template not found: {MONO_XML}")

    master = Image.open(MASTER).convert("RGBA")
    circle = enclosing_circle(master)
    print(f"render: {master.size}, enclosing circle r={circle[2]:.2f}px")

    foreground = clip_safe_zone(place(master, FOREGROUND_PX, circle))
    mono = monochrome(FOREGROUND_PX)
    alpha = np.asarray(foreground.getchannel("A"))
    yy, xx = np.nonzero(alpha)
    radius_dp = float(np.sqrt(((xx + .5 - FOREGROUND_PX / 2) ** 2 + (yy + .5 - FOREGROUND_PX / 2) ** 2).max()) / FOREGROUND_PX * LAYER_DP)
    assert radius_dp <= SAFE_DP + .01, radius_dp
    print(f"foreground: {FOREGROUND_PX}px, silhouette radius {radius_dp:.2f}dp (safe zone {SAFE_DP:.0f}dp)")

    check_app_res()
    write_set(RES, foreground, mono)
    write_set(PROJECT / "icons" / "android-lite", foreground, mono)
    write_set(PROJECT / "icons" / "android", foreground, mono, full_png=True)

    check_app_res()
    lite = sorted(p for p in (PROJECT / "icons" / "android-lite").rglob("*") if p.is_file())
    full = sorted(p for p in (PROJECT / "icons" / "android").rglob("*") if p.is_file())
    assert len(lite) == 6, lite
    assert len(full) == 28, len(full)

    print("\napp/src/main/res:")
    for p in sorted(RES.rglob("ic_launcher*")):
        print(f"  {p.relative_to(PROJECT)}  {p.stat().st_size / 1024:7.1f} KB")
    print(f"android-lite total: {sum(p.stat().st_size for p in lite) / 1024:.1f} KB")
    print(f"android total:      {sum(p.stat().st_size for p in full) / 1024:.1f} KB")


if __name__ == "__main__":
    main()
